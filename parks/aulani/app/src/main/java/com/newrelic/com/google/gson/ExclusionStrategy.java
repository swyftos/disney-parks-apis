package com.newrelic.com.google.gson;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface ExclusionStrategy {
    boolean shouldSkipClass(Class<?> cls);

    boolean shouldSkipField(FieldAttributes fieldAttributes);
}
