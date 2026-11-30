package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetPriorityExperiencesRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.DATE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3GetPriorityExperiencesRequest {

    @NotNull
    private final String date;

    @NotNull
    private final String parkId;

    public V3GetPriorityExperiencesRequest(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.DATE);
        this.parkId = str;
        this.date = str2;
    }

    public static /* synthetic */ V3GetPriorityExperiencesRequest copy$default(V3GetPriorityExperiencesRequest v3GetPriorityExperiencesRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3GetPriorityExperiencesRequest.parkId;
        }
        if ((i & 2) != 0) {
            str2 = v3GetPriorityExperiencesRequest.date;
        }
        return v3GetPriorityExperiencesRequest.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final V3GetPriorityExperiencesRequest copy(@NotNull String parkId, @NotNull String date) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        return new V3GetPriorityExperiencesRequest(parkId, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3GetPriorityExperiencesRequest)) {
            return false;
        }
        V3GetPriorityExperiencesRequest v3GetPriorityExperiencesRequest = (V3GetPriorityExperiencesRequest) other;
        return Intrinsics.areEqual(this.parkId, v3GetPriorityExperiencesRequest.parkId) && Intrinsics.areEqual(this.date, v3GetPriorityExperiencesRequest.date);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return (this.parkId.hashCode() * 31) + this.date.hashCode();
    }

    @NotNull
    public String toString() {
        return "V3GetPriorityExperiencesRequest(parkId=" + this.parkId + ", date=" + this.date + ")";
    }
}
