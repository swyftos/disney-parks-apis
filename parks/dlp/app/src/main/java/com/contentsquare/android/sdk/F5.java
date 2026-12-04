package com.contentsquare.android.sdk;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class F5 extends P<b> {

    @NotNull
    public static final Lazy<F5> c = LazyKt.lazy(a.a);

    public static final class a extends Lambda implements Function0<F5> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            return new F5();
        }
    }

    public enum b {
        /* JADX INFO: Fake field, exist only in values array */
        ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS
    }
}
