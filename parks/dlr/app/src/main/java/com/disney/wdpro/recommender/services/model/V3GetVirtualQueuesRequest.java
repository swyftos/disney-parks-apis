package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetVirtualQueuesRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.FACILITY_IDS, "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getFacilityIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/V3GetVirtualQueuesRequest;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3GetVirtualQueuesRequest {

    @Nullable
    private final String[] facilityIds;

    @Nullable
    private final String parkId;

    /* JADX WARN: Multi-variable type inference failed */
    public V3GetVirtualQueuesRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ V3GetVirtualQueuesRequest copy$default(V3GetVirtualQueuesRequest v3GetVirtualQueuesRequest, String str, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3GetVirtualQueuesRequest.parkId;
        }
        if ((i & 2) != 0) {
            strArr = v3GetVirtualQueuesRequest.facilityIds;
        }
        return v3GetVirtualQueuesRequest.copy(str, strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @NotNull
    public final V3GetVirtualQueuesRequest copy(@Nullable String parkId, @Nullable String[] facilityIds) {
        return new V3GetVirtualQueuesRequest(parkId, facilityIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3GetVirtualQueuesRequest)) {
            return false;
        }
        V3GetVirtualQueuesRequest v3GetVirtualQueuesRequest = (V3GetVirtualQueuesRequest) other;
        return Intrinsics.areEqual(this.parkId, v3GetVirtualQueuesRequest.parkId) && Intrinsics.areEqual(this.facilityIds, v3GetVirtualQueuesRequest.facilityIds);
    }

    @Nullable
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String[] strArr = this.facilityIds;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    @NotNull
    public String toString() {
        return "V3GetVirtualQueuesRequest(parkId=" + this.parkId + ", facilityIds=" + Arrays.toString(this.facilityIds) + ")";
    }

    public V3GetVirtualQueuesRequest(@Nullable String str, @Nullable String[] strArr) {
        this.parkId = str;
        this.facilityIds = strArr;
    }

    public /* synthetic */ V3GetVirtualQueuesRequest(String str, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : strArr);
    }
}
