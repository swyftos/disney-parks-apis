package com.assaabloy.mobilekeys.api.internal.statistics;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ValidEventFilter {

    @NotNull
    private final Set<String> events;

    public ValidEventFilter(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "");
        this.events = set;
    }

    @NotNull
    public final Set<String> getEvents() {
        return this.events;
    }
}
