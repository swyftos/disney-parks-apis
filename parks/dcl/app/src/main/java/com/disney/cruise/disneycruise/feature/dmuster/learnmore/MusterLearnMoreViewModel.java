package com.disney.cruise.disneycruise.feature.dmuster.learnmore;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterLearnMoreViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreViewModel;", "Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "learnMoreAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterLearnMoreViewModel extends GenericServiceDrivenViewModel {
    private final MusterDrillAnalytics learnMoreAnalytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MusterLearnMoreViewModel(MusterDrillAnalytics learnMoreAnalytics) {
        super(learnMoreAnalytics, null, null, 6, null);
        Intrinsics.checkNotNullParameter(learnMoreAnalytics, "learnMoreAnalytics");
        this.learnMoreAnalytics = learnMoreAnalytics;
    }
}
