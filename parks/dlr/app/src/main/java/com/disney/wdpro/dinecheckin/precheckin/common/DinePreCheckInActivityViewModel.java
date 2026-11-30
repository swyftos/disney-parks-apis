package com.disney.wdpro.dinecheckin.precheckin.common;

import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "checkInAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;)V", "", "onBackPressed", "()V", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePreCheckInActivityViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final CheckInAnalyticsHelper checkInAnalyticsHelper;

    @Inject
    public DinePreCheckInActivityViewModel(@NotNull CheckInAnalyticsHelper checkInAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(checkInAnalyticsHelper, "checkInAnalyticsHelper");
        this.checkInAnalyticsHelper = checkInAnalyticsHelper;
    }

    public final void onBackPressed() {
        this.checkInAnalyticsHelper.trackActionDismissPreCheckInLocationServices();
    }
}
