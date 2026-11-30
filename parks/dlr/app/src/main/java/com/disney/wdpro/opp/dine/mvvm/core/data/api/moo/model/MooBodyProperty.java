package com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/model/MooBodyProperty;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "property", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getProperty", "()Ljava/lang/String;", "STORE_ID", "MEAL_PERIOD_TYPE", "COUPON_CODE", "DP_YEAR", "DP_ENTITLEMENT_COUNT", "DINING_PLANS", "MENU_ITEM_TRACKER", "MENU_ITEM_SKU", "MENU_PARENT_ITEM_SKU", "ADD_ON_ITEMS", "MENU_ITEMS", "ARRIVAL_WINDOW_START_TIME", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MooBodyProperty {
    STORE_ID("storeId"),
    MEAL_PERIOD_TYPE("mealPeriodType"),
    COUPON_CODE("couponCode"),
    DP_YEAR("year"),
    DP_ENTITLEMENT_COUNT("entitlementCount"),
    DINING_PLANS("diningPlans"),
    MENU_ITEM_TRACKER("itemTrackerId"),
    MENU_ITEM_SKU("itemSku"),
    MENU_PARENT_ITEM_SKU("parentItemSku"),
    ADD_ON_ITEMS("addOnItems"),
    MENU_ITEMS("menuItems"),
    ARRIVAL_WINDOW_START_TIME("arrivalStartTime");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String property;

    MooBodyProperty(String str) {
        this.property = str;
    }

    @NotNull
    public static EnumEntries<MooBodyProperty> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getProperty() {
        return this.property;
    }
}
