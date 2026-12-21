package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SegmentToken implements Segment {
    private final MustacheToken mustacheToken;

    public SegmentToken(String str) {
        this.mustacheToken = new MustacheToken(str);
    }

    public MustacheToken getMustacheToken() {
        return this.mustacheToken;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Segment
    public String getContent(TokenFinder tokenFinder, Transforming transforming) {
        Object objResolve = this.mustacheToken.resolve(tokenFinder, transforming);
        if (objResolve != null) {
            return objResolve.toString();
        }
        return "";
    }
}
