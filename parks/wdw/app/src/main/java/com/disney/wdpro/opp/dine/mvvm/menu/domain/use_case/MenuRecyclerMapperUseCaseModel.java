package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerMapperUseCaseModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "menuRecyclerModelWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "menuTabModels", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "displayAfterSpecialEventHour", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBannerRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enableConfirmPanelForArrivalWindows", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;Ljava/util/List;ZLcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;Ljava/lang/String;Z)V", "getMenuRecyclerModelWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "getMenuTabModels", "()Ljava/util/List;", "getDisplayAfterSpecialEventHour", "()Z", "getDinePlanBannerRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "getHeader", "()Ljava/lang/String;", "getEnableConfirmPanelForArrivalWindows", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MenuRecyclerMapperUseCaseModel {
    public static final int $stable = 8;

    @Nullable
    private final DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel;
    private final boolean displayAfterSpecialEventHour;
    private final boolean enableConfirmPanelForArrivalWindows;

    @NotNull
    private final String header;

    @NotNull
    private final MenuRecyclerModelWrapper menuRecyclerModelWrapper;

    @Nullable
    private final List<MenuTabModel> menuTabModels;

    public MenuRecyclerMapperUseCaseModel(@NotNull MenuRecyclerModelWrapper menuRecyclerModelWrapper, @Nullable List<MenuTabModel> list, boolean z, @Nullable DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, @NotNull String str, boolean z2) {
        Intrinsics.checkNotNullParameter(menuRecyclerModelWrapper, "menuRecyclerModelWrapper");
        Intrinsics.checkNotNullParameter(str, "header");
        this.menuRecyclerModelWrapper = menuRecyclerModelWrapper;
        this.menuTabModels = list;
        this.displayAfterSpecialEventHour = z;
        this.dinePlanBannerRecyclerModel = dinePlanBannerRecyclerModel;
        this.header = str;
        this.enableConfirmPanelForArrivalWindows = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MenuRecyclerMapperUseCaseModel copy$default(MenuRecyclerMapperUseCaseModel menuRecyclerMapperUseCaseModel, MenuRecyclerModelWrapper menuRecyclerModelWrapper, List list, boolean z, DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            menuRecyclerModelWrapper = menuRecyclerMapperUseCaseModel.menuRecyclerModelWrapper;
        }
        if ((i & 2) != 0) {
            list = menuRecyclerMapperUseCaseModel.menuTabModels;
        }
        if ((i & 4) != 0) {
            z = menuRecyclerMapperUseCaseModel.displayAfterSpecialEventHour;
        }
        if ((i & 8) != 0) {
            dinePlanBannerRecyclerModel = menuRecyclerMapperUseCaseModel.dinePlanBannerRecyclerModel;
        }
        if ((i & 16) != 0) {
            str = menuRecyclerMapperUseCaseModel.header;
        }
        if ((i & 32) != 0) {
            z2 = menuRecyclerMapperUseCaseModel.enableConfirmPanelForArrivalWindows;
        }
        String str2 = str;
        boolean z3 = z2;
        return menuRecyclerMapperUseCaseModel.copy(menuRecyclerModelWrapper, list, z, dinePlanBannerRecyclerModel, str2, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuRecyclerModelWrapper getMenuRecyclerModelWrapper() {
        return this.menuRecyclerModelWrapper;
    }

    @Nullable
    public final List<MenuTabModel> component2() {
        return this.menuTabModels;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDisplayAfterSpecialEventHour() {
        return this.displayAfterSpecialEventHour;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DinePlanBannerRecyclerModel getDinePlanBannerRecyclerModel() {
        return this.dinePlanBannerRecyclerModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableConfirmPanelForArrivalWindows() {
        return this.enableConfirmPanelForArrivalWindows;
    }

    @NotNull
    public final MenuRecyclerMapperUseCaseModel copy(@NotNull MenuRecyclerModelWrapper menuRecyclerModelWrapper, @Nullable List<MenuTabModel> menuTabModels, boolean displayAfterSpecialEventHour, @Nullable DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, @NotNull String header, boolean enableConfirmPanelForArrivalWindows) {
        Intrinsics.checkNotNullParameter(menuRecyclerModelWrapper, "menuRecyclerModelWrapper");
        Intrinsics.checkNotNullParameter(header, "header");
        return new MenuRecyclerMapperUseCaseModel(menuRecyclerModelWrapper, menuTabModels, displayAfterSpecialEventHour, dinePlanBannerRecyclerModel, header, enableConfirmPanelForArrivalWindows);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuRecyclerMapperUseCaseModel)) {
            return false;
        }
        MenuRecyclerMapperUseCaseModel menuRecyclerMapperUseCaseModel = (MenuRecyclerMapperUseCaseModel) other;
        return Intrinsics.areEqual(this.menuRecyclerModelWrapper, menuRecyclerMapperUseCaseModel.menuRecyclerModelWrapper) && Intrinsics.areEqual(this.menuTabModels, menuRecyclerMapperUseCaseModel.menuTabModels) && this.displayAfterSpecialEventHour == menuRecyclerMapperUseCaseModel.displayAfterSpecialEventHour && Intrinsics.areEqual(this.dinePlanBannerRecyclerModel, menuRecyclerMapperUseCaseModel.dinePlanBannerRecyclerModel) && Intrinsics.areEqual(this.header, menuRecyclerMapperUseCaseModel.header) && this.enableConfirmPanelForArrivalWindows == menuRecyclerMapperUseCaseModel.enableConfirmPanelForArrivalWindows;
    }

    @Nullable
    public final DinePlanBannerRecyclerModel getDinePlanBannerRecyclerModel() {
        return this.dinePlanBannerRecyclerModel;
    }

    public final boolean getDisplayAfterSpecialEventHour() {
        return this.displayAfterSpecialEventHour;
    }

    public final boolean getEnableConfirmPanelForArrivalWindows() {
        return this.enableConfirmPanelForArrivalWindows;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final MenuRecyclerModelWrapper getMenuRecyclerModelWrapper() {
        return this.menuRecyclerModelWrapper;
    }

    @Nullable
    public final List<MenuTabModel> getMenuTabModels() {
        return this.menuTabModels;
    }

    public int hashCode() {
        int iHashCode = this.menuRecyclerModelWrapper.hashCode() * 31;
        List<MenuTabModel> list = this.menuTabModels;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.displayAfterSpecialEventHour)) * 31;
        DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel = this.dinePlanBannerRecyclerModel;
        return ((((iHashCode2 + (dinePlanBannerRecyclerModel != null ? dinePlanBannerRecyclerModel.hashCode() : 0)) * 31) + this.header.hashCode()) * 31) + Boolean.hashCode(this.enableConfirmPanelForArrivalWindows);
    }

    @NotNull
    public String toString() {
        return "MenuRecyclerMapperUseCaseModel(menuRecyclerModelWrapper=" + this.menuRecyclerModelWrapper + ", menuTabModels=" + this.menuTabModels + ", displayAfterSpecialEventHour=" + this.displayAfterSpecialEventHour + ", dinePlanBannerRecyclerModel=" + this.dinePlanBannerRecyclerModel + ", header=" + this.header + ", enableConfirmPanelForArrivalWindows=" + this.enableConfirmPanelForArrivalWindows + ")";
    }

    public /* synthetic */ MenuRecyclerMapperUseCaseModel(MenuRecyclerModelWrapper menuRecyclerModelWrapper, List list, boolean z, DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, String str, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(menuRecyclerModelWrapper, list, (i & 4) != 0 ? false : z, dinePlanBannerRecyclerModel, str, z2);
    }
}
