package pq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lpq/f;", StringUtils.EMPTY, StringUtils.EMPTY, "event", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getEvent", "()Ljava/lang/String;", "Initialization", "ImHere", "Cancel", "ChangeArrivalWindow", "InactiveWindow", "PullToRefresh", "OrderNotification", "OrdersNotification", "Parsing", "PickupMaterial", "PickupBarcodeExpire", "GeofenceValidation", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum f {
    Initialization("initialization"),
    ImHere("imHere"),
    Cancel("cancel"),
    ChangeArrivalWindow("changeArrivalWindow"),
    InactiveWindow("inactiveWindow"),
    PullToRefresh("pullToRefresh"),
    OrderNotification("orderNotification"),
    OrdersNotification("ordersNotification"),
    Parsing("parsing"),
    PickupMaterial("pickupMaterial"),
    PickupBarcodeExpire("pickupBarcodeExpire"),
    GeofenceValidation("geofenceValidation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String event;

    f(String str) {
        this.event = str;
    }

    @NotNull
    public static EnumEntries<f> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }
}
