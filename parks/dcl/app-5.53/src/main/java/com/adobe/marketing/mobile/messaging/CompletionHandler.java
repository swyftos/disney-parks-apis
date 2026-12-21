package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CompletionHandler {
    String edgeRequestEventId;
    final AdobeCallback<Boolean> handle;
    final String originatingEventId;

    public CompletionHandler(String str, AdobeCallback<Boolean> adobeCallback) {
        this.originatingEventId = str;
        this.handle = adobeCallback;
    }
}
