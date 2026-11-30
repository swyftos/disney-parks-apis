package com.google.gson;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public interface ExclusionStrategy {
    boolean shouldSkipClass(Class<?> cls);

    boolean shouldSkipField(FieldAttributes fieldAttributes);
}
