package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b {

    @NotNull
    public static final c e = new c(0);

    @NotNull
    final Lazy b;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    static final class e extends Lambda implements Function0<String> {
        private /* synthetic */ com.assaabloy.mobilekeys.common.c.e.d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.assaabloy.mobilekeys.common.c.e.d dVar) {
            super(0);
            this.d = dVar;
        }

        public final /* synthetic */ Object invoke() {
            return this.d.toString();
        }
    }

    public b(@NotNull com.assaabloy.mobilekeys.common.c.e.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = LazyKt.lazy(new e(dVar));
    }

    @JvmStatic
    @NotNull
    public static final b e(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, ResidentOffersDataFactory.EMPTY_STRING);
        return new b(com.assaabloy.mobilekeys.common.c.e.e.a(byteBuffer, 10));
    }
}
