package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.opp.dine.data.services.order.VnConstants;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderEntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderLineItemPromotion;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderPromotion;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductCategoryInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderBaseProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderDinePlanItem;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderDinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderDinePlanProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderEntitlement;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderEntitlementCost;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderNonDinePlanProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderNonDinePlanProductModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderProductCategoryInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderUserAttributes;
import com.disney.wdpro.opp.dine.data.services.order.model.VnSpecialEventHour;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanFoodCategory;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupGeolocation;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupType;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderSpecialEventHour;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.data.services.util.MapperUtils;
import com.google.common.base.k;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.x0;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.Promotion;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.data.cart.PaymentTypeTotal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x4.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public class VnOrderMapper {
    private static final String ALCOHOL_KEY = "alcohol";
    private static final String AMOUNT_IN_CENTS = "amount_in_cents";
    private static final String APPLE_PAY = "APPLE_PAY";
    private static final String CARD_BRAND_NAME = "card_brand_name";
    private static final String CARD_TYPE = "card_type";
    private static final String EXPIRATION_DATE = "expiration_date";
    private static final String LAST_FOUR = "last_four";
    private static final String ORDER_KEY = "order";
    private static final Comparator ORDER_PRODUCT_COMPARATOR = new Comparator<OrderProduct>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.VnOrderMapper.1
        @Override // java.util.Comparator
        public int compare(OrderProduct orderProduct, OrderProduct orderProduct2) {
            return orderProduct.getItemTrackerId() - orderProduct2.getItemTrackerId();
        }
    };
    private static final String TOKEN = "token";
    private static final String TRANSACTION_TYPE = "transaction_type";
    static final int UNKNOWN_ITEM_TRACKER_ID = -1;
    private static final String WALLET_SOURCE = "wallet_source";

    private static class VnProductInfo {
        private final String name;
        private final int price;

        VnProductInfo(String str, int i) {
            this.name = str;
            this.price = i;
        }
    }

    private static OppOrder.Builder addPromotionsToBuilder(OppOrder.Builder builder, Promotion.List list) {
        return builder.setPromotions(e0.p(list).y(new k<Promotion, OppOrderPromotion>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.VnOrderMapper.3
            public OppOrderPromotion apply(Promotion promotion) {
                return new OppOrderPromotion.Builder().setId(promotion.getUuid()).setShortDescription(promotion.getDescription()).setDescription(promotion.getLongDescription()).setDisclaimer(promotion.getDisclaimer()).setDiscountAmountInCents(promotion.getDiscountAmountInCents()).setName(promotion.getDisplayName()).setPromoCode(promotion.getPromoCode()).build();
            }
        }).t());
    }

    private static Map<String, Order.Item> buildVnOrderItemInfoMap(Order.Item item, Map<String, Order.Item> map) {
        map.put(item.getExternalRefId(), item);
        return map;
    }

    private static Map<String, VnProductInfo> buildVnOrderProductInfoMap(Order.Item item, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2) {
        map.put(item.getMenuItemUuid(), new VnProductInfo(item.getName(), item.getPriceInCents()));
        String externalRefId = item.getExternalRefId();
        ArrayList modifiers = item.getModifiers();
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            Iterator it = ((Order.ModifierItem.List) modifiers.get(0)).iterator();
            while (it.hasNext()) {
                buildVnOrderProductModifierInfoMap(externalRefId, item.isComboMeal(), (Order.ModifierItem) it.next(), map, map2);
            }
        }
        return map;
    }

    private static void buildVnOrderProductModifierInfoMap(String str, boolean z, Order.ModifierItem modifierItem, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2) {
        OrderProductCategoryInfo orderProductCategoryInfo;
        String menuItemUuid = modifierItem.getMenuItemUuid();
        map.put(menuItemUuid, new VnProductInfo(modifierItem.getName(), modifierItem.getPriceInCents()));
        String combinedId = getCombinedId(str, menuItemUuid);
        String categoryUuid = modifierItem.getCategoryUuid();
        if (y.b(categoryUuid)) {
            orderProductCategoryInfo = null;
        } else {
            orderProductCategoryInfo = new OrderProductCategoryInfo(categoryUuid, modifierItem.getCategoryName());
            if (z) {
                combinedId = getCombinedId(combinedId, categoryUuid);
            }
        }
        Promotion.List promotions = modifierItem.getPromotions();
        if (orderProductCategoryInfo != null || !CollectionUtils.isNullOrEmpty((Collection<?>) promotions)) {
            map2.put(combinedId, new e<>(promotions, orderProductCategoryInfo));
        }
        ArrayList subModifiers = modifierItem.getSubModifiers();
        if (CollectionUtils.isNullOrEmpty(subModifiers)) {
            return;
        }
        Order.ModifierItem.List list = (Order.ModifierItem.List) subModifiers.get(0);
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            buildVnOrderProductModifierInfoMap(combinedId, false, (Order.ModifierItem) it.next(), map, map2);
        }
    }

    static Map<String, String> createTokenMap(String str) {
        HashMap mapT = q1.t();
        mapT.put("order", str);
        return mapT;
    }

    private static String getCombinedId(String str, String str2) {
        return str + str2;
    }

    public static int getOrderState(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 4;
            if (i != 8) {
                if (i == 12) {
                    return 6;
                }
                if (i == 4) {
                    return 2;
                }
                if (i == 5) {
                    return 3;
                }
                switch (i) {
                    case 14:
                    case 15:
                        break;
                    case 16:
                        return 11;
                    case 17:
                        return 7;
                    case 18:
                        return 8;
                    case 19:
                        return 9;
                    case 20:
                        return 10;
                    default:
                        return -1;
                }
            }
        }
        return i2;
    }

    private static String getUserAttribute(Order order, String str, String str2) {
        if (order != null && order.getUserAttributes() != null) {
            try {
                return order.getUserAttributes().getString(str);
            } catch (JSONException unused) {
            }
        }
        return str2;
    }

    private static VnOrderUserAttributes getUserAttributes(Order order, Gson gson) {
        if (order == null || order.getUserAttributes() == null) {
            return new VnOrderUserAttributes();
        }
        JSONObject userAttributes = order.getUserAttributes();
        String string = userAttributes == null ? userAttributes.toString() : JSONObjectInstrumentation.toString(userAttributes);
        VnOrderUserAttributes vnOrderUserAttributes = (VnOrderUserAttributes) (gson == null ? gson.fromJson(string, VnOrderUserAttributes.class) : GsonInstrumentation.fromJson(gson, string, VnOrderUserAttributes.class));
        return vnOrderUserAttributes == null ? new VnOrderUserAttributes() : vnOrderUserAttributes;
    }

    private static Order.ModifierItem.List getVnModifierList(Order.Item item) {
        ArrayList modifiers = item.getModifiers();
        if (CollectionUtils.isNullOrEmpty(modifiers)) {
            return null;
        }
        return (Order.ModifierItem.List) modifiers.get(0);
    }

    public static String getVnOrderUserId(Order order) {
        return getUserAttribute(order, VnConstants.PO_PARAM_KEY_DISNEY_SWID, "");
    }

    protected static boolean isAlcoholicItem(Map<String, Object> map) {
        if (CollectionUtils.isNullOrEmpty(map) || !map.containsKey(ALCOHOL_KEY)) {
            return false;
        }
        Object obj = map.get(ALCOHOL_KEY);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    private static boolean isComboMeal(Order.Item item) {
        if (item != null) {
            return item.isComboMeal();
        }
        return false;
    }

    private static boolean isKeyPresentInVnItemAndPromotionInfoMap(int i, Map<String, Order.Item> map) {
        return map.containsKey(String.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    private static boolean isModifierExistInVnOrder(Order.ModifierItem.List list, VnOrderBaseProduct vnOrderBaseProduct, List<? extends VnOrderBaseProduct> list2) {
        Order.ModifierItem modifierItem;
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list)) {
            return false;
        }
        String menuItemUuid = vnOrderBaseProduct.getMenuItemUuid();
        if (y.b(menuItemUuid)) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Order.ModifierItem modifierItem2 = (Order.ModifierItem) it.next();
            if (menuItemUuid.equals(modifierItem2.getMenuItemUuid())) {
                ArrayList subModifiers = modifierItem2.getSubModifiers();
                if (CollectionUtils.isNullOrEmpty(subModifiers)) {
                    modifierItem = null;
                } else {
                    Order.ModifierItem.List list3 = (Order.ModifierItem.List) subModifiers.get(0);
                    if (CollectionUtils.isNullOrEmpty((Collection<?>) list3)) {
                        modifierItem = null;
                    } else {
                        modifierItem = (Order.ModifierItem) list3.get(0);
                    }
                }
                if (CollectionUtils.isNullOrEmpty(list2) && modifierItem == null) {
                    return true;
                }
                if (!CollectionUtils.isNullOrEmpty(list2) && modifierItem != null) {
                    String menuItemUuid2 = list2.get(0).getMenuItemUuid();
                    if (!y.b(menuItemUuid2) && menuItemUuid2.equals(modifierItem.getMenuItemUuid())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isRequiredModifier(Order.ModifierItem modifierItem) {
        return CollectionUtils.isNullOrEmpty(modifierItem.getSubModifiers()) || CollectionUtils.isNullOrEmpty((Collection<?>) modifierItem.getSubModifiers().get(0)) || ((Order.ModifierItem.List) modifierItem.getSubModifiers().get(0)).get(0) == null;
    }

    public static List<OppOrder> mapOrderListToOppOrderList(String str, Order.List list, Gson gson) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Order order = (Order) it.next();
            if (str == null || str.equals(getVnOrderUserId(order))) {
                arrayList.add(mapVnOrderToOppOrder(order, gson));
            }
        }
        return arrayList;
    }

    private static String mapOrderStatusText(String str, Order order) {
        Order.SubmissionResult submissionResult = order.getSubmissionResult();
        return replaceTokens(str, createTokenMap(submissionResult != null ? submissionResult.getOrderNumber() : ""));
    }

    private static OrderProductModifier mapVnOrderDinePlanProductModifierToOpp(String str, VnOrderDinePlanProductModifier vnOrderDinePlanProductModifier, boolean z, boolean z2, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2, Promotion.List list) {
        int priceInCents;
        String menuItemUuid = vnOrderDinePlanProductModifier.getMenuItemUuid();
        VnProductInfo vnProductInfo = map.get(menuItemUuid);
        OrderProductModifier.Builder required = new OrderProductModifier.Builder().setId(menuItemUuid).setMenuItemId(menuItemUuid).setRequired(z2);
        if (vnProductInfo != null) {
            required.setName(vnProductInfo.name);
            priceInCents = vnProductInfo.price;
        } else {
            required.setName(vnOrderDinePlanProductModifier.getName());
            priceInCents = vnOrderDinePlanProductModifier.getPriceInCents();
        }
        if (!vnOrderDinePlanProductModifier.isDinePlanEligible() && vnOrderDinePlanProductModifier.getPriceInCents() > 0) {
            required.setPrice(priceInCents);
        }
        String combinedId = getCombinedId(str, menuItemUuid);
        VnOrderProductCategoryInfo categoryInfo = vnOrderDinePlanProductModifier.getCategoryInfo();
        if (z && categoryInfo != null) {
            combinedId = getCombinedId(combinedId, categoryInfo.getCategoryId());
        }
        String str2 = combinedId;
        e<Promotion.List, OrderProductCategoryInfo> eVar = map2.get(str2);
        if (eVar != null) {
            required.setPromotions(transformToOppPromoLineItem((Promotion.List) eVar.a, list)).setOrderProductCategoryInfo((OrderProductCategoryInfo) eVar.b);
        }
        List<VnOrderDinePlanProductModifier> modifiers = vnOrderDinePlanProductModifier.getModifiers();
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            for (VnOrderDinePlanProductModifier vnOrderDinePlanProductModifier2 : modifiers) {
                required.addSubOrderProductModifier(mapVnOrderDinePlanProductModifierToOpp(str2, vnOrderDinePlanProductModifier2, false, CollectionUtils.isNullOrEmpty(vnOrderDinePlanProductModifier2.getModifiers()), map, map2, list));
            }
        }
        return required.build();
    }

    private static OrderProduct mapVnOrderDinePlanProductToOpp(VnOrderDinePlanProduct vnOrderDinePlanProduct, String str, int i, boolean z, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2, Map<String, Order.Item> map3, Promotion.List list) {
        String menuItemUuid = vnOrderDinePlanProduct.getMenuItemUuid();
        int itemTrackerId = vnOrderDinePlanProduct.getItemTrackerId();
        Map<String, VnProductInfo> map4 = map;
        VnProductInfo vnProductInfo = map4.get(menuItemUuid);
        OrderProduct.Builder quantity = new OrderProduct.Builder().setId(menuItemUuid).setMenuProductId(menuItemUuid).setCouponCode(str).setItemTrackerId(itemTrackerId).setIncluded(z).setEntitlementCost(i).setQuantity(1);
        if (vnProductInfo != null) {
            quantity.setName(vnProductInfo.name).setProductBasePrice(vnProductInfo.price);
        } else {
            quantity.setName(vnOrderDinePlanProduct.getName()).setProductBasePrice(vnOrderDinePlanProduct.getPriceInCents());
        }
        String strValueOf = String.valueOf(itemTrackerId);
        Order.Item item = map3.get(strValueOf);
        boolean zIsComboMeal = isComboMeal(item);
        quantity.setComboMeal(zIsComboMeal);
        if (item != null && item.getMapData() != null) {
            quantity.setAlcohol(isAlcoholicItem(item.getMapData()));
        }
        List<VnOrderDinePlanProductModifier> modifiers = vnOrderDinePlanProduct.getModifiers();
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            Order.ModifierItem.List vnModifierList = getVnModifierList(item);
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) vnModifierList)) {
                boolean z2 = modifiers.size() == vnModifierList.size();
                for (VnOrderDinePlanProductModifier vnOrderDinePlanProductModifier : modifiers) {
                    if (z2 || isModifierExistInVnOrder(vnModifierList, vnOrderDinePlanProductModifier, vnOrderDinePlanProductModifier.getModifiers())) {
                        quantity.addOrderProductModifier(mapVnOrderDinePlanProductModifierToOpp(strValueOf, vnOrderDinePlanProductModifier, zIsComboMeal, zIsComboMeal || CollectionUtils.isNullOrEmpty(vnOrderDinePlanProductModifier.getModifiers()), map4, map2, list));
                    }
                    map4 = map;
                }
            }
        }
        if (item != null) {
            quantity.setTotalPriceAfterDiscount(item.getTotalPriceInCents()).setTotalOriginalPrice(item.getTotalPriceWithoutDiscountInCents());
            Promotion.List promotions = item.getPromotions();
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) promotions)) {
                quantity.setPromotions(transformToOppPromoLineItem(promotions, list));
            }
        }
        return quantity.build();
    }

    private static OrderProductModifier mapVnOrderNonDinePlanProductModifierToOpp(String str, VnOrderNonDinePlanProductModifier vnOrderNonDinePlanProductModifier, boolean z, boolean z2, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2, Promotion.List list) {
        String menuItemUuid = vnOrderNonDinePlanProductModifier.getMenuItemUuid();
        VnProductInfo vnProductInfo = map.get(menuItemUuid);
        OrderProductModifier.Builder required = new OrderProductModifier.Builder().setId(menuItemUuid).setMenuItemId(menuItemUuid).setRequired(z2);
        if (vnProductInfo != null) {
            required.setName(vnProductInfo.name).setPrice(vnProductInfo.price);
        } else {
            required.setName(vnOrderNonDinePlanProductModifier.getName()).setPrice(vnOrderNonDinePlanProductModifier.getPriceInCents());
        }
        String combinedId = getCombinedId(str, menuItemUuid);
        VnOrderProductCategoryInfo categoryInfo = vnOrderNonDinePlanProductModifier.getCategoryInfo();
        if (z && categoryInfo != null) {
            combinedId = getCombinedId(combinedId, categoryInfo.getCategoryId());
        }
        String str2 = combinedId;
        e<Promotion.List, OrderProductCategoryInfo> eVar = map2.get(str2);
        if (eVar != null) {
            required.setPromotions(transformToOppPromoLineItem((Promotion.List) eVar.a, list)).setOrderProductCategoryInfo((OrderProductCategoryInfo) eVar.b);
        }
        List<VnOrderNonDinePlanProductModifier> modifiers = vnOrderNonDinePlanProductModifier.getModifiers();
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            for (VnOrderNonDinePlanProductModifier vnOrderNonDinePlanProductModifier2 : modifiers) {
                required.addSubOrderProductModifier(mapVnOrderNonDinePlanProductModifierToOpp(str2, vnOrderNonDinePlanProductModifier2, false, CollectionUtils.isNullOrEmpty(vnOrderNonDinePlanProductModifier2.getModifiers()), map, map2, list));
            }
        }
        return required.build();
    }

    private static OrderProduct mapVnOrderNonDinePlanProductToOpp(VnOrderNonDinePlanProduct vnOrderNonDinePlanProduct, Map<String, VnProductInfo> map, Map<String, e<Promotion.List, OrderProductCategoryInfo>> map2, Map<String, Order.Item> map3, Promotion.List list) {
        String menuItemUuid = vnOrderNonDinePlanProduct.getMenuItemUuid();
        VnProductInfo vnProductInfo = map.get(menuItemUuid);
        int itemTrackerId = vnOrderNonDinePlanProduct.getItemTrackerId();
        OrderProduct.Builder quantity = new OrderProduct.Builder().setId(menuItemUuid).setMenuProductId(menuItemUuid).setItemTrackerId(itemTrackerId).setQuantity(1);
        if (vnProductInfo != null) {
            quantity.setName(vnProductInfo.name).setProductBasePrice(vnProductInfo.price);
        } else {
            quantity.setName(vnOrderNonDinePlanProduct.getName()).setProductBasePrice(vnOrderNonDinePlanProduct.getPriceInCents());
        }
        String strValueOf = String.valueOf(itemTrackerId);
        Order.Item item = map3.get(strValueOf);
        List<VnOrderNonDinePlanProductModifier> modifiers = vnOrderNonDinePlanProduct.getModifiers();
        if (item != null && item.getMapData() != null) {
            quantity.setAlcohol(isAlcoholicItem(item.getMapData()));
        }
        boolean zIsComboMeal = isComboMeal(item);
        quantity.setComboMeal(zIsComboMeal);
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            Order.ModifierItem.List vnModifierList = getVnModifierList(item);
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) vnModifierList)) {
                boolean z = modifiers.size() == vnModifierList.size();
                for (VnOrderNonDinePlanProductModifier vnOrderNonDinePlanProductModifier : modifiers) {
                    if (z || isModifierExistInVnOrder(vnModifierList, vnOrderNonDinePlanProductModifier, vnOrderNonDinePlanProductModifier.getModifiers())) {
                        quantity.addOrderProductModifier(mapVnOrderNonDinePlanProductModifierToOpp(strValueOf, vnOrderNonDinePlanProductModifier, zIsComboMeal, zIsComboMeal || CollectionUtils.isNullOrEmpty(vnOrderNonDinePlanProductModifier.getModifiers()), map, map2, list));
                    }
                }
            }
        }
        if (item != null) {
            quantity.setTotalPriceAfterDiscount(item.getTotalPriceInCents()).setTotalOriginalPrice(item.getTotalPriceWithoutDiscountInCents());
            Promotion.List promotions = item.getPromotions();
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) promotions)) {
                quantity.setPromotions(transformToOppPromoLineItem(promotions, list));
            }
        }
        return quantity.build();
    }

    private static OrderProductModifier mapVnOrderProductModifierToOpp(Order.ModifierItem modifierItem, boolean z, Promotion.List list) {
        OrderProductModifier.Builder builder = new OrderProductModifier.Builder();
        builder.setId(modifierItem.getItemUUid());
        builder.setMenuItemId(modifierItem.getMenuItemUuid());
        builder.setName(modifierItem.getName());
        builder.setQuantity(modifierItem.getQuantity());
        builder.setPrice(modifierItem.getPriceInCents());
        builder.setRequired(z);
        builder.setPromotions(transformToOppPromoLineItem(modifierItem.getPromotions(), list));
        ArrayList subModifiers = modifierItem.getSubModifiers();
        if (!CollectionUtils.isNullOrEmpty(subModifiers)) {
            Order.ModifierItem.List list2 = (Order.ModifierItem.List) subModifiers.get(0);
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) list2)) {
                builder.addSubOrderProductModifier(mapVnOrderProductModifierToOpp((Order.ModifierItem) list2.get(0), false, list));
            }
        }
        return builder.build();
    }

    private static OrderProduct mapVnOrderProductToOpp(Order.Item item, Promotion.List list) {
        OrderProduct.Builder builder = new OrderProduct.Builder();
        builder.setId(item.getItemUuid());
        builder.setMenuProductId(item.getMenuItemUuid());
        builder.setName(item.getName());
        builder.setProductBasePrice(item.getPriceInCents());
        builder.setQuantity(item.getQuantity());
        builder.setTotalPriceAfterDiscount(item.getTotalPriceInCents());
        builder.setTotalOriginalPrice(item.getTotalPriceWithoutDiscountInCents());
        builder.setComboMeal(item.isComboMeal());
        ArrayList modifiers = item.getModifiers();
        if (!CollectionUtils.isNullOrEmpty(modifiers)) {
            for (Order.ModifierItem modifierItem : (Order.ModifierItem.List) modifiers.get(0)) {
                builder.addOrderProductModifier(mapVnOrderProductModifierToOpp(modifierItem, isRequiredModifier(modifierItem), list));
            }
        }
        Promotion.List promotions = item.getPromotions();
        if (!CollectionUtils.isNullOrEmpty((Collection<?>) promotions)) {
            builder.setPromotions(transformToOppPromoLineItem(promotions, list));
        }
        return builder.build();
    }

    public static OppOrder mapVnOrderToOppOrder(Order order, Gson gson) {
        Iterator it;
        Iterator<VnOrderDinePlanItem> it2;
        int itemTrackerId;
        ArrayList arrayList;
        int i;
        Order.SubmissionResult submissionResult = order.getSubmissionResult();
        OppOrder.SubmissionResult submissionResult2 = submissionResult != null ? new OppOrder.SubmissionResult(submissionResult.getSuccess(), submissionResult.getOrderNumber(), submissionResult.getConfirmNumber()) : null;
        VnOrderUserAttributes userAttributes = getUserAttributes(order, gson);
        OppOrder.Builder windowName = new OppOrder.Builder().setId(order.getOrderUuid()).setUserId(userAttributes.getDisneySwid() != null ? userAttributes.getDisneySwid() : "").setDateCreated(order.getDateCreated()).setDateUpdated(order.getDateUpdated()).setFacilityId(order.getStandUuid()).setStandName(order.getStandName()).setMenuStartTime(order.getMenuStartTime()).setMenuEndTime(order.getMenuEndTime()).setMenuStartTimeDateObj(order.getMenuStartDateTime()).setMenuEndTimeDateObj(order.getMenuEndDateTime()).setOrderState(getOrderState(order.getOrderState())).setSubmissionResult(submissionResult2).setOrderVisibleUntil(order.getOrderVisibleUntil()).setOrderCancellable(order.getIsOrderCancellable()).setOrderModifiable(order.isModifyable()).setSubmittable(order.isSubmittable()).setServiceTypeName(order.getServiceTypeName()).setServiceTypeDisplayName(order.getServiceTypeDisplayName()).setPrimaryStatus(mapOrderStatusText(order.getStateDescription(), order)).setSecondaryStatus(mapOrderStatusText(order.getStateInstructions(), order)).setCallToActionText(order.getCallToAction()).setPackagingOption(userAttributes.getPackagingOption()).setMealPeriodType(userAttributes.getMealPeriod()).setTaxInclusive(userAttributes.isTaxInclusive()).setWindowName(order.getWindowName());
        String strNormalize = OrderPickupType.normalize(userAttributes.getPickupType());
        if (strNormalize != null) {
            windowName.setPickupType(strNormalize);
        }
        OrderPickupGeolocation orderPickupGeolocationFromVnUserAttributes = OrderPickupGeolocation.fromVnUserAttributes(userAttributes);
        if (orderPickupGeolocationFromVnUserAttributes != null) {
            windowName.setPickupCoordinates(orderPickupGeolocationFromVnUserAttributes.getCoordinates());
            windowName.setPickupDistance(orderPickupGeolocationFromVnUserAttributes.getDistanceMeters());
        }
        Promotion.List promotions = order.getPromotions();
        OppOrder.Builder orderTotal = setOrderTotal(order, windowName);
        VnOrderEntitlement entitlements = userAttributes.getEntitlements();
        List<VnOrderNonDinePlanProduct> nonDiningPlanItems = userAttributes.getNonDiningPlanItems();
        boolean z = (entitlements == null && nonDiningPlanItems == null) ? false : true;
        Order.Item.List<Order.Item> items = order.getItems();
        HashMap mapT = q1.t();
        HashMap mapT2 = q1.t();
        HashMap mapT3 = q1.t();
        if (!CollectionUtils.isNullOrEmpty((Collection<?>) items)) {
            for (Order.Item item : items) {
                if (!item.isSpecialType() && !item.isDiscount() && !item.isServiceFee() && !item.isTax()) {
                    if (z) {
                        buildVnOrderProductInfoMap(item, mapT, mapT3);
                        buildVnOrderItemInfoMap(item, mapT2);
                    } else {
                        orderTotal.addProduct(mapVnOrderProductToOpp(item, promotions));
                    }
                }
            }
        }
        ArrayList arrayListI = n1.i();
        if (entitlements != null) {
            List<VnOrderEntitlementCost> entitlementCost = entitlements.getEntitlementCost();
            if (!CollectionUtils.isNullOrEmpty(entitlementCost)) {
                for (VnOrderEntitlementCost vnOrderEntitlementCost : entitlementCost) {
                    orderTotal.addEntitlementCost(new OppOrderEntitlementCost(vnOrderEntitlementCost.getCouponCode(), vnOrderEntitlementCost.getYear(), vnOrderEntitlementCost.getEntitlementCost()));
                }
            }
            List<VnOrderDinePlanItem> diningPlanItems = entitlements.getDiningPlanItems();
            if (!CollectionUtils.isNullOrEmpty(diningPlanItems)) {
                Iterator<VnOrderDinePlanItem> it3 = diningPlanItems.iterator();
                while (it3.hasNext()) {
                    VnOrderDinePlanItem next = it3.next();
                    List<VnOrderDinePlanProduct> items2 = next.getItems();
                    if (!CollectionUtils.isNullOrEmpty(items2)) {
                        ArrayList arrayList2 = arrayListI;
                        String couponCode = next.getCouponCode();
                        int entitlementCost2 = next.getEntitlementCost();
                        if (items2.size() <= 1) {
                            it2 = it3;
                            itemTrackerId = -1;
                            break;
                        }
                        Iterator<VnOrderDinePlanProduct> it4 = items2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                it2 = it3;
                                itemTrackerId = -1;
                                break;
                            }
                            VnOrderDinePlanProduct next2 = it4.next();
                            it2 = it3;
                            if (next2.getFoodCategory().contains(DinePlanFoodCategory.ENTREE)) {
                                itemTrackerId = next2.getItemTrackerId();
                                break;
                            }
                            it3 = it2;
                        }
                        for (VnOrderDinePlanProduct vnOrderDinePlanProduct : items2) {
                            boolean z2 = (itemTrackerId == -1 || itemTrackerId == vnOrderDinePlanProduct.getItemTrackerId()) ? false : true;
                            int i2 = itemTrackerId;
                            if (isKeyPresentInVnItemAndPromotionInfoMap(vnOrderDinePlanProduct.getItemTrackerId(), mapT2)) {
                                arrayList = arrayList2;
                                i = entitlementCost2;
                                arrayList.add(mapVnOrderDinePlanProductToOpp(vnOrderDinePlanProduct, couponCode, i, z2, mapT, mapT3, mapT2, promotions));
                            } else {
                                arrayList = arrayList2;
                                i = entitlementCost2;
                            }
                            entitlementCost2 = i;
                            arrayList2 = arrayList;
                            itemTrackerId = i2;
                        }
                        arrayListI = arrayList2;
                        it3 = it2;
                    }
                }
            }
        }
        ArrayList arrayList3 = arrayListI;
        if (!CollectionUtils.isNullOrEmpty(nonDiningPlanItems)) {
            for (VnOrderNonDinePlanProduct vnOrderNonDinePlanProduct : nonDiningPlanItems) {
                if (isKeyPresentInVnItemAndPromotionInfoMap(vnOrderNonDinePlanProduct.getItemTrackerId(), mapT2)) {
                    arrayList3.add(mapVnOrderNonDinePlanProductToOpp(vnOrderNonDinePlanProduct, mapT, mapT3, mapT2, promotions));
                }
            }
        }
        orderTotal.setProductList(sortOrderProductList(arrayList3));
        Stand stand = order.getStand();
        if (stand != null) {
            orderTotal.setStandAncestorLocationParkResort(VnMenuMapper.removeWaterOrThemeParkFromParkName(stand.getAncestorLocationParkResort())).setStandAncestorLocationLandArea(stand.getAncestorLocationLandArea());
        }
        VnOrderArrivalWindow arrivalWindow = userAttributes.getArrivalWindow();
        if (arrivalWindow != null) {
            orderTotal = MapperUtils.addArrivalWindowToBuilder(orderTotal, arrivalWindow);
        }
        if (!CollectionUtils.isNullOrEmpty((Collection<?>) promotions)) {
            orderTotal = addPromotionsToBuilder(orderTotal, promotions);
        }
        orderTotal.setDiscountAmountIntCents(order.getDiscountAmountInCents());
        orderTotal.setSpecialEventHourList(mapVnSpecialEventHourToOpp(userAttributes.getSpecialEventHourList()));
        PaymentTypeTotal.List paymentTypesTotals = order.getPaymentTypesTotals();
        if (paymentTypesTotals != null) {
            String str = "orderUuid=" + order.getOrderUuid() + ", facilityId=" + order.getStandUuid() + ", facilityName=" + order.getStandName();
            Iterator it5 = paymentTypesTotals.iterator();
            while (it5.hasNext()) {
                PaymentTypeTotal paymentTypeTotal = (PaymentTypeTotal) it5.next();
                JSONArray userAttributes2 = paymentTypeTotal.getUserAttributes();
                if (userAttributes2 != null && userAttributes2.length() > 0) {
                    int i3 = 0;
                    while (i3 < userAttributes2.length()) {
                        try {
                            JSONObject jSONObject = userAttributes2.getJSONObject(i3);
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString("last_four", "");
                                String strOptString2 = jSONObject.optString("expiration_date", "");
                                String string = jSONObject.getString("card_brand_name");
                                String string2 = jSONObject.getString("card_type");
                                String string3 = jSONObject.getString(WALLET_SOURCE);
                                int i4 = jSONObject.getInt(AMOUNT_IN_CENTS);
                                String string4 = jSONObject.getString(TOKEN);
                                String string5 = jSONObject.getString(TRANSACTION_TYPE);
                                if (strOptString.isEmpty()) {
                                    orderTotal.addMappingWarning("Missing last_four for paymentType=" + paymentTypeTotal.getPaymentType() + " [" + str + "]");
                                }
                                if (strOptString2.isEmpty()) {
                                    orderTotal.addMappingWarning("Missing expiration_date for paymentType=" + paymentTypeTotal.getPaymentType() + " [" + str + "]");
                                }
                                it = it5;
                                try {
                                    orderTotal.addPayment(new TotalWithPayments(paymentTypeTotal.getPaymentType(), paymentTypeTotal.getTaxAmountInCents(), i4, new PaymentCard(string2, strOptString, string, strOptString2, APPLE_PAY.equals(string3), i4, string4, string5)));
                                } catch (JSONException e) {
                                    e = e;
                                    orderTotal.addMappingWarning("Issue mapping payment card for paymentType=" + paymentTypeTotal.getPaymentType() + " [" + str + "]: " + e.getMessage());
                                }
                            } else {
                                it = it5;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            it = it5;
                        }
                        i3++;
                        it5 = it;
                    }
                }
                it5 = it5;
            }
        }
        return orderTotal.build();
    }

    private static List<OrderSpecialEventHour> mapVnSpecialEventHourToOpp(List<VnSpecialEventHour> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (VnSpecialEventHour vnSpecialEventHour : list) {
            arrayList.add(new OrderSpecialEventHour.Builder().startTime(vnSpecialEventHour.getStartTime()).endTime(vnSpecialEventHour.getEndTime()).eventName(vnSpecialEventHour.getEventName()).eventUrl(vnSpecialEventHour.getEventUrl()).eventHeader(vnSpecialEventHour.getCopyHeader()).eventSummary(vnSpecialEventHour.getCopySummary()).cta(vnSpecialEventHour.getCta()).ctaUrl(vnSpecialEventHour.getCtaUrl()).eventType(vnSpecialEventHour.getExternalEventType()).build());
        }
        return arrayList;
    }

    static String replaceTokens(String str, Map<String, String> map) {
        if (str == null) {
            return "";
        }
        Matcher matcher = Pattern.compile("\\$\\{(\\w+)\\}").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String str2 = map.get(matcher.group(1));
            if (str2 != null) {
                matcher.appendReplacement(stringBuffer, str2);
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    static OppOrder.Builder setOrderTotal(Order order, OppOrder.Builder builder) {
        int totalAmountInCents;
        int totalAmountInCents2;
        int taxInCents = order.getTaxInCents();
        PaymentTypeTotal.List<PaymentTypeTotal> paymentTypesTotals = order.getPaymentTypesTotals();
        int i = 0;
        if (CollectionUtils.isNullOrEmpty((Collection<?>) paymentTypesTotals)) {
            totalAmountInCents = 0;
        } else {
            int i2 = 0;
            totalAmountInCents = 0;
            for (PaymentTypeTotal paymentTypeTotal : paymentTypesTotals) {
                String paymentType = paymentTypeTotal.getPaymentType();
                paymentType.getClass();
                switch (paymentType) {
                    case "disney_dining_plan":
                        taxInCents -= paymentTypeTotal.getTaxAmountInCents();
                        continue;
                        break;
                    case "disney_gift_card":
                    case "disney_rewards_card":
                        totalAmountInCents2 = paymentTypeTotal.getTotalAmountInCents();
                        break;
                    case "disney_app":
                        totalAmountInCents += paymentTypeTotal.getTotalAmountInCents();
                        totalAmountInCents2 = paymentTypeTotal.getTotalAmountInCents();
                        break;
                    default:
                        continue;
                        break;
                }
                i2 += totalAmountInCents2;
            }
            i = i2;
        }
        return builder.setTotalPrice(i).setTaxAmount(taxInCents).setTotalChargedToCreditCard(totalAmountInCents);
    }

    static ArrayList<OrderProduct> sortOrderProductList(ArrayList<OrderProduct> arrayList) {
        if (!CollectionUtils.isNullOrEmpty(arrayList)) {
            Collections.sort(arrayList, ORDER_PRODUCT_COMPARATOR);
        }
        return arrayList;
    }

    private static List<OppOrderLineItemPromotion> transformToOppPromoLineItem(Promotion.List list, Promotion.List list2) {
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list)) {
            return null;
        }
        final x0 x0VarJ = q1.J(list2, MapperUtils.PROMOTIONS_MAPPER_FUNCTION);
        return e0.p(list).y(new k<Promotion, OppOrderLineItemPromotion>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.VnOrderMapper.2
            public OppOrderLineItemPromotion apply(Promotion promotion) {
                Promotion promotion2 = (Promotion) x0VarJ.get(promotion.getUuid());
                OppOrderLineItemPromotion.Builder discountAmountInCents = new OppOrderLineItemPromotion.Builder().setId(promotion.getUuid()).setDiscountAmountInCents(promotion.getDiscountAmountInCents());
                if (promotion2 != null) {
                    discountAmountInCents.setName(promotion2.getName()).setDescription(promotion2.getDescription()).setPromoCode(promotion2.getPromoCode()).setDisplayName(promotion2.getDisplayName());
                }
                return discountAmountInCents.build();
            }
        }).t();
    }
}
