package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.SearchAIAnswer;
import com.disney.wdpro.facility.model.SearchHit;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchResultsCollection;
import com.google.common.base.m;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchResponseDTO {
    private SearchResultsCollection search;
    private m<SearchAIAnswer> aiAnswer = m.a();
    private m<String> queryId = m.a();
    private m<String> sessionId = m.a();
    private m<String> responseType = m.a();

    public m<SearchAIAnswer> getAiAnswer() {
        return this.aiAnswer;
    }

    public m<String> getQueryId() {
        return this.queryId;
    }

    public m<String> getResponseType() {
        return this.responseType;
    }

    public List<SearchItem> getResults() {
        final ArrayList arrayList = new ArrayList();
        this.search.getHits().forEach(new Consumer() { // from class: com.disney.wdpro.facility.dto.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                arrayList.add(((SearchHit) obj).getDocument());
            }
        });
        return arrayList;
    }

    public m<String> getSessionId() {
        return this.sessionId;
    }
}
