package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CompletionHandler {
    String edgeRequestEventId;
    final AdobeCallback<Boolean> handle;
    final String originatingEventId;

    public CompletionHandler(String str, AdobeCallback<Boolean> adobeCallback) {
        this.originatingEventId = str;
        this.handle = adobeCallback;
    }
}
