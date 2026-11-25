package dev.kunal.productcatalogservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

public record GeminiEmbeddingResponse(List<Embedding> embeddings) {
    public record Embedding(List<Float> values) {
    }
}