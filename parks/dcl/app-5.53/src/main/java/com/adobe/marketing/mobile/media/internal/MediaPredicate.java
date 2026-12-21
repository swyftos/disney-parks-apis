package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaRuleEngine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaPredicate {
    final boolean expectedValue;
    final IMediaRuleCallback fn;
    final String msg;

    MediaPredicate(IMediaRuleCallback iMediaRuleCallback, boolean z, String str) {
        this.fn = iMediaRuleCallback;
        this.expectedValue = z;
        this.msg = str;
    }
}
