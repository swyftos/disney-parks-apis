package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/StoreListUpliftUseCases;", "", "getFacilityStores", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase;", "getParticipantStores", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase;", "buildStoreListToolbar", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListToolbarUseCase;", "buildNeedHelpSection", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildNeedHelpSectionUseCase;", "getClosestFacilityLocation", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetClosestFacilityLocationUseCase;", "buildFullScreenError", "Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListFullScreenErrorUseCase;", "<init>", "(Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListToolbarUseCase;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildNeedHelpSectionUseCase;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetClosestFacilityLocationUseCase;Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListFullScreenErrorUseCase;)V", "getGetFacilityStores", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetFacilityStoresUseCase;", "getGetParticipantStores", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetParticipantStoresUseCase;", "getBuildStoreListToolbar", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListToolbarUseCase;", "getBuildNeedHelpSection", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildNeedHelpSectionUseCase;", "getGetClosestFacilityLocation", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/GetClosestFacilityLocationUseCase;", "getBuildFullScreenError", "()Lcom/disney/wdpro/sag/store_list_uplift/domain/usecase/BuildStoreListFullScreenErrorUseCase;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreListUpliftUseCases {
    public static final int $stable = 8;

    @NotNull
    private final BuildStoreListFullScreenErrorUseCase buildFullScreenError;

    @NotNull
    private final BuildNeedHelpSectionUseCase buildNeedHelpSection;

    @NotNull
    private final BuildStoreListToolbarUseCase buildStoreListToolbar;

    @NotNull
    private final GetClosestFacilityLocationUseCase getClosestFacilityLocation;

    @NotNull
    private final GetFacilityStoresUseCase getFacilityStores;

    @NotNull
    private final GetParticipantStoresUseCase getParticipantStores;

    @Inject
    public StoreListUpliftUseCases(@NotNull GetFacilityStoresUseCase getFacilityStoresUseCase, @NotNull GetParticipantStoresUseCase getParticipantStoresUseCase, @NotNull BuildStoreListToolbarUseCase buildStoreListToolbarUseCase, @NotNull BuildNeedHelpSectionUseCase buildNeedHelpSectionUseCase, @NotNull GetClosestFacilityLocationUseCase getClosestFacilityLocationUseCase, @NotNull BuildStoreListFullScreenErrorUseCase buildStoreListFullScreenErrorUseCase) {
        Intrinsics.checkNotNullParameter(getFacilityStoresUseCase, "getFacilityStores");
        Intrinsics.checkNotNullParameter(getParticipantStoresUseCase, "getParticipantStores");
        Intrinsics.checkNotNullParameter(buildStoreListToolbarUseCase, "buildStoreListToolbar");
        Intrinsics.checkNotNullParameter(buildNeedHelpSectionUseCase, "buildNeedHelpSection");
        Intrinsics.checkNotNullParameter(getClosestFacilityLocationUseCase, "getClosestFacilityLocation");
        Intrinsics.checkNotNullParameter(buildStoreListFullScreenErrorUseCase, "buildFullScreenError");
        this.getFacilityStores = getFacilityStoresUseCase;
        this.getParticipantStores = getParticipantStoresUseCase;
        this.buildStoreListToolbar = buildStoreListToolbarUseCase;
        this.buildNeedHelpSection = buildNeedHelpSectionUseCase;
        this.getClosestFacilityLocation = getClosestFacilityLocationUseCase;
        this.buildFullScreenError = buildStoreListFullScreenErrorUseCase;
    }

    public static /* synthetic */ StoreListUpliftUseCases copy$default(StoreListUpliftUseCases storeListUpliftUseCases, GetFacilityStoresUseCase getFacilityStoresUseCase, GetParticipantStoresUseCase getParticipantStoresUseCase, BuildStoreListToolbarUseCase buildStoreListToolbarUseCase, BuildNeedHelpSectionUseCase buildNeedHelpSectionUseCase, GetClosestFacilityLocationUseCase getClosestFacilityLocationUseCase, BuildStoreListFullScreenErrorUseCase buildStoreListFullScreenErrorUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getFacilityStoresUseCase = storeListUpliftUseCases.getFacilityStores;
        }
        if ((i & 2) != 0) {
            getParticipantStoresUseCase = storeListUpliftUseCases.getParticipantStores;
        }
        if ((i & 4) != 0) {
            buildStoreListToolbarUseCase = storeListUpliftUseCases.buildStoreListToolbar;
        }
        if ((i & 8) != 0) {
            buildNeedHelpSectionUseCase = storeListUpliftUseCases.buildNeedHelpSection;
        }
        if ((i & 16) != 0) {
            getClosestFacilityLocationUseCase = storeListUpliftUseCases.getClosestFacilityLocation;
        }
        if ((i & 32) != 0) {
            buildStoreListFullScreenErrorUseCase = storeListUpliftUseCases.buildFullScreenError;
        }
        GetClosestFacilityLocationUseCase getClosestFacilityLocationUseCase2 = getClosestFacilityLocationUseCase;
        BuildStoreListFullScreenErrorUseCase buildStoreListFullScreenErrorUseCase2 = buildStoreListFullScreenErrorUseCase;
        return storeListUpliftUseCases.copy(getFacilityStoresUseCase, getParticipantStoresUseCase, buildStoreListToolbarUseCase, buildNeedHelpSectionUseCase, getClosestFacilityLocationUseCase2, buildStoreListFullScreenErrorUseCase2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetFacilityStoresUseCase getGetFacilityStores() {
        return this.getFacilityStores;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetParticipantStoresUseCase getGetParticipantStores() {
        return this.getParticipantStores;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BuildStoreListToolbarUseCase getBuildStoreListToolbar() {
        return this.buildStoreListToolbar;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BuildNeedHelpSectionUseCase getBuildNeedHelpSection() {
        return this.buildNeedHelpSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GetClosestFacilityLocationUseCase getGetClosestFacilityLocation() {
        return this.getClosestFacilityLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BuildStoreListFullScreenErrorUseCase getBuildFullScreenError() {
        return this.buildFullScreenError;
    }

    @NotNull
    public final StoreListUpliftUseCases copy(@NotNull GetFacilityStoresUseCase getFacilityStores, @NotNull GetParticipantStoresUseCase getParticipantStores, @NotNull BuildStoreListToolbarUseCase buildStoreListToolbar, @NotNull BuildNeedHelpSectionUseCase buildNeedHelpSection, @NotNull GetClosestFacilityLocationUseCase getClosestFacilityLocation, @NotNull BuildStoreListFullScreenErrorUseCase buildFullScreenError) {
        Intrinsics.checkNotNullParameter(getFacilityStores, "getFacilityStores");
        Intrinsics.checkNotNullParameter(getParticipantStores, "getParticipantStores");
        Intrinsics.checkNotNullParameter(buildStoreListToolbar, "buildStoreListToolbar");
        Intrinsics.checkNotNullParameter(buildNeedHelpSection, "buildNeedHelpSection");
        Intrinsics.checkNotNullParameter(getClosestFacilityLocation, "getClosestFacilityLocation");
        Intrinsics.checkNotNullParameter(buildFullScreenError, "buildFullScreenError");
        return new StoreListUpliftUseCases(getFacilityStores, getParticipantStores, buildStoreListToolbar, buildNeedHelpSection, getClosestFacilityLocation, buildFullScreenError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreListUpliftUseCases)) {
            return false;
        }
        StoreListUpliftUseCases storeListUpliftUseCases = (StoreListUpliftUseCases) other;
        return Intrinsics.areEqual(this.getFacilityStores, storeListUpliftUseCases.getFacilityStores) && Intrinsics.areEqual(this.getParticipantStores, storeListUpliftUseCases.getParticipantStores) && Intrinsics.areEqual(this.buildStoreListToolbar, storeListUpliftUseCases.buildStoreListToolbar) && Intrinsics.areEqual(this.buildNeedHelpSection, storeListUpliftUseCases.buildNeedHelpSection) && Intrinsics.areEqual(this.getClosestFacilityLocation, storeListUpliftUseCases.getClosestFacilityLocation) && Intrinsics.areEqual(this.buildFullScreenError, storeListUpliftUseCases.buildFullScreenError);
    }

    @NotNull
    public final BuildStoreListFullScreenErrorUseCase getBuildFullScreenError() {
        return this.buildFullScreenError;
    }

    @NotNull
    public final BuildNeedHelpSectionUseCase getBuildNeedHelpSection() {
        return this.buildNeedHelpSection;
    }

    @NotNull
    public final BuildStoreListToolbarUseCase getBuildStoreListToolbar() {
        return this.buildStoreListToolbar;
    }

    @NotNull
    public final GetClosestFacilityLocationUseCase getGetClosestFacilityLocation() {
        return this.getClosestFacilityLocation;
    }

    @NotNull
    public final GetFacilityStoresUseCase getGetFacilityStores() {
        return this.getFacilityStores;
    }

    @NotNull
    public final GetParticipantStoresUseCase getGetParticipantStores() {
        return this.getParticipantStores;
    }

    public int hashCode() {
        return (((((((((this.getFacilityStores.hashCode() * 31) + this.getParticipantStores.hashCode()) * 31) + this.buildStoreListToolbar.hashCode()) * 31) + this.buildNeedHelpSection.hashCode()) * 31) + this.getClosestFacilityLocation.hashCode()) * 31) + this.buildFullScreenError.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoreListUpliftUseCases(getFacilityStores=" + this.getFacilityStores + ", getParticipantStores=" + this.getParticipantStores + ", buildStoreListToolbar=" + this.buildStoreListToolbar + ", buildNeedHelpSection=" + this.buildNeedHelpSection + ", getClosestFacilityLocation=" + this.getClosestFacilityLocation + ", buildFullScreenError=" + this.buildFullScreenError + ")";
    }
}
