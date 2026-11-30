package com.disney.wdpro.recommender.services.model.parkhopping;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "", "parkHoppingWindowByParkId", "", "", "Lcom/disney/wdpro/recommender/services/model/parkhopping/ParkHoppingWindow;", "<init>", "(Ljava/util/Map;)V", "getParkHoppingWindowByParkId", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V4ParkHoppingHoursResponse {

    @Nullable
    private final Map<String, ParkHoppingWindow> parkHoppingWindowByParkId;

    public V4ParkHoppingHoursResponse(@Nullable Map<String, ParkHoppingWindow> map) {
        this.parkHoppingWindowByParkId = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V4ParkHoppingHoursResponse copy$default(V4ParkHoppingHoursResponse v4ParkHoppingHoursResponse, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = v4ParkHoppingHoursResponse.parkHoppingWindowByParkId;
        }
        return v4ParkHoppingHoursResponse.copy(map);
    }

    @Nullable
    public final Map<String, ParkHoppingWindow> component1() {
        return this.parkHoppingWindowByParkId;
    }

    @NotNull
    public final V4ParkHoppingHoursResponse copy(@Nullable Map<String, ParkHoppingWindow> parkHoppingWindowByParkId) {
        return new V4ParkHoppingHoursResponse(parkHoppingWindowByParkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof V4ParkHoppingHoursResponse) && Intrinsics.areEqual(this.parkHoppingWindowByParkId, ((V4ParkHoppingHoursResponse) other).parkHoppingWindowByParkId);
    }

    @Nullable
    public final Map<String, ParkHoppingWindow> getParkHoppingWindowByParkId() {
        return this.parkHoppingWindowByParkId;
    }

    public int hashCode() {
        Map<String, ParkHoppingWindow> map = this.parkHoppingWindowByParkId;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "V4ParkHoppingHoursResponse(parkHoppingWindowByParkId=" + this.parkHoppingWindowByParkId + ")";
    }
}
