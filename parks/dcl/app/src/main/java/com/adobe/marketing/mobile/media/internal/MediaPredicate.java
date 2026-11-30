package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaRuleEngine.java */
/* JADX INFO: loaded from: classes2.dex */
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
