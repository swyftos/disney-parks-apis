package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuSpecialEventHourRecyclerMapperUseCaseModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "facilityPickUpTimeRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "menuSpecialEventHour", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enableConfirmPanelForArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;Ljava/lang/String;Z)V", "getFacilityDetailRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "getFacilityPickUpTimeRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "getMenuSpecialEventHour", "()Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "getHeader", "()Ljava/lang/String;", "getEnableConfirmPanelForArrivalWindows", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MenuSpecialEventHourRecyclerMapperUseCaseModel {
    public static final int $stable = 8;
    private final boolean enableConfirmPanelForArrivalWindows;

    @Nullable
    private final FacilityDetailRecyclerModel facilityDetailRecyclerModel;

    @Nullable
    private final FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel;

    @NotNull
    private final String header;

    @Nullable
    private final SpecialEventHourRecyclerModel menuSpecialEventHour;

    public MenuSpecialEventHourRecyclerMapperUseCaseModel(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable SpecialEventHourRecyclerModel specialEventHourRecyclerModel, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "header");
        this.facilityDetailRecyclerModel = facilityDetailRecyclerModel;
        this.facilityPickUpTimeRecyclerModel = facilityPickUpTimeRecyclerModel;
        this.menuSpecialEventHour = specialEventHourRecyclerModel;
        this.header = str;
        this.enableConfirmPanelForArrivalWindows = z;
    }

    public static /* synthetic */ MenuSpecialEventHourRecyclerMapperUseCaseModel copy$default(MenuSpecialEventHourRecyclerMapperUseCaseModel menuSpecialEventHourRecyclerMapperUseCaseModel, FacilityDetailRecyclerModel facilityDetailRecyclerModel, FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, SpecialEventHourRecyclerModel specialEventHourRecyclerModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            facilityDetailRecyclerModel = menuSpecialEventHourRecyclerMapperUseCaseModel.facilityDetailRecyclerModel;
        }
        if ((i & 2) != 0) {
            facilityPickUpTimeRecyclerModel = menuSpecialEventHourRecyclerMapperUseCaseModel.facilityPickUpTimeRecyclerModel;
        }
        if ((i & 4) != 0) {
            specialEventHourRecyclerModel = menuSpecialEventHourRecyclerMapperUseCaseModel.menuSpecialEventHour;
        }
        if ((i & 8) != 0) {
            str = menuSpecialEventHourRecyclerMapperUseCaseModel.header;
        }
        if ((i & 16) != 0) {
            z = menuSpecialEventHourRecyclerMapperUseCaseModel.enableConfirmPanelForArrivalWindows;
        }
        boolean z2 = z;
        SpecialEventHourRecyclerModel specialEventHourRecyclerModel2 = specialEventHourRecyclerModel;
        return menuSpecialEventHourRecyclerMapperUseCaseModel.copy(facilityDetailRecyclerModel, facilityPickUpTimeRecyclerModel, specialEventHourRecyclerModel2, str, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FacilityDetailRecyclerModel getFacilityDetailRecyclerModel() {
        return this.facilityDetailRecyclerModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FacilityPickUpTimeRecyclerModel getFacilityPickUpTimeRecyclerModel() {
        return this.facilityPickUpTimeRecyclerModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpecialEventHourRecyclerModel getMenuSpecialEventHour() {
        return this.menuSpecialEventHour;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnableConfirmPanelForArrivalWindows() {
        return this.enableConfirmPanelForArrivalWindows;
    }

    @NotNull
    public final MenuSpecialEventHourRecyclerMapperUseCaseModel copy(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable SpecialEventHourRecyclerModel menuSpecialEventHour, @NotNull String header, boolean enableConfirmPanelForArrivalWindows) {
        Intrinsics.checkNotNullParameter(header, "header");
        return new MenuSpecialEventHourRecyclerMapperUseCaseModel(facilityDetailRecyclerModel, facilityPickUpTimeRecyclerModel, menuSpecialEventHour, header, enableConfirmPanelForArrivalWindows);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuSpecialEventHourRecyclerMapperUseCaseModel)) {
            return false;
        }
        MenuSpecialEventHourRecyclerMapperUseCaseModel menuSpecialEventHourRecyclerMapperUseCaseModel = (MenuSpecialEventHourRecyclerMapperUseCaseModel) other;
        return Intrinsics.areEqual(this.facilityDetailRecyclerModel, menuSpecialEventHourRecyclerMapperUseCaseModel.facilityDetailRecyclerModel) && Intrinsics.areEqual(this.facilityPickUpTimeRecyclerModel, menuSpecialEventHourRecyclerMapperUseCaseModel.facilityPickUpTimeRecyclerModel) && Intrinsics.areEqual(this.menuSpecialEventHour, menuSpecialEventHourRecyclerMapperUseCaseModel.menuSpecialEventHour) && Intrinsics.areEqual(this.header, menuSpecialEventHourRecyclerMapperUseCaseModel.header) && this.enableConfirmPanelForArrivalWindows == menuSpecialEventHourRecyclerMapperUseCaseModel.enableConfirmPanelForArrivalWindows;
    }

    public final boolean getEnableConfirmPanelForArrivalWindows() {
        return this.enableConfirmPanelForArrivalWindows;
    }

    @Nullable
    public final FacilityDetailRecyclerModel getFacilityDetailRecyclerModel() {
        return this.facilityDetailRecyclerModel;
    }

    @Nullable
    public final FacilityPickUpTimeRecyclerModel getFacilityPickUpTimeRecyclerModel() {
        return this.facilityPickUpTimeRecyclerModel;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final SpecialEventHourRecyclerModel getMenuSpecialEventHour() {
        return this.menuSpecialEventHour;
    }

    public int hashCode() {
        FacilityDetailRecyclerModel facilityDetailRecyclerModel = this.facilityDetailRecyclerModel;
        int iHashCode = (facilityDetailRecyclerModel == null ? 0 : facilityDetailRecyclerModel.hashCode()) * 31;
        FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel = this.facilityPickUpTimeRecyclerModel;
        int iHashCode2 = (iHashCode + (facilityPickUpTimeRecyclerModel == null ? 0 : facilityPickUpTimeRecyclerModel.hashCode())) * 31;
        SpecialEventHourRecyclerModel specialEventHourRecyclerModel = this.menuSpecialEventHour;
        return ((((iHashCode2 + (specialEventHourRecyclerModel != null ? specialEventHourRecyclerModel.hashCode() : 0)) * 31) + this.header.hashCode()) * 31) + Boolean.hashCode(this.enableConfirmPanelForArrivalWindows);
    }

    @NotNull
    public String toString() {
        return "MenuSpecialEventHourRecyclerMapperUseCaseModel(facilityDetailRecyclerModel=" + this.facilityDetailRecyclerModel + ", facilityPickUpTimeRecyclerModel=" + this.facilityPickUpTimeRecyclerModel + ", menuSpecialEventHour=" + this.menuSpecialEventHour + ", header=" + this.header + ", enableConfirmPanelForArrivalWindows=" + this.enableConfirmPanelForArrivalWindows + ")";
    }
}
