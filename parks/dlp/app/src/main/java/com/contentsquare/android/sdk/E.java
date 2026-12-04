package com.contentsquare.android.sdk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final /* synthetic */ class E extends FunctionReferenceImpl implements Function0<Long> {
    public static final E a = new E();

    public E() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    public final Object invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
