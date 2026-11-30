"""Reproducible URL character encoding and lightweight CNN architecture."""
import torch
from torch import nn

MAX_LENGTH = 256
VOCAB = {chr(i):i-32+2 for i in range(32,127)} # 0=PAD, 1=UNK
VOCAB_SIZE = len(VOCAB)+2

def encode_url(url,max_length=MAX_LENGTH):
    # Preserve beginning (hostname) and ending (query/path tail) for long URLs.
    url=str(url)
    if len(url)>max_length:
        left=max_length*3//4
        url=url[:left]+url[-(max_length-left):]
    ids=[VOCAB.get(c,1) for c in url]
    return ids+[0]*(max_length-len(ids))

class URLCharCNN(nn.Module):
    def __init__(self):
        super().__init__()
        self.embed=nn.Embedding(VOCAB_SIZE,48,padding_idx=0)
        self.net=nn.Sequential(
            nn.Conv1d(48,128,5,padding=2),nn.ReLU(),
            nn.Conv1d(128,128,5,padding=2),nn.ReLU(),
            nn.AdaptiveMaxPool1d(1),nn.Flatten(),nn.Dropout(0.3),
            nn.Linear(128,1),
        )
    def forward(self,x):
        return self.net(self.embed(x).transpose(1,2)).squeeze(1)

class URLDataset(torch.utils.data.Dataset):
    def __init__(self,urls,labels,max_length=MAX_LENGTH):
        self.urls=urls;self.labels=labels;self.max_length=max_length
    def __len__(self):return len(self.urls)
    def __getitem__(self,i):
        return (torch.tensor(encode_url(self.urls[i],self.max_length),dtype=torch.long),
                torch.tensor(float(self.labels[i]),dtype=torch.float32))
