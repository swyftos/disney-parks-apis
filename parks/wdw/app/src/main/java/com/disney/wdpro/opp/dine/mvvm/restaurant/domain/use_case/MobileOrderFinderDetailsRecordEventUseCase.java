package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsRecordEventUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "recordArrivalWindowsEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowsParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "recordFreezeOfferEvent", "freezeOfferParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "recordLoadMenuEvent", "loadMenuParams", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderFinderDetailsRecordEventUseCase {
    void recordArrivalWindowsEvent(@NotNull MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams arrivalWindowsParams);

    void recordFreezeOfferEvent(@NotNull MobileOrderLocationDetailsEventRecorder.FreezeOfferParams freezeOfferParams);

    void recordLoadMenuEvent(@NotNull MobileOrderLocationDetailsEventRecorder.LoadMenuParams loadMenuParams);
}
