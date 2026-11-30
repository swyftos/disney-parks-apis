package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.Offer;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "params", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "init", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "getFacilityData", "()Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "getExpiredOffer", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "getRecommendedOffer", "getRecommendedArrivalWindowModel", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;", "getRecommendedArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;", "Lgp/x;", "getFinderItem", "()Lgp/x;", "arrivalWindowErrorModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "arrivalWindow", "Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderArrivalWindowErrorRepositoryImpl implements MobileOrderArrivalWindowErrorRepository {
    public static final int $stable = 8;

    @Nullable
    private ArrivalWindow arrivalWindow;

    @Nullable
    private ArrivalWindowErrorModel arrivalWindowErrorModel;

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @Nullable
    public Offer getExpiredOffer() {
        ArrivalWindowErrorModel arrivalWindowErrorModel = this.arrivalWindowErrorModel;
        if (arrivalWindowErrorModel != null) {
            return arrivalWindowErrorModel.getExpiredOffer();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @NotNull
    public FacilityData getFacilityData() {
        x finderItem;
        x finderItem2;
        x finderItem3;
        ArrivalWindowErrorModel arrivalWindowErrorModel = this.arrivalWindowErrorModel;
        String ancestorLand = null;
        String name = (arrivalWindowErrorModel == null || (finderItem3 = arrivalWindowErrorModel.getFinderItem()) == null) ? null : finderItem3.getName();
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel2 = this.arrivalWindowErrorModel;
        String strC = (arrivalWindowErrorModel2 == null || (finderItem2 = arrivalWindowErrorModel2.getFinderItem()) == null) ? null : q.c(finderItem2);
        if (strC == null) {
            strC = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel3 = this.arrivalWindowErrorModel;
        if (arrivalWindowErrorModel3 != null && (finderItem = arrivalWindowErrorModel3.getFinderItem()) != null) {
            ancestorLand = finderItem.getAncestorLand();
        }
        if (ancestorLand == null) {
            ancestorLand = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new FacilityData(name, strC, ancestorLand, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @Nullable
    public x getFinderItem() {
        ArrivalWindowErrorModel arrivalWindowErrorModel = this.arrivalWindowErrorModel;
        if (arrivalWindowErrorModel != null) {
            return arrivalWindowErrorModel.getFinderItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @Nullable
    /* JADX INFO: renamed from: getRecommendedArrivalWindow, reason: from getter */
    public ArrivalWindow getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @Nullable
    /* JADX INFO: renamed from: getRecommendedArrivalWindowModel, reason: from getter */
    public ArrivalWindowErrorModel getArrivalWindowErrorModel() {
        return this.arrivalWindowErrorModel;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    @NotNull
    public Offer getRecommendedOffer() {
        ArrivalWindowOffer recommendedOffer;
        ArrivalWindowOffer recommendedOffer2;
        ArrivalWindowOffer recommendedOffer3;
        ArrivalWindowErrorModel arrivalWindowErrorModel = this.arrivalWindowErrorModel;
        String id = null;
        String startDateTime = (arrivalWindowErrorModel == null || (recommendedOffer3 = arrivalWindowErrorModel.getRecommendedOffer()) == null) ? null : recommendedOffer3.getStartDateTime();
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (startDateTime == null) {
            startDateTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel2 = this.arrivalWindowErrorModel;
        String endDateTime = (arrivalWindowErrorModel2 == null || (recommendedOffer2 = arrivalWindowErrorModel2.getRecommendedOffer()) == null) ? null : recommendedOffer2.getEndDateTime();
        if (endDateTime == null) {
            endDateTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel3 = this.arrivalWindowErrorModel;
        if (arrivalWindowErrorModel3 != null && (recommendedOffer = arrivalWindowErrorModel3.getRecommendedOffer()) != null) {
            id = recommendedOffer.getId();
        }
        if (id != null) {
            str = id;
        }
        return new Offer(startDateTime, endDateTime, str);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository
    public void init(@Nullable ArrivalWindowErrorModel params) {
        ArrivalWindowErrorModel arrivalWindowErrorModel = this.arrivalWindowErrorModel;
        String requestId = arrivalWindowErrorModel != null ? arrivalWindowErrorModel.getRequestId() : null;
        if (requestId == null) {
            requestId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel2 = this.arrivalWindowErrorModel;
        FrozenArrivalWindow frozenArrivalWindow = new FrozenArrivalWindow(requestId, arrivalWindowErrorModel2 != null ? arrivalWindowErrorModel2.getRecommendedOffer() : null);
        ArrivalWindowErrorModel arrivalWindowErrorModel3 = this.arrivalWindowErrorModel;
        this.arrivalWindow = new ArrivalWindow(frozenArrivalWindow, arrivalWindowErrorModel3 != null ? arrivalWindowErrorModel3.getNowBrickSelected() : false);
        this.arrivalWindowErrorModel = params;
    }
}
