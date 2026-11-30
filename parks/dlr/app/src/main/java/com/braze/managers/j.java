package com.braze.managers;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j implements Function0 {
    public static final j a = new j();

    public static String a() {
        return "Unsupported type for map deserialization: " + Reflection.getOrCreateKotlinClass(Long.class).getSimpleName();
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
