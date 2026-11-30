package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public BlockoutDisneyPass() {
    }

    public String getId() {
        return this.id;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getWebViewLink() {
        return this.webViewLink;
    }

    public String getWebViewTitle() {
        return this.webViewTitle;
    }
}
