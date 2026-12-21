package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BookingFlowViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "bookingUseCasesImpl", "Lcom/go/disney/disneycruise/onboard/content/domain/FutureCruiseBookingUseCasesImpl;", "analytics", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/content/domain/FutureCruiseBookingUseCasesImpl;Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class BookingFlowViewModelFactory implements ViewModelProvider.Factory {
    private final VacationPlanningAnalytics analytics;
    private final FutureCruiseBookingUseCasesImpl bookingUseCasesImpl;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;

    public BookingFlowViewModelFactory(FutureCruiseBookingUseCasesImpl futureCruiseBookingUseCasesImpl, VacationPlanningAnalytics vacationPlanningAnalytics, NetworkConnectionHelper networkConnectionHelper, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(futureCruiseBookingUseCasesImpl, "bookingUseCasesImpl");
        Intrinsics.checkNotNullParameter(vacationPlanningAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "onBoardMetricsAnalyticsHelper");
        this.bookingUseCasesImpl = futureCruiseBookingUseCasesImpl;
        this.analytics = vacationPlanningAnalytics;
        this.networkConnectionHelper = networkConnectionHelper;
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(BookingFlowViewModel.class)) {
            return new BookingFlowViewModel(this.bookingUseCasesImpl, this.analytics, this.networkConnectionHelper, this.onBoardMetricsAnalyticsHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
