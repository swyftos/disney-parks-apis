package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifierDinePlanInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestInfo;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.model.ProfileAddress;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MooPaymentType;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalRequestPromo;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x4.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001cJ\u001f\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J1\u0010/\u001a\u00020\u00132\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J1\u00104\u001a\u00020\b2\u0006\u00101\u001a\u00020*2\u0006\u00103\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\f2\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u00020*H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/util/OrderTotalApiRequestBodyBuilderImpl;", "Lcom/disney/wdpro/opp/dine/data/services/util/OrderTotalApiRequestBodyBuilder;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;", OppServicesCrashHelper.OPP_SERVICES_ERROR_ENVIRONMENT, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;", ServicesConstants.GUEST_META_DATA, "Lcom/google/gson/JsonObject;", "guestInfoObject", "", "emailVerified", "", "dateLastModified", "buildGuestMetadataJsonObject", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;Lcom/google/gson/JsonObject;ZLjava/lang/String;)Lcom/google/gson/JsonObject;", "", "promoCodeList", "promoUuidList", "Lcom/google/gson/JsonArray;", "buildPromotionsJsonArray", "(Ljava/util/List;Ljava/util/List;)Lcom/google/gson/JsonArray;", "Lx4/e;", "newPromoInfo", "buildNewPromoJsonObject", "(Lx4/e;)Lcom/google/gson/JsonObject;", "promoUuid", "buildPromoUuidJsonObject", "(Ljava/lang/String;)Lcom/google/gson/JsonObject;", ServicesConstants.PROMOTION_TYPE_CODE, "buildPromoCodeJsonObject", "paymentEntry", "buildPaymentTypeJsonObject", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "cartEntry", "buildProductJsonObject", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)Lcom/google/gson/JsonObject;", "buildGuestInfoObject", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestMetadata;)Lcom/google/gson/JsonObject;", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "cartEntryModifierCollection", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryDinePlanInfo;", "cartEntryDinePlanInfo", ServicesConstants.PRODUCT_PAYMENT_TYPE, "getCartEntryModifiersForOrderTotal", "(Ljava/util/Collection;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryDinePlanInfo;Ljava/lang/String;)Lcom/google/gson/JsonArray;", "modifier", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "menuProduct", "buildJsonModifier", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryDinePlanInfo;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "getPaymentTypeForModifierProduct", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryDinePlanInfo;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", "requestWrapper", "buildOrderTotalBody", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;)Lcom/google/gson/JsonObject;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderTotalApiRequestBodyBuilderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderTotalApiRequestBodyBuilderImpl.kt\ncom/disney/wdpro/opp/dine/data/services/util/OrderTotalApiRequestBodyBuilderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,313:1\n1869#2,2:314\n*S KotlinDebug\n*F\n+ 1 OrderTotalApiRequestBodyBuilderImpl.kt\ncom/disney/wdpro/opp/dine/data/services/util/OrderTotalApiRequestBodyBuilderImpl\n*L\n51#1:314,2\n*E\n"})
public final class OrderTotalApiRequestBodyBuilderImpl implements OrderTotalApiRequestBodyBuilder {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderOrchestrationEnvironment environment;

    @Inject
    public OrderTotalApiRequestBodyBuilderImpl(@NotNull MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment) {
        Intrinsics.checkNotNullParameter(mobileOrderOrchestrationEnvironment, OppServicesCrashHelper.OPP_SERVICES_ERROR_ENVIRONMENT);
        this.environment = mobileOrderOrchestrationEnvironment;
    }

