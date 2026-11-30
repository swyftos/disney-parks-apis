package com.assaabloy.mobilekeys.api;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class SeosResourceException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeosResourceException(@NotNull String str, @NotNull Throwable th2) {
        super(str, th2);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(th2, ResidentOffersDataFactory.EMPTY_STRING);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeosResourceException(@NotNull Throwable th2) {
        super(th2);
        Intrinsics.checkNotNullParameter(th2, ResidentOffersDataFactory.EMPTY_STRING);
    }
}
