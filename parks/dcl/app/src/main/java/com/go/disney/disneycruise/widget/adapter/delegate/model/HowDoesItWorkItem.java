package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
public class HowDoesItWorkItem {
    private final String ctaText;
    private final String description;
    private final String imageUrl;
    private final String title;

    public HowDoesItWorkItem(String str, String str2, String str3, String str4) {
        this.imageUrl = str;
        this.title = str2;
        this.description = str3;
        this.ctaText = str4;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getCtaText() {
        return this.ctaText;
    }
}
