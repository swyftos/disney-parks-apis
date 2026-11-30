package com.assaabloy.mobilekeys.api.ble.b;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k {

    @NotNull
    public static final k b = new k();

    @NotNull
    private static final Lazy d = LazyKt.lazy(a.a);

    static final class a extends Lambda implements Function0<i> {
        public static final a a = new a();

        a() {
            super(0);
        }

        public final /* synthetic */ Object invoke() {
            return new h();
        }
    }

    private k() {
    }

    @NotNull
    public static i b() {
        return (i) d.getValue();
    }
}
