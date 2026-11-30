package com.assaabloy.mobilekeys.api.analytics.c.h;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h {

    @NotNull
    public final Context a;

    @NotNull
    public final com.assaabloy.mobilekeys.api.analytics.c b;

    public h(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.analytics.c cVar) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        this.b = cVar;
    }
}
