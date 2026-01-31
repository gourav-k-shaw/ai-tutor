from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI()


class GenerateRequest(BaseModel):
    prompt: str


class GenerateResponse(BaseModel):
    output: str


@app.get("/health")
def health():
    return {"status": "AI service is UP"}


@app.post("/generate")
def generate(req: GenerateRequest):
    # Phase 1: stub response
    return GenerateResponse(output="stubbed AI response")
