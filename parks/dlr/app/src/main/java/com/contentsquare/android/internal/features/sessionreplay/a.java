package com.contentsquare.android.internal.features.sessionreplay;

import ak.h4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends h4<b> {

    @NotNull
    public static final Lazy<a> f = LazyKt.lazy(C0126a.l);

    /* JADX INFO: renamed from: com.contentsquare.android.internal.features.sessionreplay.a$a, reason: collision with other inner class name */
    public static final class C0126a extends Lambda implements Function0<a> {
        public static final C0126a l = new C0126a();

        public C0126a() {
            super(0);
        }

        public final Object invoke() {
            return new a();
        }
    }

    public enum b {
        ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS
    }

    public a() {
        super(0);
    }
}
