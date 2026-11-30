package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.content.Context;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.CartUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.EmptyCartAccessibilityDA;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.adapter.BaseItemCountDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseTotalDiscountDA;
import com.disney.wdpro.opp.dine.review.adapter.ItemCountDA;
import com.disney.wdpro.opp.dine.review.adapter.TotalDiscountAccessibilityDA;
import com.disney.wdpro.opp.dine.review.adapter.TotalDiscountDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.BaseDinePlanCartViewAdapter;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterDinePlanAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterWithDinePlanDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemFooterBaseDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemModifyDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemWithImageDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartViewModeWrapper;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.PromoLineItemAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.ReviewAndPurchasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020\u00182\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0002¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0002¢\u0006\u0004\b/\u0010,J#\u00101\u001a\b\u0012\u0004\u0012\u0002000-2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0002¢\u0006\u0004\b1\u0010,J\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010:J\u0017\u0010=\u001a\u00020\u00182\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b?\u0010:J\r\u0010@\u001a\u00020\u0018¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\bB\u00105R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010CR\u0011\u0010F\u001a\u0002068F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartViewAdapter;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/BaseDinePlanCartViewAdapter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;", "emptyCartViewActions", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemFooterBaseDA$CartItemFooterViewActions;", "cartItemFooterViewActions", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;", "cartUpsellItemActions", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;", "cartFooterListener", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemModifyDA$Listener;", "itemModifyListener", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;", "bannerListener", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "promoLineListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemFooterBaseDA$CartItemFooterViewActions;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemModifyDA$Listener;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "cartViewModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "editMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setCartDetails", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;Z)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CartCardRecyclerModelWrapper;", "productCards", "includedWithMeals", "showCartCards", "(Ljava/util/List;Ljava/util/List;)V", "cardsWrapper", "isIncludedWithMeals", "appendItemsAndSetAccessibility", "(Ljava/util/List;Z)V", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "cardDetails", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageUrl", "addTitleAndModifiers", "(Ljava/util/List;Ljava/lang/String;)V", "removeUnneededViewType", "(Ljava/util/List;)Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "getModifiers", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "getComboModifiers", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "recyclerModel", "insertUpsellItem", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "originalUpsellIndex", "replaceUpsellItem", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;I)V", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "model", "showDontMissOutBanner", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "showEditMode", "notifyCartFooterChanged", "()V", "displayUpsellItem", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "getFirstProductPosition", "()I", "firstProductPosition", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlanCartViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlanCartViewAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n774#2:346\n865#2,2:347\n1563#2:349\n1634#2,3:350\n774#2:353\n865#2,2:354\n1563#2:356\n1634#2,3:357\n*S KotlinDebug\n*F\n+ 1 DinePlanCartViewAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartViewAdapter\n*L\n259#1:346\n259#1:347,2\n260#1:349\n260#1:350,3\n267#1:353\n267#1:354,2\n268#1:356\n268#1:357,3\n*E\n"})
public final class DinePlanCartViewAdapter extends BaseDinePlanCartViewAdapter {
    public static final int $stable = 8;
    private DinePlanCartViewModel cartViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinePlanCartViewAdapter(@NotNull Context context, @Nullable EmptyCartDA.EmptyCartViewActions emptyCartViewActions, @Nullable DinePlanCartItemFooterBaseDA.CartItemFooterViewActions cartItemFooterViewActions, @Nullable CartUpsellDA.CartUpsellItemActions cartUpsellItemActions, @Nullable DinePlanCartFooterDA.Listener listener, @Nullable DinePlanCartItemModifyDA.Listener listener2, @Nullable DinePlanCartWarningBannerDA.Listener listener3, @NotNull BasePromoLineItemDA.ActionListener actionListener) {
        super(listener2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionListener, "promoLineListener");
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2902, new DinePlanCartItemWithImageDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2021, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterCashDA(cartItemFooterViewActions), new CartItemFooterCashAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2022, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterWithDinePlanDA(cartItemFooterViewActions), new CartItemFooterDinePlanAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2023, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterIncludedDA(cartItemFooterViewActions), new CartItemFooterIncludedAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(BaseItemCountDA.VIEW_TYPE, new ItemCountDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2020, new com.disney.wdpro.support.recyclerview.a(new DinePlanCartIncludedWithMealsHeaderDA(Integer.valueOf(R.layout.opp_dine_plan_cart_included_with_meal_header_view)), new DinePlanCartIncludedWithMealsHeaderAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2019, new DinePlanCartDividerDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(BaseTotalDiscountDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new TotalDiscountDA(), new TotalDiscountAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(EmptyCartDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new EmptyCartDA(emptyCartViewActions), new EmptyCartAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(CartUpsellDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new CartUpsellDA(cartUpsellItemActions, context), new CartUpsellAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(DinePlanCartFooterDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new DinePlanCartFooterDA(listener), new DinePlanCartFooterAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(DinePlanCartWarningBannerDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new DinePlanCartWarningBannerDA(listener3), new DinePlanCartWarningBannerAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2103, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchasePromoLineItemDA(actionListener), new PromoLineItemAccessibilityDA()));
    }

    private final void addTitleAndModifiers(List<com.disney.wdpro.fnb.commons.adapter.b> cardDetails, String imageUrl) {
        List<com.disney.wdpro.fnb.commons.adapter.b> list = cardDetails;
        if (list == null || list.isEmpty()) {
            return;
        }
        CartItemTitleRecyclerModel cartItemTitleRecyclerModel = (com.disney.wdpro.fnb.commons.adapter.b) cardDetails.get(0);
        if (cartItemTitleRecyclerModel instanceof CartItemTitleRecyclerModel) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(new DinePlanCartViewModeWrapper(imageUrl, cartItemTitleRecyclerModel, getModifiers(cardDetails), getComboModifiers(cardDetails)));
        }
    }

    private final void appendItemsAndSetAccessibility(List<CartCardRecyclerModelWrapper> cardsWrapper, boolean isIncludedWithMeals) {
        int size = cardsWrapper.size();
        int i = size - 1;
        for (int i2 = 0; i2 < size; i2++) {
            CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper = cardsWrapper.get(i2);
            CartItemTitleRecyclerModel titleRecyclerModel = cartCardRecyclerModelWrapper.getTitleRecyclerModel();
            if (titleRecyclerModel != null) {
                titleRecyclerModel.setIncludedWithMealsAccessibility(isIncludedWithMeals);
                titleRecyclerModel.setPositionAccessibility(i2 + 1);
                titleRecyclerModel.setTotalItemsAccessibility(size);
            }
            addTitleAndModifiers(cartCardRecyclerModelWrapper.getCardDetails(), cartCardRecyclerModelWrapper.getProductImageUrl());
            List list = ((com.disney.wdpro.commons.adapter.e) this).items;
            List<com.disney.wdpro.fnb.commons.adapter.b> cardDetails = cartCardRecyclerModelWrapper.getCardDetails();
            Intrinsics.checkNotNullExpressionValue(cardDetails, "getCardDetails(...)");
            list.addAll(removeUnneededViewType(cardDetails));
            if (i2 != i) {
                addDivider();
            }
        }
    }

    private final List<ReceiptModifierComboMealRecyclerModel> getComboModifiers(List<com.disney.wdpro.fnb.commons.adapter.b> cardDetails) {
        ArrayList<ReceiptModifierComboMealRecyclerModel> arrayList = new ArrayList();
        for (Object obj : cardDetails) {
            if (((com.disney.wdpro.fnb.commons.adapter.b) obj) instanceof ReceiptModifierComboMealRecyclerModel) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ReceiptModifierComboMealRecyclerModel receiptModifierComboMealRecyclerModel : arrayList) {
            Intrinsics.checkNotNull(receiptModifierComboMealRecyclerModel, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel");
            arrayList2.add(receiptModifierComboMealRecyclerModel);
        }
        return arrayList2;
    }

    private final List<ReceiptModifierRecyclerModel> getModifiers(List<com.disney.wdpro.fnb.commons.adapter.b> cardDetails) {
        ArrayList<ReceiptModifierRecyclerModel> arrayList = new ArrayList();
        for (Object obj : cardDetails) {
            if (((com.disney.wdpro.fnb.commons.adapter.b) obj) instanceof ReceiptModifierRecyclerModel) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ReceiptModifierRecyclerModel receiptModifierRecyclerModel : arrayList) {
            Intrinsics.checkNotNull(receiptModifierRecyclerModel, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel");
            arrayList2.add(receiptModifierRecyclerModel);
        }
        return arrayList2;
    }

    private final void insertUpsellItem(CartUpsellRecyclerModel recyclerModel) {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        DinePlanCartViewModel dinePlanCartViewModel = this.cartViewModel;
        if (dinePlanCartViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cartViewModel");
            dinePlanCartViewModel = null;
        }
        int iLastIndexOf = list.lastIndexOf(dinePlanCartViewModel.getCartFooterRecyclerModel());
        int i = iLastIndexOf - 1;
        if (iLastIndexOf == -1 || i == -1) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(i, recyclerModel);
        notifyItemInserted(i);
        notifyItemChanged(iLastIndexOf + 1);
    }

    private final List<com.disney.wdpro.fnb.commons.adapter.b> removeUnneededViewType(List<com.disney.wdpro.fnb.commons.adapter.b> cardDetails) {
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DinePlanCartViewAdapter.removeUnneededViewType$lambda$0((com.disney.wdpro.fnb.commons.adapter.b) obj));
            }
        };
        cardDetails.removeIf(new Predicate() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DinePlanCartViewAdapter.removeUnneededViewType$lambda$1(function1, obj);
            }
        });
        return cardDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeUnneededViewType$lambda$0(com.disney.wdpro.fnb.commons.adapter.b bVar) {
        return (bVar instanceof CartItemTitleRecyclerModel) || (bVar instanceof ReceiptModifierRecyclerModel) || (bVar instanceof ReceiptModifierComboMealRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeUnneededViewType$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void replaceUpsellItem(CartUpsellRecyclerModel recyclerModel, int originalUpsellIndex) {
        ((com.disney.wdpro.commons.adapter.e) this).items.set(originalUpsellIndex, recyclerModel);
        notifyItemChanged(originalUpsellIndex);
    }

    private final void showCartCards(List<CartCardRecyclerModelWrapper> productCards, List<CartCardRecyclerModelWrapper> includedWithMeals) {
        appendItemsAndSetAccessibility(productCards, false);
        List<CartCardRecyclerModelWrapper> list = includedWithMeals;
        if (list == null || list.isEmpty()) {
            return;
        }
        addIncludedWithMealHeader(includedWithMeals.size());
        appendItemsAndSetAccessibility(includedWithMeals, true);
    }

    public final void displayUpsellItem(@Nullable CartUpsellRecyclerModel recyclerModel) {
        DinePlanCartViewModel dinePlanCartViewModel;
        if (recyclerModel == null || (dinePlanCartViewModel = this.cartViewModel) == null) {
            return;
        }
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        if (dinePlanCartViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cartViewModel");
            dinePlanCartViewModel = null;
        }
        int iLastIndexOf = list.lastIndexOf(dinePlanCartViewModel.getCartUpsellRecyclerModel());
        if (iLastIndexOf == -1) {
            insertUpsellItem(recyclerModel);
        } else {
            replaceUpsellItem(recyclerModel, iLastIndexOf);
        }
    }

    public final int getFirstProductPosition() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        DinePlanCartViewModel dinePlanCartViewModel = this.cartViewModel;
        if (dinePlanCartViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cartViewModel");
            dinePlanCartViewModel = null;
        }
        return list.indexOf(dinePlanCartViewModel.getProductCards().get(0).getCardDetails().get(0));
    }

    public final void notifyCartFooterChanged() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        DinePlanCartViewModel dinePlanCartViewModel = this.cartViewModel;
        if (dinePlanCartViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cartViewModel");
            dinePlanCartViewModel = null;
        }
        int iIndexOf = list.indexOf(dinePlanCartViewModel.getCartFooterRecyclerModel());
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public final void setCartDetails(@NotNull DinePlanCartViewModel cartViewModel) {
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        setCartDetails(cartViewModel, false);
    }

    public final void showDontMissOutBanner(@Nullable DinePlanCartWarningRecyclerModel model) {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(1, model);
        notifyItemInserted(1);
    }

    public final void showEditMode(@NotNull DinePlanCartViewModel cartViewModel) {
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        setCartDetails(cartViewModel, true);
    }

    private final void setCartDetails(DinePlanCartViewModel cartViewModel, boolean editMode) {
        this.cartViewModel = cartViewModel;
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(cartViewModel.getFacilityDetailRecyclerModel());
        if (cartViewModel.getProductCards().isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(cartViewModel.getCartEmptyRecyclerModel());
        } else {
            if (cartViewModel.hasToShowWarningBanner()) {
                if (editMode) {
                    ((com.disney.wdpro.commons.adapter.e) this).items.add(cartViewModel.getCartWarningRecyclerModel());
                }
                addDivider();
            }
            showCartCards(cartViewModel.getProductCards(), cartViewModel.getIncludedWithDinePlanCards());
            if (cartViewModel.getCartUpsellRecyclerModel() != null) {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(cartViewModel.getCartUpsellRecyclerModel());
            } else {
                addDivider();
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.add(cartViewModel.getCartFooterRecyclerModel());
        }
        notifyDataSetChanged();
    }
}
