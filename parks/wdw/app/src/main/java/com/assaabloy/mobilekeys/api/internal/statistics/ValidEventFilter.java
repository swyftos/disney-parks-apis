package com.assaabloy.mobilekeys.api.internal.statistics;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ValidEventFilter {

    @NotNull
    private final Set<String> events;

    public ValidEventFilter(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, ResidentOffersDataFactory.EMPTY_STRING);
        this.events = set;
    }

    @NotNull
    public final Set<String> getEvents() {
        return this.events;
    }
}
