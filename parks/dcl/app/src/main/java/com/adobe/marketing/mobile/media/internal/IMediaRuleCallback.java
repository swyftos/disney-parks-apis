package com.adobe.marketing.mobile.media.internal;

import java.util.Map;

/* JADX INFO: compiled from: MediaRuleEngine.java */
/* JADX INFO: loaded from: classes2.dex */
interface IMediaRuleCallback {
    boolean call(MediaRule mediaRule, Map<String, Object> map);
}
