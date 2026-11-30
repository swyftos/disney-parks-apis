package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.analytics;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/analytics/TicketSalesAnalyticsConfiguration;", "Ljava/io/Serializable;", "linkCategory", "", "trackStateStem", "isEnableNewRelicTracker", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getLinkCategory", "()Ljava/lang/String;", "getTrackStateStem", "()Z", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesAnalyticsConfiguration implements Serializable {
    private final boolean isEnableNewRelicTracker;

    @NotNull
    private final String linkCategory;

    @NotNull
    private final String trackStateStem;

    public TicketSalesAnalyticsConfiguration(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "linkCategory");
        Intrinsics.checkNotNullParameter(str2, "trackStateStem");
        this.linkCategory = str;
        this.trackStateStem = str2;
        this.isEnableNewRelicTracker = z;
    }

    @NotNull
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @NotNull
    public final String getTrackStateStem() {
        return this.trackStateStem;
    }

    /* JADX INFO: renamed from: isEnableNewRelicTracker, reason: from getter */
    public final boolean getIsEnableNewRelicTracker() {
        return this.isEnableNewRelicTracker;
    }
}
