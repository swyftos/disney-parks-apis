package com.disney.wdpro.opp.dine.ui.util;

import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.opp.dine.common.OppDinePlanUtils;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifierDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.ui.model.CartCardCopyModel;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterCopyModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemFooterUtils;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyCopyModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class DinePlanCardsModelUtils {
    private DinePlanCardsModelUtils() {
    }

    public static CartCardRecyclerModelWrapper.Builder buildCartCardRecyclerModel(CartEntry cartEntry, Cart cart, CartCardCopyModel cartCardCopyModel) {
        return buildCartCardRecyclerModel(cartEntry, cart, true, cartCardCopyModel);
    }

    public static CartItemFooterRecyclerModel buildCartItemFooterRecyclerModel(Cart cart, CartEntry cartEntry, boolean z, int i, boolean z2, CartItemFooterCopyModel cartItemFooterCopyModel) {
        CartEntryDinePlanInfo dinePlanInfoForCartEntry = cart.getDinePlanInfoForCartEntry(cartEntry);
        int modifiersTotalExtraPriceNotCovered = z ? i : getModifiersTotalExtraPriceNotCovered(dinePlanInfoForCartEntry);
        boolean z3 = modifiersTotalExtraPriceNotCovered > 0 || z;
        if (dinePlanInfoForCartEntry != null) {
            return dinePlanInfoForCartEntry.isIncluded() ? DinePlanCartItemFooterUtils.createForIncluded(cartEntry.getId(), z3, modifiersTotalExtraPriceNotCovered, cartItemFooterCopyModel) : DinePlanCartItemFooterUtils.createWithDinePlan(cartEntry.getId(), dinePlanInfoForCartEntry.getEntitlementCost(), OppDinePlanUtils.getDinePlanCouponType(dinePlanInfoForCartEntry.getCouponCode()), z2, z3, modifiersTotalExtraPriceNotCovered, false, true, cartItemFooterCopyModel);
        }
        return z ? DinePlanCartItemFooterUtils.createCash(cartEntry.getId(), cartEntry.getEntryFullPrice(), i, z2, cartItemFooterCopyModel) : DinePlanCartItemFooterUtils.createCash(cartEntry.getId(), cartEntry.getEntryFullPrice(), z2, cartItemFooterCopyModel);
    }

    private static ReceiptModifierComboMealRecyclerModel buildComboMealRecyclerModel(String str, CartEntryModifier cartEntryModifier, MenuProduct menuProduct, boolean z, Map<String, CartEntryModifierDinePlanInfo> map) {
        ReceiptModifierComboMealRecyclerModel.Builder builderAddModifier = new ReceiptModifierComboMealRecyclerModel.Builder(str, cartEntryModifier.getName()).addModifier(new ReceiptModifierRecyclerModel.Builder().setId(str).setModifierName(cartEntryModifier.getName()).setProductName(menuProduct.getName()).setPrice(getModifierPrice(z, cartEntryModifier, map)).setType(1).setIsComboMeal(true).build());
        Collection<CartEntryModifier> modifiersCollection = cartEntryModifier.getModifiersCollection();
        if (!d.a(modifiersCollection)) {
            for (CartEntryModifier cartEntryModifier2 : modifiersCollection) {
                builderAddModifier.addModifier(new ReceiptModifierRecyclerModel.Builder().setId(str).setModifierName(cartEntryModifier2.getName()).setProductName(cartEntryModifier2.getProduct().getName()).setType(cartEntryModifier2.isRequired() ? 1 : 2).setIsComboMeal(true).setPrice(getModifierPrice(z, cartEntryModifier2, map)).build());
            }
        }
        return builderAddModifier.build();
    }

    public static List<DinePlanCouponItem> buildDinePlanCouponItemList(List<? extends EntitlementCost> list) {
        HashMap mapT = q1.t();
        if (!CollectionUtils.isNullOrEmpty(list)) {
            for (EntitlementCost entitlementCost : list) {
                int dinePlanCouponType = OppDinePlanUtils.getDinePlanCouponType(entitlementCost.getCouponCode());
                int entitlementCost2 = entitlementCost.getEntitlementCost();
                DinePlanCouponItem dinePlanCouponItem = (DinePlanCouponItem) mapT.get(Integer.valueOf(dinePlanCouponType));
                if (dinePlanCouponItem != null) {
                    entitlementCost2 += dinePlanCouponItem.getCount();
                }
                mapT.put(Integer.valueOf(dinePlanCouponType), new DinePlanCouponItem(dinePlanCouponType, entitlementCost2));
            }
        }
        return n1.j(mapT.values());
    }

    public static CartCardCopyModel getCartCardCopyModelFromCopyProvider(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new CartCardCopyModel(new DinePlanCartItemModifyCopyModel(mobileOrderCopyProvider.getCartDDPItemEdit(), mobileOrderCopyProvider.getCartDDPItemDelete()), new CartItemFooterCopyModel(mobileOrderCopyProvider.getCartDDPItemChangeDiningPlanOptions(), mobileOrderCopyProvider.getCartDDPItemPerEntree()));
    }

    private static int getModifierPrice(boolean z, CartEntryModifier cartEntryModifier, Map<String, CartEntryModifierDinePlanInfo> map) {
        CartEntryModifierDinePlanInfo cartEntryModifierDinePlanInfo;
        if (!z || (cartEntryModifierDinePlanInfo = map.get(cartEntryModifier.getModifierProductUniqueId())) == null) {
            return cartEntryModifier.getProduct().getPrice();
        }
        if (cartEntryModifierDinePlanInfo.isDiningPlanEligible()) {
            return 0;
        }
        return cartEntryModifierDinePlanInfo.getPriceInCents();
    }

    public static int getModifiersTotalExtraPriceNotCovered(CartEntryDinePlanInfo cartEntryDinePlanInfo) {
        int priceInCents = 0;
        if (cartEntryDinePlanInfo != null && !CollectionUtils.isNullOrEmpty(cartEntryDinePlanInfo.getCartEntryModifierDinePlanInfoMap())) {
            for (CartEntryModifierDinePlanInfo cartEntryModifierDinePlanInfo : cartEntryDinePlanInfo.getCartEntryModifierDinePlanInfoMap().values()) {
                if (!cartEntryModifierDinePlanInfo.isDiningPlanEligible()) {
                    priceInCents += cartEntryModifierDinePlanInfo.getPriceInCents();
                }
            }
        }
        return priceInCents;
    }

    public static CartCardRecyclerModelWrapper.Builder buildCartCardRecyclerModel(CartEntry cartEntry, Cart cart, boolean z, CartCardCopyModel cartCardCopyModel) {
        boolean z2;
        MenuProduct product = cartEntry.getProduct();
        CartCardRecyclerModelWrapper.Builder productImageUrl = new CartCardRecyclerModelWrapper.Builder(cartEntry.getId(), cartCardCopyModel).setItemTrackerId(cartEntry.getItemTrackerId()).setTitleRecyclerModel(new CartItemTitleRecyclerModel(product.getId(), product.getName(), product.getPrice())).setProductImageUrl(product.getDetailImageUrl());
        Map cartEntryModifierDinePlanInfoMap = null;
        if (z) {
            CartEntryDinePlanInfo dinePlanInfoForCartEntry = cart.getDinePlanInfoForCartEntry(cartEntry);
            cartEntryModifierDinePlanInfoMap = dinePlanInfoForCartEntry != null ? dinePlanInfoForCartEntry.getCartEntryModifierDinePlanInfoMap() : null;
            z2 = !CollectionUtils.isNullOrEmpty(cartEntryModifierDinePlanInfoMap);
        } else {
            z2 = false;
        }
        Collection<CartEntryModifier> modifiersCollection = cartEntry.getModifiersCollection();
        String id = cartEntry.getId();
        if (!CollectionUtils.isNullOrEmpty(modifiersCollection)) {
            for (CartEntryModifier cartEntryModifier : modifiersCollection) {
                MenuProduct product2 = cartEntryModifier.getProduct();
                if (product.isComboMeal()) {
                    productImageUrl.addComboMealRecyclerModel(buildComboMealRecyclerModel(id, cartEntryModifier, product2, z2, cartEntryModifierDinePlanInfoMap));
                } else {
                    productImageUrl.addModifierRecyclerModel(new ReceiptModifierRecyclerModel.Builder().setId(id).setModifierName(cartEntryModifier.getName()).setProductName(product2.getName()).setPrice(getModifierPrice(z2, cartEntryModifier, cartEntryModifierDinePlanInfoMap)).setType(cartEntryModifier.isRequired() ? 1 : 2).build());
                }
            }
        }
        return productImageUrl;
    }

    public static CartItemFooterRecyclerModel buildCartItemFooterRecyclerModel(Cart cart, CartEntry cartEntry, boolean z, CartItemFooterCopyModel cartItemFooterCopyModel) {
        return buildCartItemFooterRecyclerModel(cart, cartEntry, false, -1, z, cartItemFooterCopyModel);
    }
}
