package com.assaabloy.mobilekeys.api.analytics.c.g;

import com.assaabloy.mobilekeys.api.analytics.c.f.a;
import com.assaabloy.mobilekeys.api.analytics.c.f.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {

    @NotNull
    public static final d b = new d();

    @NotNull
    private static final Lazy e = LazyKt.lazy(e.b);

    static final class e extends Lambda implements Function0<b> {
        public static final e b = new e();

        e() {
            super(0);
        }

        public final /* synthetic */ Object invoke() {
            return new b();
        }
    }

    private d() {
    }

    @NotNull
    public static a a() {
        return (a) e.getValue();
    }
}
