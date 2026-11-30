package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderEntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductCategoryInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanFoodCategory;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.MooOrderStoreAttributes;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderDinePlanItem;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderDinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderDinePlanProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderEntitlement;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderEntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderNonDinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderNonDinePlanProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooOrderProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppMooTotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupGeolocation;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupType;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.ProductCategoryInfo;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OppMooOrderPromotion;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.data.services.util.MapperUtils;
import com.disney.wdpro.opp.dine.data.services.util.ProductPriceUtils;
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.x0;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnfmdata.data.Order;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MooOrderMapper {
    private MooOrderMapper() {
    }

    private static OppOrder.Builder buildOrderProducts(OppMooOrder oppMooOrder, OppOrder.Builder builder) {
        int itemTrackerId;
        OppMooOrderEntitlement entitlements = oppMooOrder.getEntitlements();
        List<OppMooOrderDinePlanItem> diningPlanItems = entitlements.getDiningPlanItems();
        List<OppMooOrderNonDinePlanProduct> nonDiningPlanItems = entitlements.getNonDiningPlanItems();
        List<OppMooOrderEntitlementCost> entitlementCost = entitlements.getEntitlementCost();
        if (!CollectionUtils.isNullOrEmpty(entitlementCost)) {
            for (OppMooOrderEntitlementCost oppMooOrderEntitlementCost : entitlementCost) {
                builder.addEntitlementCost(new OppOrderEntitlementCost(oppMooOrderEntitlementCost.getCouponCode(), oppMooOrderEntitlementCost.getYear(), oppMooOrderEntitlementCost.getEntitlementCount()));
            }
        }
        ArrayList arrayListI = n1.i();
        List<OppMooOrderPromotion> promotions = oppMooOrder.getPromotions();
        x0 x0VarJ = !CollectionUtils.isNullOrEmpty(promotions) ? q1.J(promotions, new k<OppMooOrderPromotion, String>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.MooOrderMapper.1
            public String apply(OppMooOrderPromotion oppMooOrderPromotion) {
                return oppMooOrderPromotion.getId();
            }
        }) : null;
        if (!CollectionUtils.isNullOrEmpty(diningPlanItems)) {
            for (OppMooOrderDinePlanItem oppMooOrderDinePlanItem : diningPlanItems) {
                List<OppMooOrderDinePlanProduct> items = oppMooOrderDinePlanItem.getItems();
                if (CollectionUtils.isNullOrEmpty(items)) {
                    oppMooOrderDinePlanItem.getCouponCode();
                } else {
                    String couponCode = oppMooOrderDinePlanItem.getCouponCode();
                    int entitlementCost2 = oppMooOrderDinePlanItem.getEntitlementCost();
                    if (items.size() <= 1) {
                        itemTrackerId = -1;
                        break;
                    }
                    Iterator<OppMooOrderDinePlanProduct> it = items.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            itemTrackerId = -1;
                            break;
                        }
                        OppMooOrderDinePlanProduct next = it.next();
                        if (next.getFoodCategory().contains(DinePlanFoodCategory.ENTREE)) {
                            itemTrackerId = next.getItemTrackerId();
                            break;
                        }
                    }
                    for (OppMooOrderDinePlanProduct oppMooOrderDinePlanProduct : items) {
                        arrayListI.add(mapOppMooOrderDinePlanProductToOpp(oppMooOrderDinePlanProduct, couponCode, entitlementCost2, (itemTrackerId == -1 || itemTrackerId == oppMooOrderDinePlanProduct.getItemTrackerId()) ? false : true, x0VarJ));
                    }
                }
            }
        }
        if (!CollectionUtils.isNullOrEmpty(nonDiningPlanItems)) {
            Iterator<OppMooOrderNonDinePlanProduct> it2 = nonDiningPlanItems.iterator();
            while (it2.hasNext()) {
                arrayListI.add(mapOppMooOrderNonDinePlanProductToOpp(it2.next(), x0VarJ));
            }
        }
        return builder.setProductList(VnOrderMapper.sortOrderProductList(arrayListI));
    }

    static Date getMenuTimeInDateObject(String str) {
        if (y.b(str)) {
            return null;
        }
        return Utils.DateTime.getCurrentDateFromTime(str);
    }

    public static int getOrderState(String str) {
        return VnOrderMapper.getOrderState(Order.State.fromString(str));
    }

    private static boolean isRequiredModifier(boolean z, OppMooOrderProduct oppMooOrderProduct) {
        return z || CollectionUtils.isNullOrEmpty(oppMooOrderProduct.getAddOns());
    }

    private static boolean isRequiredSubModifier(boolean z, OppMooOrderProduct oppMooOrderProduct) {
        return z && CollectionUtils.isNullOrEmpty(oppMooOrderProduct.getAddOns());
    }

    public static p<OppOrder> mapMooOrderToOppOrder(OppMooOrder oppMooOrder) {
        if (oppMooOrder == null) {
            return p.a();
        }
        OppMooOrder.FacilityInfo facility = oppMooOrder.getFacility();
        OppOrder.Builder orderTotal = setOrderTotal(oppMooOrder, buildOrderProducts(oppMooOrder, new OppOrder.Builder().setId(oppMooOrder.getOrderId()).setUserId(oppMooOrder.getSwid()).setDateCreated(oppMooOrder.getDateCreated()).setDateUpdated(oppMooOrder.getDateUpdated()).setOrderState(getOrderState(oppMooOrder.getOrderState())).setSubmissionResult(mapSubmissionResult(oppMooOrder.getSubmissionResult())).setOrderVisibleUntil(oppMooOrder.getOrderVisibleUntil()).setOrderCancellable(oppMooOrder.isOrderCancellable()).setOrderModifiable(oppMooOrder.isModifiable()).setSubmittable(oppMooOrder.isSubmittable()).setPrimaryStatus(mapOrderStatusText(oppMooOrder.getOrderStateDescription(), oppMooOrder)).setSecondaryStatus(mapOrderStatusText(oppMooOrder.getOrderStateInstructions(), oppMooOrder)).setCallToActionText(oppMooOrder.getCallToActionText()).setPackagingOption(MapperUtils.getPackagingOption(oppMooOrder.getStoreAttributes())).setMealPeriodType(oppMooOrder.getMealPeriodType()).setTaxInclusive(MapperUtils.getTaxInclusive(oppMooOrder.getStoreAttributes()))));
        if (facility != null) {
            String facilityMenuStartTime = facility.getFacilityMenuStartTime();
            String facilityMenuEndTime = facility.getFacilityMenuEndTime();
            orderTotal.setFacilityId(facility.getFacilityId()).setStandName(facility.getFacilityName()).setStandAncestorLocationParkResort(VnMenuMapper.removeWaterOrThemeParkFromParkName(facility.getAncestorLocationParkResort())).setStandAncestorLocationLandArea(facility.getAncestorLocationLandArea()).setMenuStartTime(facilityMenuStartTime).setMenuEndTime(facilityMenuEndTime).setMenuStartTimeDateObj(getMenuTimeInDateObject(facilityMenuStartTime)).setMenuEndTimeDateObj(getMenuTimeInDateObject(facilityMenuEndTime));
        }
        OppMooOrderArrivalWindow arrivalWindow = oppMooOrder.getArrivalWindow();
        if (arrivalWindow != null) {
            orderTotal = MapperUtils.addArrivalWindowToBuilder(orderTotal, arrivalWindow);
        }
        List<OppMooOrderPromotion> promotions = oppMooOrder.getPromotions();
        if (!CollectionUtils.isNullOrEmpty(promotions)) {
            orderTotal = MapperUtils.addPromotionsToBuilder(orderTotal, promotions);
        }
        orderTotal.setDiscountAmountIntCents(oppMooOrder.getDiscountAmountInCents());
        MooOrderStoreAttributes storeAttributes = oppMooOrder.getStoreAttributes();
        if (storeAttributes != null) {
            orderTotal.setSpecialEventHourList(storeAttributes.getSpecialEventHours());
        }
        String strNormalize = OrderPickupType.normalize(oppMooOrder.getPickupType());
        if (strNormalize != null) {
            orderTotal.setPickupType(strNormalize);
        }
        OrderPickupGeolocation orderPickupGeolocationFromMooOrder = OrderPickupGeolocation.fromMooOrder(oppMooOrder);
        if (orderPickupGeolocationFromMooOrder != null) {
            orderTotal.setPickupCoordinates(orderPickupGeolocationFromMooOrder.getCoordinates());
            orderTotal.setPickupDistance(orderPickupGeolocationFromMooOrder.getDistanceMeters());
        }
        orderTotal.setPaymentsList(mapTotalWithPayments(oppMooOrder.getTotalsWithPayments()));
        return p.e(orderTotal.build());
    }

    private static OrderProductModifier mapOppMooOrderDinePlanProductModifierToOpp(OppMooOrderDinePlanProductModifier oppMooOrderDinePlanProductModifier, boolean z, boolean z2, Map<String, OppMooOrderPromotion> map) {
        String itemVNId = oppMooOrderDinePlanProductModifier.getItemVNId();
        OrderProductModifier.Builder promotions = new OrderProductModifier.Builder().setId(itemVNId).setMenuItemId(itemVNId).setRequired(z2).setName(oppMooOrderDinePlanProductModifier.getName()).setPromotions(MapperUtils.transformToOppPromoLineItem(oppMooOrderDinePlanProductModifier.getPromotions(), map));
        if (!oppMooOrderDinePlanProductModifier.isDinePlanEligible() && oppMooOrderDinePlanProductModifier.getPriceInCents() > 0) {
            promotions.setPrice(oppMooOrderDinePlanProductModifier.getPriceInCents());
        }
        ProductCategoryInfo categoryInfo = oppMooOrderDinePlanProductModifier.getCategoryInfo();
        if (z2 && categoryInfo != null) {
            promotions.setOrderProductCategoryInfo(new OrderProductCategoryInfo(categoryInfo.getCategoryId(), categoryInfo.getName()));
        }
        List<OppMooOrderDinePlanProductModifier> addOns = oppMooOrderDinePlanProductModifier.getAddOns();
        if (!CollectionUtils.isNullOrEmpty(addOns)) {
            for (OppMooOrderDinePlanProductModifier oppMooOrderDinePlanProductModifier2 : addOns) {
                promotions.addSubOrderProductModifier(mapOppMooOrderDinePlanProductModifierToOpp(oppMooOrderDinePlanProductModifier2, false, isRequiredSubModifier(z, oppMooOrderDinePlanProductModifier2), map));
            }
        }
        return promotions.build();
    }

    private static OrderProduct mapOppMooOrderDinePlanProductToOpp(OppMooOrderDinePlanProduct oppMooOrderDinePlanProduct, String str, int i, boolean z, Map<String, OppMooOrderPromotion> map) {
        String itemVNId = oppMooOrderDinePlanProduct.getItemVNId();
        boolean zIsComboMeal = oppMooOrderDinePlanProduct.isComboMeal();
        OrderProduct.Builder promotions = new OrderProduct.Builder().setId(itemVNId).setMenuProductId(itemVNId).setCouponCode(str).setItemTrackerId(oppMooOrderDinePlanProduct.getItemTrackerId()).setIncluded(z).setName(oppMooOrderDinePlanProduct.getName()).setProductBasePrice(oppMooOrderDinePlanProduct.getPriceInCents()).setEntitlementCost(i).setQuantity(1).setComboMeal(zIsComboMeal).setPromotions(MapperUtils.transformToOppPromoLineItem(oppMooOrderDinePlanProduct.getPromotions(), map));
        List<T> addOns = oppMooOrderDinePlanProduct.getAddOns();
        int modifierPrice = 0;
        if (!CollectionUtils.isNullOrEmpty(addOns)) {
            for (T t : addOns) {
                OrderProductModifier orderProductModifierMapOppMooOrderDinePlanProductModifierToOpp = mapOppMooOrderDinePlanProductModifierToOpp(t, zIsComboMeal, isRequiredModifier(zIsComboMeal, t), map);
                modifierPrice += ProductPriceUtils.getModifierPrice(orderProductModifierMapOppMooOrderDinePlanProductModifierToOpp);
                promotions.addOrderProductModifier(orderProductModifierMapOppMooOrderDinePlanProductModifierToOpp);
            }
        }
        promotions.setTotalOriginalPrice(oppMooOrderDinePlanProduct.getPriceInCents() + modifierPrice).setTotalPriceAfterDiscount(oppMooOrderDinePlanProduct.getTotalProductAmountAfterDiscountsInCents());
        return promotions.build();
    }

    private static OrderProductModifier mapOppMooOrderNonDinePlanProductModifierToOpp(OppMooOrderNonDinePlanProductModifier oppMooOrderNonDinePlanProductModifier, boolean z, boolean z2, Map<String, OppMooOrderPromotion> map) {
        String itemVNId = oppMooOrderNonDinePlanProductModifier.getItemVNId();
        OrderProductModifier.Builder promotions = new OrderProductModifier.Builder().setId(itemVNId).setMenuItemId(itemVNId).setRequired(z2).setName(oppMooOrderNonDinePlanProductModifier.getName()).setPrice(oppMooOrderNonDinePlanProductModifier.getPriceInCents()).setPromotions(MapperUtils.transformToOppPromoLineItem(oppMooOrderNonDinePlanProductModifier.getPromotions(), map));
        ProductCategoryInfo categoryInfo = oppMooOrderNonDinePlanProductModifier.getCategoryInfo();
        if (z2 && categoryInfo != null) {
            promotions.setOrderProductCategoryInfo(new OrderProductCategoryInfo(categoryInfo.getCategoryId(), categoryInfo.getName()));
        }
        List<OppMooOrderNonDinePlanProductModifier> addOns = oppMooOrderNonDinePlanProductModifier.getAddOns();
        if (!CollectionUtils.isNullOrEmpty(addOns)) {
            for (OppMooOrderNonDinePlanProductModifier oppMooOrderNonDinePlanProductModifier2 : addOns) {
                promotions.addSubOrderProductModifier(mapOppMooOrderNonDinePlanProductModifierToOpp(oppMooOrderNonDinePlanProductModifier2, false, isRequiredSubModifier(z, oppMooOrderNonDinePlanProductModifier2), map));
            }
        }
        return promotions.build();
    }

    private static OrderProduct mapOppMooOrderNonDinePlanProductToOpp(OppMooOrderNonDinePlanProduct oppMooOrderNonDinePlanProduct, Map<String, OppMooOrderPromotion> map) {
        String itemVNId = oppMooOrderNonDinePlanProduct.getItemVNId();
        boolean zIsComboMeal = oppMooOrderNonDinePlanProduct.isComboMeal();
        OrderProduct.Builder promotions = new OrderProduct.Builder().setId(itemVNId).setMenuProductId(itemVNId).setItemTrackerId(oppMooOrderNonDinePlanProduct.getItemTrackerId()).setName(oppMooOrderNonDinePlanProduct.getName()).setProductBasePrice(oppMooOrderNonDinePlanProduct.getPriceInCents()).setQuantity(1).setComboMeal(zIsComboMeal).setPromotions(MapperUtils.transformToOppPromoLineItem(oppMooOrderNonDinePlanProduct.getPromotions(), map));
        List<T> addOns = oppMooOrderNonDinePlanProduct.getAddOns();
        if (!CollectionUtils.isNullOrEmpty(addOns)) {
            for (T t : addOns) {
                promotions.addOrderProductModifier(mapOppMooOrderNonDinePlanProductModifierToOpp(t, zIsComboMeal, isRequiredModifier(zIsComboMeal, t), map));
            }
        }
        promotions.setTotalOriginalPrice(oppMooOrderNonDinePlanProduct.getTotalProductAmountInCents()).setTotalPriceAfterDiscount(oppMooOrderNonDinePlanProduct.getTotalProductAmountAfterDiscountsInCents());
        return promotions.build();
    }

    private static String mapOrderStatusText(String str, OppMooOrder oppMooOrder) {
        OppMooOrder.SubmissionResult submissionResult = oppMooOrder.getSubmissionResult();
        return VnOrderMapper.replaceTokens(str, VnOrderMapper.createTokenMap(submissionResult != null ? submissionResult.getOrderNumber() : ""));
    }

    private static OppOrder.SubmissionResult mapSubmissionResult(OppMooOrder.SubmissionResult submissionResult) {
        if (submissionResult == null) {
            return null;
        }
        return new OppOrder.SubmissionResult(submissionResult.isSuccess(), submissionResult.getOrderNumber(), submissionResult.getConfirmationNumber());
    }

    private static List<TotalWithPayments> mapTotalWithPayments(List<OppMooTotalWithPayments> list) {
        ArrayList arrayList = new ArrayList();
        if (!d.a(list)) {
            for (OppMooTotalWithPayments oppMooTotalWithPayments : list) {
                List<PaymentCard> paymentCardDetails = oppMooTotalWithPayments.getPaymentCardDetails();
                if (!d.a(paymentCardDetails)) {
                    for (PaymentCard paymentCard : paymentCardDetails) {
                        arrayList.add(new TotalWithPayments(oppMooTotalWithPayments.getPaymentType(), oppMooTotalWithPayments.getTaxAmountInCents(), paymentCard.getAmountInCents(), paymentCard));
                    }
                }
            }
        }
        return arrayList;
    }

    static OppOrder.Builder setOrderTotal(OppMooOrder oppMooOrder, OppOrder.Builder builder) {
        int totalAmountInCents;
        int totalAmountInCents2;
        int taxAmountInCents = oppMooOrder.getTaxAmountInCents();
        List<OppMooTotalWithPayments> totalsWithPayments = oppMooOrder.getTotalsWithPayments();
        int i = 0;
        if (CollectionUtils.isNullOrEmpty(totalsWithPayments)) {
            totalAmountInCents = 0;
        } else {
            int i2 = 0;
            totalAmountInCents = 0;
            for (OppMooTotalWithPayments oppMooTotalWithPayments : totalsWithPayments) {
                String paymentType = oppMooTotalWithPayments.getPaymentType();
                paymentType.getClass();
                switch (paymentType) {
                    case "disney_dining_plan":
                        taxAmountInCents -= oppMooTotalWithPayments.getTaxAmountInCents();
                        continue;
                        break;
                    case "disney_gift_card":
                    case "disney_rewards_card":
                        totalAmountInCents2 = oppMooTotalWithPayments.getTotalAmountInCents();
                        break;
                    case "disney_app":
                        totalAmountInCents += oppMooTotalWithPayments.getTotalAmountInCents();
                        totalAmountInCents2 = oppMooTotalWithPayments.getTotalAmountInCents();
                        break;
                    default:
                        continue;
                        break;
                }
                i2 += totalAmountInCents2;
            }
            i = i2;
        }
        return builder.setTotalPrice(i).setTaxAmount(taxAmountInCents).setTotalChargedToCreditCard(totalAmountInCents);
    }
}
