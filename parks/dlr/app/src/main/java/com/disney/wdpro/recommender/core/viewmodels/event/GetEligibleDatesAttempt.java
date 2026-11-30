package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.services.model.DateRange;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0016\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR'\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/GetEligibleDatesAttempt;", "", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/recommender/services/model/DateRange;", "dateRange", "", "error", "<init>", "(Landroidx/lifecycle/m0;Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "getDateRange", "()Landroidx/lifecycle/m0;", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetEligibleDatesAttempt {
    public static final int $stable = 8;

    @Nullable
    private final m0<DateRange[]> dateRange;

    @Nullable
    private final String error;

    public GetEligibleDatesAttempt(@Nullable m0<DateRange[]> m0Var, @Nullable String str) {
        this.dateRange = m0Var;
        this.error = str;
    }

    @Nullable
    public final m0<DateRange[]> getDateRange() {
        return this.dateRange;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }
}
