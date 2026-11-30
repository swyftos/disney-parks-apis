package com.disney.wdpro.opp.dine.mvvm.menu.domain.models;

import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/FetchMenuResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityMenu", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;", "tutorialModel", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderTutorialModel;", "errorModel", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderTutorialModel;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;)V", "getFacilityMenu", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;", "getTutorialModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderTutorialModel;", "getErrorModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;", "isSuccess", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FetchMenuResponse {
    public static final int $stable = 8;

    @Nullable
    private final MobileOrderMenuErrorModel errorModel;

    @Nullable
    private final FacilityMenu facilityMenu;

    @Nullable
    private final MobileOrderTutorialModel tutorialModel;

    public FetchMenuResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FetchMenuResponse copy$default(FetchMenuResponse fetchMenuResponse, FacilityMenu facilityMenu, MobileOrderTutorialModel mobileOrderTutorialModel, MobileOrderMenuErrorModel mobileOrderMenuErrorModel, int i, Object obj) {
        if ((i & 1) != 0) {
            facilityMenu = fetchMenuResponse.facilityMenu;
        }
        if ((i & 2) != 0) {
            mobileOrderTutorialModel = fetchMenuResponse.tutorialModel;
        }
        if ((i & 4) != 0) {
            mobileOrderMenuErrorModel = fetchMenuResponse.errorModel;
        }
        return fetchMenuResponse.copy(facilityMenu, mobileOrderTutorialModel, mobileOrderMenuErrorModel);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FacilityMenu getFacilityMenu() {
        return this.facilityMenu;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileOrderTutorialModel getTutorialModel() {
        return this.tutorialModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MobileOrderMenuErrorModel getErrorModel() {
        return this.errorModel;
    }

    @NotNull
    public final FetchMenuResponse copy(@Nullable FacilityMenu facilityMenu, @Nullable MobileOrderTutorialModel tutorialModel, @Nullable MobileOrderMenuErrorModel errorModel) {
        return new FetchMenuResponse(facilityMenu, tutorialModel, errorModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchMenuResponse)) {
            return false;
        }
        FetchMenuResponse fetchMenuResponse = (FetchMenuResponse) other;
        return Intrinsics.areEqual(this.facilityMenu, fetchMenuResponse.facilityMenu) && Intrinsics.areEqual(this.tutorialModel, fetchMenuResponse.tutorialModel) && Intrinsics.areEqual(this.errorModel, fetchMenuResponse.errorModel);
    }

    @Nullable
    public final MobileOrderMenuErrorModel getErrorModel() {
        return this.errorModel;
    }

    @Nullable
    public final FacilityMenu getFacilityMenu() {
        return this.facilityMenu;
    }

    @Nullable
    public final MobileOrderTutorialModel getTutorialModel() {
        return this.tutorialModel;
    }

    public int hashCode() {
        FacilityMenu facilityMenu = this.facilityMenu;
        int iHashCode = (facilityMenu == null ? 0 : facilityMenu.hashCode()) * 31;
        MobileOrderTutorialModel mobileOrderTutorialModel = this.tutorialModel;
        int iHashCode2 = (iHashCode + (mobileOrderTutorialModel == null ? 0 : mobileOrderTutorialModel.hashCode())) * 31;
        MobileOrderMenuErrorModel mobileOrderMenuErrorModel = this.errorModel;
        return iHashCode2 + (mobileOrderMenuErrorModel != null ? mobileOrderMenuErrorModel.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return !(this.facilityMenu == null && this.tutorialModel == null) && this.errorModel == null;
    }

    @NotNull
    public String toString() {
        return "FetchMenuResponse(facilityMenu=" + this.facilityMenu + ", tutorialModel=" + this.tutorialModel + ", errorModel=" + this.errorModel + ")";
    }

    public FetchMenuResponse(@Nullable FacilityMenu facilityMenu, @Nullable MobileOrderTutorialModel mobileOrderTutorialModel, @Nullable MobileOrderMenuErrorModel mobileOrderMenuErrorModel) {
        this.facilityMenu = facilityMenu;
        this.tutorialModel = mobileOrderTutorialModel;
        this.errorModel = mobileOrderMenuErrorModel;
    }

    public /* synthetic */ FetchMenuResponse(FacilityMenu facilityMenu, MobileOrderTutorialModel mobileOrderTutorialModel, MobileOrderMenuErrorModel mobileOrderMenuErrorModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : facilityMenu, (i & 2) != 0 ? null : mobileOrderTutorialModel, (i & 4) != 0 ? null : mobileOrderMenuErrorModel);
    }
}
