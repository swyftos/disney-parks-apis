package com.disney.wdpro.virtualqueue.core.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingEventName;", "", "eventName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "LOAD_TIME", "SCREEN_TIME", "JOIN_FLOW_TIME", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PerformanceTrackingEventName {
    LOAD_TIME("ScreenLoadTime"),
    SCREEN_TIME("ScreenTime"),
    JOIN_FLOW_TIME("JoinFlowTime");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String eventName;

    PerformanceTrackingEventName(String str) {
        this.eventName = str;
    }

    @NotNull
    public static EnumEntries<PerformanceTrackingEventName> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }
}
