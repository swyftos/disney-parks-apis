package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandHalfStackViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/MagicBandHalfStackViewModel;", "Landroidx/lifecycle/ViewModel;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "getAtHomeAnalytics", "()Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "trackOpenHalfStack", "", "trackCloseHalfStack", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MagicBandHalfStackViewModel extends ViewModel {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;

    public final AtHomeAnalytics getAtHomeAnalytics() {
        return this.atHomeAnalytics;
    }

    @Inject
    public MagicBandHalfStackViewModel(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final void trackOpenHalfStack() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MANAGE_DISNEYBAND_LINK_CATEGORY).trackAction(AnalyticsConstants.MANAGE_DISNEYBAND_HALFSTACK);
    }

    public final void trackCloseHalfStack() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MANAGE_DISNEYBAND_LINK_CATEGORY).trackAction(AnalyticsConstants.CLOSE_MANAGE_DISNEYBAND_HALFSTACK);
    }
}
