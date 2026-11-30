package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchItemResultsData implements Serializable {
    private static final long serialVersionUID = 4630885851410657774L;
    private SearchAIAnswer aiAnswer;
    private final List<SearchItem> items;
    private final String searchId;

    public SearchItemResultsData(List<SearchItem> list, String str, SearchAIAnswer searchAIAnswer) {
        this.items = list;
        this.searchId = str;
        this.aiAnswer = searchAIAnswer;
    }

    public SearchAIAnswer getAiAnswer() {
        return this.aiAnswer;
    }

    public List<SearchItem> getItems() {
        return this.items;
    }

    public String getSearchId() {
        return this.searchId;
    }
}
