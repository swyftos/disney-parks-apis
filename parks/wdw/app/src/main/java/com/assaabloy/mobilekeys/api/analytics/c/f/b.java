package com.assaabloy.mobilekeys.api.analytics.c.f;

import com.assaabloy.mobilekeys.api.analytics.c.j.c;
import com.assaabloy.mobilekeys.api.analytics.c.j.d;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b implements a {

    @NotNull
    private c b = new c((char) 0);

    @Override // com.assaabloy.mobilekeys.api.analytics.c.f.a
    @NotNull
    public final com.assaabloy.mobilekeys.api.analytics.c.j.a d(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        return this.b.a(str, str2, d.a.a, map);
    }
}
