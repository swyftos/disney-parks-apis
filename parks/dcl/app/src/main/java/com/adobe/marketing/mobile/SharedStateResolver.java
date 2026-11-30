package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@FunctionalInterface
public interface SharedStateResolver {
    void resolve(Map<String, Object> map);
}
