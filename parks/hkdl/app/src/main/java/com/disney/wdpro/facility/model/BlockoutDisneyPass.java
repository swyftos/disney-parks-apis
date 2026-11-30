package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class BlockoutDisneyPass {
    private String displayName;
    private String id;
    private String webViewLink;
    private String webViewTitle;

    public BlockoutDisneyPass(String str, String str2, String str3, String str4) {
        this.id = str;
        this.displayName = str2;
        this.webViewLink = str3;
        this.webViewTitle = str4;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getId() {
        return this.id;
    }

    public String getWebViewLink() {
        return this.webViewLink;
    }

    public String getWebViewTitle() {
        return this.webViewTitle;
    }

    public BlockoutDisneyPass() {
    }
}
