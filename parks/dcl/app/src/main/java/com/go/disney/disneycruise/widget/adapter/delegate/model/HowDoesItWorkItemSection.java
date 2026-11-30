package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
public class HowDoesItWorkItemSection {
    private final String aspectRatio;
    private final String description;
    private final String title;
    private final String url;

    public HowDoesItWorkItemSection(String str, String str2, String str3, String str4) {
        this.title = str;
        this.description = str2;
        this.url = str3;
        this.aspectRatio = str4;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getUrl() {
        return this.url;
    }

    public String getAspectRatio() {
        return this.aspectRatio;
    }
}
