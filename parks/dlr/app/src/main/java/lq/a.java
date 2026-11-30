package lq;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Llq/a;", StringUtils.EMPTY, StringUtils.EMPTY, "key", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "Description", "FacilityId", "CartItems", "NewItem", "MissingContent", "DpaySessionId", "GeolocationRequired", "ConfirmationId", "OrderId", "EnableFlashLight", "Sku", "NewPurchase", "Items", "DisneyVisaDiscountApplied", "CartSessionId", "Fees", "Endpoint", "StoreGroupCount", "StoreCount", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    Description(Breadcrumb.ERROR_DESCRIPTION_KEY),
    FacilityId("facilityId"),
    CartItems("cartItems"),
    NewItem("newItem"),
    MissingContent("missingContent"),
    DpaySessionId("dpaySessionId"),
    GeolocationRequired("geolocationRequired"),
    ConfirmationId("confirmationId"),
    OrderId("orderId"),
    EnableFlashLight("enableFlashLight"),
    Sku("sku"),
    NewPurchase("isNewPurchase"),
    Items("Items"),
    DisneyVisaDiscountApplied("disneyVisaDiscountApplied"),
    CartSessionId("cartSessionId"),
    Fees("fees"),
    Endpoint("endpoint"),
    StoreGroupCount("storeGroupCount"),
    StoreCount("storeCount");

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
