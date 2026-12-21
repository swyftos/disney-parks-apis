package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DelimiterPair {
    private final String endTag;
    private final String startTag;

    public DelimiterPair(String str, String str2) {
        this.startTag = str;
        this.endTag = str2;
    }

    String getStartTag() {
        return this.startTag;
    }

    String getEndTag() {
        return this.endTag;
    }

    int getStartLength() {
        return this.startTag.length();
    }
}
