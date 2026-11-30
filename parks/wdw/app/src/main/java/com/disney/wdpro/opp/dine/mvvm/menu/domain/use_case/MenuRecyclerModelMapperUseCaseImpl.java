package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuFooterDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductCopyModel;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.DinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeCopyModel;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryGridCopyModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper;
import com.disney.wdpro.opp.dine.util.OppDinePlanUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerModelMapperUseCase;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "menuFooterDisclaimerMapper", "Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "mobileOrderCopyRepository", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuRecyclerMapperUseCaseModel;", "isContinueFromSpecialEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildMenuFooter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer;", "showDinePlanPolicy", "isSalesTaxIncludedApplicable", "createFacilityPickUpTimeCopyModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeCopyModel;", "getDisplayDinePlanBanner", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuRecyclerModelMapperUseCaseImpl implements MenuRecyclerModelMapperUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MenuFooterDisclaimerMapper menuFooterDisclaimerMapper;

    @NotNull
    private final MobileOrderCopyRepository mobileOrderCopyRepository;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityType.values().length];
            try {
                iArr[Facility.FacilityType.RESTAURANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityType.MERCHANDISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MenuRecyclerModelMapperUseCaseImpl(@NotNull OppSession oppSession, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull MenuFooterDisclaimerMapper menuFooterDisclaimerMapper, @NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderCopyRepository mobileOrderCopyRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(menuFooterDisclaimerMapper, "menuFooterDisclaimerMapper");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderCopyRepository, "mobileOrderCopyRepository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.oppSession = oppSession;
        this.oppTimeFormatter = oppTimeFormatter;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.menuFooterDisclaimerMapper = menuFooterDisclaimerMapper;
        this.oppConfiguration = oppConfiguration;
        this.mobileOrderCopyRepository = mobileOrderCopyRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final MenuFooterDisclaimer buildMenuFooter(boolean showDinePlanPolicy, boolean isSalesTaxIncludedApplicable) {
        MenuFooterDisclaimer.Builder builder = new MenuFooterDisclaimer.Builder();
        builder.withDisneyCheck().withAlcohol().withSalesTax(isSalesTaxIncludedApplicable);
        Facility.FacilityType facilityType = this.oppSession.getFacilityType();
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[facilityType.ordinal()];
        if (i == 1) {
            builder.withMOAllergies();
            if (this.oppConfiguration.shouldDisplayPlantBasedDisclaimer()) {
                builder.withPlantBasedDisclaimer();
            }
            if (this.oppConfiguration.shouldDisplayProp65Disclaimer()) {
                builder.withProp65Disclaimer();
            }
            if (showDinePlanPolicy) {
                builder.withDinePlanPolicy();
            }
        } else if (i == 2) {
            builder.withMerchandiseAllergies();
            if (this.oppConfiguration.shouldDisplayMerchandiseDinePlanDisclaimer() && showDinePlanPolicy) {
                builder.withMerchandiseDinePlanPolicy();
            }
            if (this.oppConfiguration.shouldDisplayProp65Disclaimer()) {
                builder.withProp65Disclaimer();
            }
        }
        return builder.build();
    }

    private final FacilityPickUpTimeCopyModel createFacilityPickUpTimeCopyModel() {
        return new FacilityPickUpTimeCopyModel(this.copyProvider.getMenuPickupTimeTitle(), new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.b
            public final Object invoke(Object obj, Object obj2) {
                return MenuRecyclerModelMapperUseCaseImpl.createFacilityPickUpTimeCopyModel$lambda$0(this.a, (String) obj, (String) obj2);
            }
        }, this.copyProvider.getMenuPickupTimeNow());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createFacilityPickUpTimeCopyModel$lambda$0(MenuRecyclerModelMapperUseCaseImpl menuRecyclerModelMapperUseCaseImpl, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "startTime");
        Intrinsics.checkNotNullParameter(str2, "endTime");
        return menuRecyclerModelMapperUseCaseImpl.copyProvider.menuPickupTimeFormat(str, str2);
    }

    private final DinePlanBannerRecyclerModel getDisplayDinePlanBanner() {
        if (this.oppSession.getDinePlanStatus().hasDinePlan()) {
            return new DinePlanBannerRecyclerModel(OppDinePlanUtils.getDinePlanBannerStatus(this.oppSession));
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuRecyclerModelMapperUseCase
    @NotNull
    public MenuRecyclerMapperUseCaseModel invoke(boolean isContinueFromSpecialEvent) {
        Facility facility = this.oppSession.getFacility();
        FacilityMenu facilityMenu = facility != null ? facility.getFacilityMenu() : null;
        ArrivalWindow arrivalWindow = this.oppSession.getArrivalWindow();
        Intrinsics.checkNotNullExpressionValue(arrivalWindow, "getArrivalWindow(...)");
        boolean z = false;
        boolean z2 = this.oppSession.getFeatureToggle().isDinePlanEnabled() && this.oppSession.getDinePlanStatus().hasDinePlanBalance();
        OppTimeFormatter oppTimeFormatter = this.oppTimeFormatter;
        boolean zIsMobileOrderMenuSeeAllCategoriesButtonEnabled = this.mobileOrderLiveConfigurations.isMobileOrderMenuSeeAllCategoriesButtonEnabled();
        if (facilityMenu != null && facilityMenu.getSalesTaxIncludedAplicable()) {
            z = true;
        }
        MenuRecyclerModelWrapper menuRecyclerModelWrapperMapDomainMenuToRecyclerModel = RecyclerModelMapper.mapDomainMenuToRecyclerModel(facilityMenu, facility, oppTimeFormatter, arrivalWindow, zIsMobileOrderMenuSeeAllCategoriesButtonEnabled, buildMenuFooter(z2, z), this.menuFooterDisclaimerMapper, this.mobileOrderCopyRepository.getDisclaimersConfiguration(), createFacilityPickUpTimeCopyModel(), new MenuProductCopyModel(this.copyProvider.getMenuItemQualifiesAsSnack(), this.copyProvider.getMenuItemUnavailable()), new MenuCategoryGridCopyModel(this.copyProvider.getMenuCategoriesSeAllCategoriesCta()), this.oppSession.getGifLoopCount());
        List tabCategories = menuRecyclerModelWrapperMapDomainMenuToRecyclerModel.showTabCategories() ? menuRecyclerModelWrapperMapDomainMenuToRecyclerModel.getTabCategories() : null;
        Intrinsics.checkNotNull(menuRecyclerModelWrapperMapDomainMenuToRecyclerModel);
        return new MenuRecyclerMapperUseCaseModel(menuRecyclerModelWrapperMapDomainMenuToRecyclerModel, tabCategories, isContinueFromSpecialEvent, getDisplayDinePlanBanner(), this.copyProvider.getMenuHeader(), this.oppSession.getArrivalWindow().hasArrivalWindowOffer());
    }
}
