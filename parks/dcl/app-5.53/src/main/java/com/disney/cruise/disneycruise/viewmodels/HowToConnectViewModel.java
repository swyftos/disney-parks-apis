package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.HowToConnectAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HowToConnectViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\r\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\r\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "Landroidx/lifecycle/ViewModel;", "howToConnectAnalytics", "Lcom/disney/cruise/disneycruise/analytics/HowToConnectAnalytics;", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/HowToConnectAnalytics;)V", "trackHowToConnectState", "", "trackGoToWifiCtaAction", "()Lkotlin/Unit;", "trackDismissAction", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HowToConnectViewModel extends ViewModel {
    private final HowToConnectAnalytics howToConnectAnalytics;

    @Inject
    public HowToConnectViewModel(HowToConnectAnalytics howToConnectAnalytics) {
        Intrinsics.checkNotNullParameter(howToConnectAnalytics, "howToConnectAnalytics");
        this.howToConnectAnalytics = howToConnectAnalytics;
    }

    public final void trackHowToConnectState() {
        this.howToConnectAnalytics.trackHowToConnectState();
    }

    public final Unit trackGoToWifiCtaAction() {
        return this.howToConnectAnalytics.trackGoToWifiCtaAction();
    }

    public final Unit trackDismissAction() {
        return this.howToConnectAnalytics.trackDismissAction();
    }
}
