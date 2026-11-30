package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.os.SystemClock;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
final class c<T> implements com.assaabloy.mobilekeys.api.internal.e.b<Unit> {

    @NotNull
    private final Function1<Long, Unit> a;

    @NotNull
    private final Map<String, T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Map<String, T> map, @NotNull Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = map;
        this.a = function1;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.b
    public final /* synthetic */ void c(Unit unit) {
        if (this.c.isEmpty()) {
            return;
        }
        this.a.invoke(Long.valueOf(SystemClock.elapsedRealtime()));
    }
}
