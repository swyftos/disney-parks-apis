package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.SearchAIAnswer;
import com.disney.wdpro.facility.model.SearchItem;
import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class SearchDTO {
    private p<SearchAIAnswer> aiAnswer = p.a();
    private List<SearchItem> results;

    public p<SearchAIAnswer> getAiAnswer() {
        return this.aiAnswer;
    }

    public List<SearchItem> getResults() {
        return this.results;
    }
}
