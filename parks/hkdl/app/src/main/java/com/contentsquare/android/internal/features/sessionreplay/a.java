package com.contentsquare.android.internal.features.sessionreplay;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import yj.h4;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends h4<b> {
    public static final Lazy<a> f = LazyKt.lazy(C0148a.a);

    /* JADX INFO: renamed from: com.contentsquare.android.internal.features.sessionreplay.a$a, reason: collision with other inner class name */
    public static final class C0148a extends Lambda implements Function0<a> {
        public static final C0148a a = new C0148a();

        public C0148a() {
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
