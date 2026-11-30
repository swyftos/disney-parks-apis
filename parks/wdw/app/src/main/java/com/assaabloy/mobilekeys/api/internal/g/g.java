package com.assaabloy.mobilekeys.api.internal.g;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class g {

    @NotNull
    private final String d;

    public g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = str;
    }

    @NotNull
    public final String toString() {
        return this.d;
    }
}
