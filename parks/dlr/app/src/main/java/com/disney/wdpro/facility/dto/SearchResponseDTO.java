package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.SearchAIAnswer;
import com.disney.wdpro.facility.model.SearchHit;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchResultsCollection;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class SearchResponseDTO {
    private SearchResultsCollection search;
    private p<SearchAIAnswer> aiAnswer = p.a();
    private p<String> queryId = p.a();
    private p<String> sessionId = p.a();
    private p<String> responseType = p.a();

    public p<SearchAIAnswer> getAiAnswer() {
        return this.aiAnswer;
    }

    public p<String> getQueryId() {
        return this.queryId;
    }

    public p<String> getResponseType() {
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

    public p<String> getSessionId() {
        return this.sessionId;
    }
}
