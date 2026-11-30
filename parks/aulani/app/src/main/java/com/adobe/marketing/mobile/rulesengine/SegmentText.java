package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SegmentText implements Segment {
    private final String content;

    public SegmentText(String str) {
        this.content = str;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Segment
    public String getContent(TokenFinder tokenFinder, Transforming transforming) {
        return this.content;
    }
}
