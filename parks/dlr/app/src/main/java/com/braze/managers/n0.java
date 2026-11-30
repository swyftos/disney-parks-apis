package com.braze.managers;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n0 implements Function0 {
    public static final n0 a = new n0();

    public static String a() {
        return "Unsupported type for map deserialization: " + Reflection.getOrCreateKotlinClass(Long.class).getSimpleName();
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
