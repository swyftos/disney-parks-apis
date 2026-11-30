package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SearchItemResultsData implements Serializable {
    private static final long serialVersionUID = 4630885851410657774L;
    private final List<SearchItem> items;
    private final String searchId;

    public SearchItemResultsData(List<SearchItem> list, String str) {
        this.items = list;
        this.searchId = str;
    }

    public List<SearchItem> getItems() {
        return this.items;
    }

    public String getSearchId() {
        return this.searchId;
    }
}
