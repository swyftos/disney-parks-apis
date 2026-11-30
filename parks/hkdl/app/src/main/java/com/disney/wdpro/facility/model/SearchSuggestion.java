package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchSuggestion {
    private final String deeplink;
    private final String minAppVersion;
    private final String searchTerm;
    private final String title;

    public SearchSuggestion(String str, String str2, String str3, String str4) {
        this.searchTerm = str;
        this.title = str2;
        this.minAppVersion = str3;
        this.deeplink = str4;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getKeyword() {
        return this.searchTerm;
    }

    public String getMinappVersion() {
        return this.minAppVersion;
    }

    public String getTitle() {
        return this.title;
    }
}