    private final JsonObject buildGuestInfoObject(GuestMetadata guestMetadata) {
        JsonObject jsonObject = new JsonObject();
        GuestInfo guestInfo = guestMetadata.getGuestInfo();
        jsonObject.addProperty(GuestMetadata.FIRST_NAME, guestInfo.getFirstName());
        if (guestInfo.getMiddleInitial() != null) {
            jsonObject.addProperty(GuestMetadata.MIDDLE_INITIAL, guestInfo.getMiddleInitial());
        } else {
            jsonObject.add(GuestMetadata.MIDDLE_INITIAL, JsonNull.INSTANCE);
        }
        jsonObject.addProperty(GuestMetadata.LAST_NAME, guestInfo.getLastName());
        jsonObject.addProperty(GuestMetadata.PHONE, guestInfo.getPhone());
        jsonObject.addProperty("email", guestInfo.getEmail());
        ProfileAddress address = guestInfo.getAddress();
        JsonObject jsonObject2 = new JsonObject();
        String line1 = address.getLine1();
        if (line1 == null || line1.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_ONE, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_ONE, address.getLine1());
        }
        String line2 = address.getLine2();
        if (line2 == null || line2.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_TWO, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_TWO, address.getLine2());
        }
        String line3 = address.getLine3();
        if (line3 == null || line3.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_THREE, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_THREE, address.getLine3());
        }
        jsonObject2.addProperty("city", address.getCity());
        jsonObject2.addProperty("state", address.getStateProvince());
        jsonObject2.addProperty(GuestMetadata.POSTAL_CODE, address.getPostalCode());
        jsonObject2.addProperty("country", address.getCountry());
        jsonObject.add(GuestMetadata.ADDRESS, jsonObject2);
        return jsonObject;
    }

    private final JsonObject buildGuestMetadataJsonObject(GuestMetadata guestMetadata, JsonObject guestInfoObject, boolean emailVerified, String dateLastModified) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(GuestMetadata.GUEST_INFO, guestInfoObject);
        jsonObject.add(ServicesConstants.FRAUD_DESCRIPTOR, guestMetadata.getFraudDescriptor().buildJson(this.environment, Boolean.valueOf(emailVerified), dateLastModified));
        return jsonObject;
    }

    private final JsonObject buildJsonModifier(CartEntryModifier modifier, MenuProduct menuProduct, CartEntryDinePlanInfo cartEntryDinePlanInfo, String paymentType) {
        String paymentTypeForModifierProduct;
        JsonObject jsonObject = new JsonObject();
        if (modifier.isRequired()) {
            jsonObject.addProperty(ServicesConstants.PRODUCT_ID, menuProduct.getId());
            if (cartEntryDinePlanInfo != null) {
                jsonObject.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, getPaymentTypeForModifierProduct(cartEntryDinePlanInfo, modifier));
            } else {
                jsonObject.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentType);
            }
            Collection<CartEntryModifier> modifiersCollection = modifier.getModifiersCollection();
            Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
            if (!modifiersCollection.isEmpty()) {
                jsonObject.add(ServicesConstants.PRODUCT_MODIFIERS, getCartEntryModifiersForOrderTotal(modifiersCollection, cartEntryDinePlanInfo, paymentType));
            }
            return jsonObject;
        }
        jsonObject.addProperty(ServicesConstants.PRODUCT_ID, modifier.getId());
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(ServicesConstants.PRODUCT_ID, menuProduct.getId());
        if (cartEntryDinePlanInfo != null) {
            paymentTypeForModifierProduct = getPaymentTypeForModifierProduct(cartEntryDinePlanInfo, modifier);
            jsonObject2.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentTypeForModifierProduct);
        } else {
            jsonObject2.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentType);
            paymentTypeForModifierProduct = null;
        }
        jsonArray.add(jsonObject2);
        jsonObject.add(ServicesConstants.PRODUCT_MODIFIERS, jsonArray);
        if (paymentTypeForModifierProduct != null) {
            jsonObject.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentTypeForModifierProduct);
            return jsonObject;
        }
        jsonObject.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentType);
        return jsonObject;
    }

    private final JsonObject buildNewPromoJsonObject(e<String, String> newPromoInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ServicesConstants.PROMOTION_TYPE, (String) newPromoInfo.a);
        jsonObject.addProperty(ServicesConstants.PROMOTION_VALUE, (String) newPromoInfo.b);
        return jsonObject;
    }

    private final JsonObject buildPaymentTypeJsonObject(String paymentEntry) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ServicesConstants.TYPE, paymentEntry);
        return jsonObject;
    }

    private final JsonObject buildProductJsonObject(Cart cart, CartEntry cartEntry) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ServicesConstants.PRODUCT_ID, cartEntry.getProduct().getId());
        jsonObject.addProperty("itemTrackerId", Integer.valueOf(cartEntry.getItemTrackerId()));
        CartEntryDinePlanInfo cartEntryDinePlanInfo = cart.getCartEntryDinePlanInfo(cartEntry);
        String paymentTypeForCartEntry = cart.getPaymentTypeForCartEntry(cartEntry);
        jsonObject.addProperty(ServicesConstants.PRODUCT_PAYMENT_TYPE, paymentTypeForCartEntry);
        Collection<CartEntryModifier> modifiersCollection = cartEntry.getModifiersCollection();
        Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
        Intrinsics.checkNotNull(paymentTypeForCartEntry);
        jsonObject.add(ServicesConstants.PRODUCT_MODIFIERS, getCartEntryModifiersForOrderTotal(modifiersCollection, cartEntryDinePlanInfo, paymentTypeForCartEntry));
        return jsonObject;
    }

    private final JsonObject buildPromoCodeJsonObject(String promoCode) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ServicesConstants.PROMOTION_TYPE, ServicesConstants.PROMOTION_TYPE_CODE);
        jsonObject.addProperty(ServicesConstants.PROMOTION_VALUE, promoCode);
        return jsonObject;
    }

    private final JsonObject buildPromoUuidJsonObject(String promoUuid) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(ServicesConstants.PROMOTION_TYPE, ServicesConstants.PROMOTION_TYPE_UUID);
        jsonObject.addProperty(ServicesConstants.PROMOTION_VALUE, promoUuid);
        return jsonObject;
    }

    private final JsonArray buildPromotionsJsonArray(List<String> promoCodeList, List<String> promoUuidList) {
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = promoCodeList.iterator();
        while (it.hasNext()) {
            jsonArray.add(buildPromoCodeJsonObject(it.next()));
        }
        Iterator<String> it2 = promoUuidList.iterator();
        while (it2.hasNext()) {
            jsonArray.add(buildPromoUuidJsonObject(it2.next()));
        }
        return jsonArray;
    }

    private final JsonArray getCartEntryModifiersForOrderTotal(Collection<CartEntryModifier> cartEntryModifierCollection, CartEntryDinePlanInfo cartEntryDinePlanInfo, String paymentType) {
        MenuProduct product;
        JsonArray jsonArray = new JsonArray();
        if (!CollectionUtils.isNullOrEmpty(cartEntryModifierCollection)) {
            for (CartEntryModifier cartEntryModifier : cartEntryModifierCollection) {
                if (cartEntryModifier == null || (product = cartEntryModifier.getProduct()) == null) {
                    throw new IllegalStateException("Menu product can not be null");
                }
                jsonArray.add(buildJsonModifier(cartEntryModifier, product, cartEntryDinePlanInfo, paymentType));
            }
        }
        return jsonArray;
    }

    private final String getPaymentTypeForModifierProduct(CartEntryDinePlanInfo cartEntryDinePlanInfo, CartEntryModifier modifier) {
        CartEntryModifierDinePlanInfo cartEntryModifierDinePlanInfo = cartEntryDinePlanInfo.getCartEntryModifierDinePlanInfoMap().get(modifier.getModifierProductUniqueId());
        if (cartEntryModifierDinePlanInfo != null) {
            return (cartEntryModifierDinePlanInfo.isDiningPlanEligible() || cartEntryModifierDinePlanInfo.getPriceInCents() <= 0) ? MooPaymentType.DISNEY_DINING_PLAN : MooPaymentType.DISNEY_APP;
        }
        modifier.getName();
        return MooPaymentType.DISNEY_DINING_PLAN;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilder
    @NotNull
    public JsonObject buildOrderTotalBody(@NotNull OrderTotalRequestWrapper requestWrapper) {
        JsonArray jsonArray;
        Intrinsics.checkNotNullParameter(requestWrapper, "requestWrapper");
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray2 = new JsonArray();
        if (requestWrapper.getAppSessionId() != null) {
            jsonObject.addProperty(ServicesConstants.APP_SESSION_ID, requestWrapper.getAppSessionId());
        } else {
            jsonObject.add(ServicesConstants.APP_SESSION_ID, JsonNull.INSTANCE);
        }
        Cart cart = requestWrapper.getCart();
        if (cart != null) {
            jsonObject.addProperty(ServicesConstants.APP_CLIENT_ID, cart.getFacility().getVendorId());
            jsonObject.addProperty(ServicesConstants.FACILITY_ID, cart.getFacility().getFacilityMenu().getId());
            jsonObject.addProperty(ServicesConstants.ORDER_ID, cart.getOrderUuid());
        }
        jsonObject.addProperty(ServicesConstants.DINING_PLAN_ONLY, Boolean.valueOf(requestWrapper.isDiningPlanOnly()));
        if (requestWrapper.getPaymentTypesList() != null) {
            jsonArray = new JsonArray();
            List<String> paymentTypesList = requestWrapper.getPaymentTypesList();
            if (paymentTypesList != null) {
                Iterator<T> it = paymentTypesList.iterator();
                while (it.hasNext()) {
                    jsonArray.add(buildPaymentTypeJsonObject((String) it.next()));
                }
            }
        } else {
            jsonArray = null;
        }
        jsonObject.add(ServicesConstants.PAYMENT_TYPES, jsonArray);
        jsonObject.addProperty(ServicesConstants.PAYMENT_METHODS_COVER_FULL_BALANCE, Boolean.valueOf(requestWrapper.getPaymentMethodsCoverFullBalance()));
        jsonObject.addProperty(ServicesConstants.PRODUCT_TYPE, requestWrapper.getProductType());
        Cart cart2 = requestWrapper.getCart();
        if (cart2 != null) {
            for (CartEntry cartEntry : cart2.getCartEntryList()) {
                Intrinsics.checkNotNull(cartEntry);
                jsonArray2.add(buildProductJsonObject(cart2, cartEntry));
            }
            jsonObject.addProperty(ServicesConstants.RESTAURANT_ID, cart2.getFacility().getId());
        }
        jsonObject.add(ServicesConstants.PRODUCTS, jsonArray2);
        OrderTotalRequestPromo orderTotalRequestPromo = requestWrapper.getOrderTotalRequestPromo();
        if (orderTotalRequestPromo != null && orderTotalRequestPromo.hasPromotions()) {
            List<String> promoCodeList = orderTotalRequestPromo.getPromoCodeList();
            Intrinsics.checkNotNullExpressionValue(promoCodeList, "getPromoCodeList(...)");
            List<String> promoUuidList = orderTotalRequestPromo.getPromoUuidList();
            Intrinsics.checkNotNullExpressionValue(promoUuidList, "getPromoUuidList(...)");
            jsonObject.add(ServicesConstants.PROMOTIONS, buildPromotionsJsonArray(promoCodeList, promoUuidList));
            e<String, String> newPromoInfo = orderTotalRequestPromo.getNewPromoInfo();
            if (newPromoInfo != null) {
                jsonObject.add(ServicesConstants.NEW_PROMOTION_INFO, buildNewPromoJsonObject(newPromoInfo));
            }
        }
        GuestMetadata guestMetadata = requestWrapper.getGuestMetadata();
        if (guestMetadata != null) {
            jsonObject.add(ServicesConstants.GUEST_META_DATA, buildGuestMetadataJsonObject(guestMetadata, buildGuestInfoObject(guestMetadata), requestWrapper.getEmailVerified(), requestWrapper.getLastModified()));
        }
        jsonObject.addProperty(ServicesConstants.OFFER_ID, requestWrapper.getOfferId());
        return jsonObject;
    }

    @NotNull
    public final MobileOrderOrchestrationEnvironment getEnvironment() {
        return this.environment;
    }
}
