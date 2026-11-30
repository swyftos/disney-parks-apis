package com.braze.managers;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s0 implements Function0 {
    public static final s0 a = new s0();

    public static String a() {
        return "Unsupported type for map deserialization: " + Reflection.getOrCreateKotlinClass(Long.class).getSimpleName();
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
