package com.teamname;

public class RagEngine {
    private MilvusService milvusService;

    public RagEngine(MilvusService milvusService) {
        this.milvusService = milvusService;
    }

    public String getAnswer(String question) {
        // كود البحث الذكي
        return "الإجابة";
    }
}