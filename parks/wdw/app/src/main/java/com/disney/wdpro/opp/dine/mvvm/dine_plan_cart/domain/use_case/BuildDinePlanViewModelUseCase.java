package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.DinePlanCoupon;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.UnfilledDinePlan;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartFooterCopyModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartFooterRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningBannerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningRecyclerModel;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterIncludedWithMealsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartEmptyRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.DinePlanCardsModelUtils;
import com.disney.wdpro.opp.dine.util.OppDinePlanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0086\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "ignoreDontMissOutAnimation", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "isInEditMode", "buildDinePlanCartViewModel", "createCartEmptyRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "buildAllCartItemRecyclerModels", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanCartViewModelBuilder", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel$Builder;", "createCartItemFooterRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemFooterRecyclerModel;", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "needToShowDinePlanOptions", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "isCartEntryEligibleForEntitlement", "createFooterRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "getDinePlanCartFooterCopyModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "buildDinePlanCartWarningRecyclerModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuildDinePlanViewModelUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildDinePlanViewModelUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1869#2,2:209\n1869#2,2:211\n*S KotlinDebug\n*F\n+ 1 BuildDinePlanViewModelUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildDinePlanViewModelUseCase\n*L\n87#1:209,2\n141#1:211,2\n*E\n"})
public final class BuildDinePlanViewModelUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;
    private boolean ignoreDontMissOutAnimation;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;
    private DinePlanCartViewModel viewModel;

    @Inject
    public BuildDinePlanViewModelUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderDinePlanCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final void buildAllCartItemRecyclerModels(DinePlanCartViewModel.Builder dinePlanCartViewModelBuilder) {
        Cart cart = this.repository.getCart();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Collection<CartEntry> cartEntryList = cart.getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        for (CartEntry cartEntry : cartEntryList) {
            CartCardRecyclerModelWrapper.Builder builderBuildCartCardRecyclerModel = DinePlanCardsModelUtils.buildCartCardRecyclerModel(cartEntry, cart, DinePlanCardsModelUtils.getCartCardCopyModelFromCopyProvider(this.copyProvider));
            Intrinsics.checkNotNull(cartEntry);
            CartItemFooterRecyclerModel cartItemFooterRecyclerModelCreateCartItemFooterRecyclerModel = createCartItemFooterRecyclerModel(cartEntry);
            builderBuildCartCardRecyclerModel.setFooterRecyclerModel(cartItemFooterRecyclerModelCreateCartItemFooterRecyclerModel);
            builderBuildCartCardRecyclerModel.enableEditableButtons();
            if (cartItemFooterRecyclerModelCreateCartItemFooterRecyclerModel instanceof CartItemFooterIncludedWithMealsRecyclerModel) {
                CartCardRecyclerModelWrapper cartCardRecyclerModelWrapperBuild = builderBuildCartCardRecyclerModel.build();
                Intrinsics.checkNotNullExpressionValue(cartCardRecyclerModelWrapperBuild, "build(...)");
                arrayList2.add(cartCardRecyclerModelWrapperBuild);
            } else {
                CartCardRecyclerModelWrapper cartCardRecyclerModelWrapperBuild2 = builderBuildCartCardRecyclerModel.build();
                Intrinsics.checkNotNullExpressionValue(cartCardRecyclerModelWrapperBuild2, "build(...)");
                arrayList.add(cartCardRecyclerModelWrapperBuild2);
            }
        }
        dinePlanCartViewModelBuilder.setProductCards((List<CartCardRecyclerModelWrapper>) arrayList).setIncludedWithDinePlanCards((List<CartCardRecyclerModelWrapper>) arrayList2).setDinePlanCartFooterRecyclerModel(createFooterRecyclerModel());
    }

    private final DinePlanCartViewModel buildDinePlanCartViewModel() {
        Facility facility = this.repository.getFacility();
        String name = facility.getName();
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        FacilityDetailRecyclerModel facilityDetailRecyclerModel = new FacilityDetailRecyclerModel(name, RecyclerModelMapper.buildFacilityLocationFormattedString(facility.getLocationParkResort(), facility.getLocationLandArea()), true, (String) null, 8, (DefaultConstructorMarker) null);
        DinePlanCartViewModel.Builder builder = new DinePlanCartViewModel.Builder();
        builder.setFacilityDetailRecyclerModel(facilityDetailRecyclerModel);
        builder.setCartEmptyRecyclerModel(createCartEmptyRecyclerModel());
        builder.editMode(this.repository.isInEditMode());
        if (!this.repository.isCartEmpty()) {
            buildAllCartItemRecyclerModels(builder);
            buildDinePlanCartWarningRecyclerModel(builder);
        }
        DinePlanCartViewModel dinePlanCartViewModelBuild = builder.build();
        this.repository.setDinePlanCartViewModel(dinePlanCartViewModelBuild);
        return dinePlanCartViewModelBuild;
    }

    private final void buildDinePlanCartWarningRecyclerModel(DinePlanCartViewModel.Builder dinePlanCartViewModelBuilder) {
        CartDinePlanInfo cartDinePlanInfo = this.repository.getCart().getCartDinePlanInfo();
        if (cartDinePlanInfo == null) {
            return;
        }
        List unfilledItems = cartDinePlanInfo.getUnfilledItems();
        List list = unfilledItems != null ? CollectionsKt.toList(unfilledItems) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        String foodCategory = ((UnfilledDinePlan) list.get(0)).getFoodCategory();
        boolean z = !this.ignoreDontMissOutAnimation;
        String cartDDPDoNotMissBannerTitle = this.copyProvider.getCartDDPDoNotMissBannerTitle();
        MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
        Intrinsics.checkNotNull(foodCategory);
        dinePlanCartViewModelBuilder.setMissOutBanner(new DinePlanCartWarningRecyclerModel(foodCategory, z, new DinePlanCartWarningBannerCopyModel(cartDDPDoNotMissBannerTitle, mobileOrderCopyProvider.cartDDPDoNotMissBannerDescription(foodCategory), this.copyProvider.getCartDDPDoNotMissBannerAddItemCTA())));
        this.ignoreDontMissOutAnimation = true;
    }

    private final DinePlanCartEmptyRecyclerModel createCartEmptyRecyclerModel() {
        return new DinePlanCartEmptyRecyclerModel(this.copyProvider.getCartDDPEmptyTitle(), this.copyProvider.getCartDDPEmptyMessage(), this.copyProvider.getCartDDPEmptyViewMenuCTA());
    }

    private final CartItemFooterRecyclerModel createCartItemFooterRecyclerModel(CartEntry cartEntry) {
        return DinePlanCardsModelUtils.buildCartItemFooterRecyclerModel(this.repository.getCart(), cartEntry, needToShowDinePlanOptions(cartEntry, this.repository.getCart()), DinePlanCardsModelUtils.getCartCardCopyModelFromCopyProvider(this.copyProvider).getDdpCartItemFooterCopyModel());
    }

    private final DinePlanCartFooterRecyclerModel createFooterRecyclerModel() {
        DinePlanCartFooterRecyclerModel.Builder builder = new DinePlanCartFooterRecyclerModel.Builder();
        builder.setCopyModel(getDinePlanCartFooterCopyModel());
        CartDinePlanInfo cartDinePlanInfo = this.repository.getCart().getCartDinePlanInfo();
        if (cartDinePlanInfo == null) {
            builder.setTotalPrice(this.repository.getCart().getSubtotal());
        } else {
            builder.setTotalPrice(cartDinePlanInfo.getOutOfPocketTotal());
            List<DinePlanCouponItem> listBuildDinePlanCouponItemList = DinePlanCardsModelUtils.buildDinePlanCouponItemList(cartDinePlanInfo.getEntitlementCostDetails());
            Intrinsics.checkNotNull(listBuildDinePlanCouponItemList);
            builder.setDinePlanCouponItems(listBuildDinePlanCouponItemList);
            builder.setShowWarningMealMessage(this.repository.isDoubleEntitlementFacility());
        }
        return builder.build();
    }

    private final DinePlanCartFooterCopyModel getDinePlanCartFooterCopyModel() {
        return new DinePlanCartFooterCopyModel(this.copyProvider.getCartDDPFooterSubtotal(), this.copyProvider.getCartDDPFooterDiningPlanTotal(), this.copyProvider.getCartDDPFooterReviewOrderSummaryCTA(), this.copyProvider.getCartDDPFooterAddMoreItemsCTA(), this.copyProvider.getCartDDPFooterModifyOrderCTA(), this.copyProvider.getOrderDetailDoubleEntitlementsDisclaimer());
    }

    private final boolean needToShowDinePlanOptions(CartEntry cartEntry, Cart cart) {
        return cart.getCartEntryDinePlanInfo(cartEntry) != null || isCartEntryEligibleForEntitlement(cartEntry);
    }

    @NotNull
    public final DinePlanCartViewModel invoke(boolean isInEditMode) {
        this.repository.setIsInEditMode(isInEditMode);
        this.viewModel = buildDinePlanCartViewModel();
        if (this.repository.isInEditMode()) {
            DinePlanCartViewModel dinePlanCartViewModel = this.viewModel;
            if (dinePlanCartViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                dinePlanCartViewModel = null;
            }
            dinePlanCartViewModel.enableEditMode();
        }
        DinePlanCartViewModel dinePlanCartViewModel2 = this.viewModel;
        if (dinePlanCartViewModel2 != null) {
            return dinePlanCartViewModel2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final boolean isCartEntryEligibleForEntitlement(@NotNull CartEntry cartEntry) {
        List list;
        Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
        List eligibleDinePlanCouponList = cartEntry.getProduct().getEligibleDinePlanCouponList();
        List<DinePlanCoupon> list2 = eligibleDinePlanCouponList != null ? CollectionsKt.toList(eligibleDinePlanCouponList) : null;
        if (!this.repository.isGuestFacilityCouponMapEmpty() && (list = list2) != null && !list.isEmpty()) {
            for (DinePlanCoupon dinePlanCoupon : list2) {
                String strGenerateCouponKey = OppDinePlanUtils.generateCouponKey(dinePlanCoupon.getCode(), dinePlanCoupon.getYear());
                MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository = this.repository;
                Intrinsics.checkNotNull(strGenerateCouponKey);
                if (mobileOrderDinePlanCartRepository.getCouponPair(strGenerateCouponKey) != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
