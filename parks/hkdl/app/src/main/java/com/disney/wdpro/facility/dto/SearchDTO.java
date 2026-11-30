package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.SearchAIAnswer;
import com.disney.wdpro.facility.model.SearchItem;
import com.google.common.base.m;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchDTO {
    private m<SearchAIAnswer> aiAnswer = m.a();
    private List<SearchItem> results;

    public m<SearchAIAnswer> getAiAnswer() {
        return this.aiAnswer;
    }

    public List<SearchItem> getResults() {
        return this.results;
    }
}
