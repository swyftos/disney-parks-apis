package com.contentsquare.android.sdk;

import android.view.View;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
