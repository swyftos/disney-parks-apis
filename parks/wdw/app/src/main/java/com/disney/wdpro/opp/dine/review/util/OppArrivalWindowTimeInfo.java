package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/OppArrivalWindowTimeInfo;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startDate", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "endDate", "earlyGracePeriod", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getEarlyGracePeriod", "()I", "getLateGracePeriod", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppArrivalWindowTimeInfo {
    public static final int $stable = 0;
    private final int earlyGracePeriod;

    @NotNull
    private final String endDate;
    private final int lateGracePeriod;

    @NotNull
    private final String startDate;

    public OppArrivalWindowTimeInfo(@NotNull String str, @NotNull String str2, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "startDate");
        Intrinsics.checkNotNullParameter(str2, "endDate");
        this.startDate = str;
        this.endDate = str2;
        this.earlyGracePeriod = i;
        this.lateGracePeriod = i2;
    }

    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }
}
