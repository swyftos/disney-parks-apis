package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;)V", "recordArrivalWindowsEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowsParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "recordFreezeOfferEvent", "freezeOfferParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "recordLoadMenuEvent", "loadMenuParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFinderDetailsRecordEventUseCaseImpl implements MobileOrderFinderDetailsRecordEventUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderLocationDetailsEventRecorder eventRecorder;

    @Inject
    public MobileOrderFinderDetailsRecordEventUseCaseImpl(@NotNull MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationDetailsEventRecorder, "eventRecorder");
        this.eventRecorder = mobileOrderLocationDetailsEventRecorder;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase
    public void recordArrivalWindowsEvent(@NotNull MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams arrivalWindowsParams) {
        Intrinsics.checkNotNullParameter(arrivalWindowsParams, "arrivalWindowsParams");
        this.eventRecorder.arrivalWindow(arrivalWindowsParams);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase
    public void recordFreezeOfferEvent(@NotNull MobileOrderLocationDetailsEventRecorder.FreezeOfferParams freezeOfferParams) {
        Intrinsics.checkNotNullParameter(freezeOfferParams, "freezeOfferParams");
        this.eventRecorder.freezeOffer(freezeOfferParams);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase
    public void recordLoadMenuEvent(@NotNull MobileOrderLocationDetailsEventRecorder.LoadMenuParams loadMenuParams) {
        Intrinsics.checkNotNullParameter(loadMenuParams, "loadMenuParams");
        this.eventRecorder.loadMenu(loadMenuParams);
    }
}
