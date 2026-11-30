package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryCouponUserSelection;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.CouponDetail;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.BaseApiRequest;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model.MooBodyProperty;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oq.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J6\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\"\u0010#JA\u0010+\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;Loq/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "cartEntryModifiers", "Lcom/google/gson/JsonArray;", "modifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildModifiers", "(Ljava/util/Collection;Lcom/google/gson/JsonArray;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "customApplicability", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;", "dinePlan", "startTime", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlanApplicability;", "ddpApplicability", "(ZLcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "entryToModify", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryCouponUserSelection;", "couponUserSelection", "Lcom/google/gson/JsonObject;", "buildApplicabilityRequestBody$opp_dine_ui_release", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryCouponUserSelection;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "buildApplicabilityRequestBody", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApplicabilityApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplicabilityApiImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n774#2:163\n865#2,2:164\n1869#2,2:166\n1869#2,2:168\n1869#2,2:170\n*S KotlinDebug\n*F\n+ 1 ApplicabilityApiImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApiImpl\n*L\n85#1:163\n85#1:164,2\n85#1:166,2\n95#1:168,2\n135#1:170,2\n*E\n"})
public final class ApplicabilityApiImpl extends BaseApiRequest implements ApplicabilityApi {
    public static final int $stable = 8;

    @NotNull
    private final MooUrlBuilder urlBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ApplicabilityApiImpl(@NotNull MooUrlBuilder mooUrlBuilder, @NotNull x xVar, @Named("MobileOrderCustomDecoderInjectName") @NotNull h.a aVar, @Named("MobileOrderCurrentAppVersionName") @NotNull String str, @NotNull o oVar, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        super(xVar, aVar, str, oVar, bVar);
        Intrinsics.checkNotNullParameter(mooUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(xVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.urlBuilder = mooUrlBuilder;
    }

    public static /* synthetic */ JsonObject buildApplicabilityRequestBody$opp_dine_ui_release$default(ApplicabilityApiImpl applicabilityApiImpl, Cart cart, DinePlan dinePlan, CartEntry cartEntry, CartEntryCouponUserSelection cartEntryCouponUserSelection, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            cartEntry = null;
        }
        if ((i & 8) != 0) {
            cartEntryCouponUserSelection = null;
        }
        return applicabilityApiImpl.buildApplicabilityRequestBody$opp_dine_ui_release(cart, dinePlan, cartEntry, cartEntryCouponUserSelection, str);
    }

    private final void buildModifiers(Collection<CartEntryModifier> cartEntryModifiers, JsonArray modifiers) {
        for (CartEntryModifier cartEntryModifier : cartEntryModifiers) {
            if (!cartEntryModifier.isRequired()) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(MooBodyProperty.MENU_ITEM_SKU.getProperty(), cartEntryModifier.getSkuId());
                jsonObject.addProperty(MooBodyProperty.MENU_PARENT_ITEM_SKU.getProperty(), cartEntryModifier.getModifierUniqueId());
                modifiers.add(jsonObject);
            }
            MenuProduct product = cartEntryModifier.getProduct();
            if (product != null) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty(MooBodyProperty.MENU_ITEM_SKU.getProperty(), product.getSkuId());
                jsonObject2.addProperty(MooBodyProperty.MENU_PARENT_ITEM_SKU.getProperty(), cartEntryModifier.getModifierProductUniqueId());
                modifiers.add(jsonObject2);
                Collection<CartEntryModifier> modifiersCollection = cartEntryModifier.getModifiersCollection();
                Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
                if (modifiersCollection != null && !modifiersCollection.isEmpty()) {
                    buildModifiers(modifiersCollection, modifiers);
                }
            }
        }
    }

    @NotNull
    public final JsonObject buildApplicabilityRequestBody$opp_dine_ui_release(@NotNull Cart cart, @NotNull DinePlan dinePlan, @Nullable CartEntry entryToModify, @Nullable CartEntryCouponUserSelection couponUserSelection, @Nullable String startTime) {
        Intrinsics.checkNotNullParameter(cart, "cart");
        Intrinsics.checkNotNullParameter(dinePlan, "dinePlan");
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Facility facility = cart.getFacility();
        if (facility != null) {
            jsonObject.addProperty(MooBodyProperty.STORE_ID.getProperty(), facility.getStoreId());
            String property = MooBodyProperty.MEAL_PERIOD_TYPE.getProperty();
            FacilityMenu facilityMenu = facility.getFacilityMenu();
            String mealPeriodName = facilityMenu != null ? facilityMenu.getMealPeriodName() : null;
            if (mealPeriodName == null) {
                mealPeriodName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            jsonObject.addProperty(property, mealPeriodName);
        }
        List couponDetails = dinePlan.getCouponDetails();
        Intrinsics.checkNotNullExpressionValue(couponDetails, "getCouponDetails(...)");
        ArrayList<CouponDetail> arrayList = new ArrayList();
        for (Object obj : couponDetails) {
            if (((CouponDetail) obj).getAvailable() > 0) {
                arrayList.add(obj);
            }
        }
        for (CouponDetail couponDetail : arrayList) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(MooBodyProperty.COUPON_CODE.getProperty(), couponDetail.getCouponCode());
            jsonObject2.addProperty(MooBodyProperty.DP_YEAR.getProperty(), Integer.valueOf(couponDetail.getCouponYear()));
            jsonObject2.addProperty(MooBodyProperty.DP_ENTITLEMENT_COUNT.getProperty(), Integer.valueOf(couponDetail.getAvailable()));
            jsonArray.add(jsonObject2);
        }
        jsonObject.add(MooBodyProperty.DINING_PLANS.getProperty(), jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        Collection<CartEntry> cartEntryList = cart.getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        for (CartEntry cartEntry : cartEntryList) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty(MooBodyProperty.MENU_ITEM_TRACKER.getProperty(), Integer.valueOf(cartEntry.getItemTrackerId()));
            String property2 = MooBodyProperty.MENU_ITEM_SKU.getProperty();
            MenuProduct product = cartEntry.getProduct();
            String skuId = product != null ? product.getSkuId() : null;
            if (skuId == null) {
                skuId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            jsonObject3.addProperty(property2, skuId);
            CartEntryCouponUserSelection couponUserSelection2 = (entryToModify == null || cartEntry.getItemTrackerId() != entryToModify.getItemTrackerId()) ? cart.getCouponUserSelection(cartEntry) : couponUserSelection;
            jsonObject3.addProperty(MooBodyProperty.COUPON_CODE.getProperty(), couponUserSelection2 != null ? couponUserSelection2.getCouponCode() : null);
            if (!Intrinsics.areEqual(couponUserSelection2 != null ? couponUserSelection2.getCouponCode() : null, "NONE")) {
                jsonObject3.addProperty(MooBodyProperty.DP_YEAR.getProperty(), couponUserSelection2 != null ? Integer.valueOf(couponUserSelection2.getCouponYear()) : null);
            }
            JsonArray jsonArray3 = new JsonArray();
            Collection<CartEntryModifier> modifiersCollection = cartEntry.getModifiersCollection();
            Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
            buildModifiers(modifiersCollection, jsonArray3);
            if (jsonArray3.size() > 0) {
                jsonObject3.add(MooBodyProperty.ADD_ON_ITEMS.getProperty(), jsonArray3);
            }
            jsonArray2.add(jsonObject3);
        }
        jsonObject.add(MooBodyProperty.MENU_ITEMS.getProperty(), jsonArray2);
        if (startTime != null && startTime.length() != 0) {
            jsonObject.addProperty(MooBodyProperty.ARRIVAL_WINDOW_START_TIME.getProperty(), startTime);
        }
        return jsonObject;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi
    @Nullable
    public Object ddpApplicability(boolean z, @NotNull Cart cart, @NotNull DinePlan dinePlan, @NotNull String str, @NotNull Continuation<? super OppResponse<DinePlanApplicability>> continuation) {
        return makeRequest(new BaseApiRequest.ApiRequestParams.Builder(this.urlBuilder.buildApplicabilityUrl(z), DinePlanApplicability.class).requestMethod(BaseApiRequest.RequestMethod.POST).body(buildApplicabilityRequestBody$opp_dine_ui_release$default(this, cart, dinePlan, null, null, str, 12, null)).build(), continuation);
    }
}
