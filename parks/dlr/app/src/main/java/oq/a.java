package oq;

import com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b4\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Loq/a;", StringUtils.EMPTY, StringUtils.EMPTY, "key", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "AvailabilityRequest", "OfferId", "FacilityId", "DinePlanState", "ArrivalWindowsOffers", "Products", "AppSessionId", "ErrorCode", "UpsellProductId", "DisneyVisaDiscountApplied", "ReloadOrderTotalReason", "PaymentTypes", "AppAuthorizationError", "OrderUUID", "EntryPoint", "OldArrivalWindow", "NewArrivalWindow", "ArrivalWindow", "Orders", "PlacedAt", "OrderState", "ItemUUID", "ItemName", "Url", "DinePlanOnly", "StackTrace", "CategoryUuid", "CategoryName", "GeolocationEnabled", "Initialized", "ApplicabilityEvent", "IsQrCode", "Availability", "UnavailableProducts", "Action", "InventoryCheckEnabled", "OrderSessionId", "PreviousOfferId", "PickupType", "PickupMaterialRequestId", "MaterialRequest", "ExpirationDate", "TtlSeconds", "ConfiguredRadiusMeters", "DistanceFromCenterMeters", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    AvailabilityRequest("availabilityRequest"),
    OfferId("offerId"),
    FacilityId("facilityId"),
    DinePlanState("dinePlanState"),
    ArrivalWindowsOffers("offers"),
    Products("products"),
    AppSessionId("appSessionId"),
    ErrorCode("errorCode"),
    UpsellProductId("upsellProductId"),
    DisneyVisaDiscountApplied("disneyVisaDiscountApplied"),
    ReloadOrderTotalReason("reason"),
    PaymentTypes("paymentTypes"),
    AppAuthorizationError("appAuthorizationError"),
    OrderUUID("orderUUID"),
    EntryPoint(TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY),
    OldArrivalWindow("oldArrivalWindow"),
    NewArrivalWindow("newArrivalWindow"),
    ArrivalWindow("arrivalWindow"),
    Orders("orders"),
    PlacedAt("placedAt"),
    OrderState("orderState"),
    ItemUUID("itemUUID"),
    ItemName("itemName"),
    Url("url"),
    DinePlanOnly("dinePlanOnly"),
    StackTrace("stackTrace"),
    CategoryUuid("categoryUUID"),
    CategoryName("categoryName"),
    GeolocationEnabled("geolocationEnabled"),
    Initialized("initialized"),
    ApplicabilityEvent("applicabilityEvent"),
    IsQrCode("isQrCode"),
    Availability("availability"),
    UnavailableProducts("unavailableProducts"),
    Action("action"),
    InventoryCheckEnabled("inventoryCheckEnabled"),
    OrderSessionId("orderSessionId"),
    PreviousOfferId("previousOfferId"),
    PickupType("pickupType"),
    PickupMaterialRequestId("pickupMaterialRequestId"),
    MaterialRequest("materialRequest"),
    ExpirationDate("expirationDate"),
    TtlSeconds("ttlSeconds"),
    ConfiguredRadiusMeters("configuredRadiusMeters"),
    DistanceFromCenterMeters("distanceFromCenterMeters");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String key;

    a(String str) {
        this.key = str;
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
