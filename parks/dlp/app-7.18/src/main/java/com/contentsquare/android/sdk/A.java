package com.contentsquare.android.sdk;

import android.view.View;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class A extends Lambda implements Function1<View, Boolean> {
    public static final A a = new A();

    public A() {
        super(1);
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "it");
        return Boolean.valueOf(ExtensionsKt.isDerivedInstanceOf(view, "AppBarLayout"));
    }
}
