package com.disney.wdpro.park.hubcampaign;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.hubcampaign.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002\u0012 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R/\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R/\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/a;", "", "", "", "Lkotlin/Pair;", "facilityWaitTimesAndStatuses", "userPreferences", "mobileOrderData", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "c", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AuxiliaryHubCampaignData {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Pair<String, String>> facilityWaitTimesAndStatuses;

    @NotNull
    private final Map<String, Pair<String, String>> mobileOrderData;

    @NotNull
    private final Map<String, Object> userPreferences;

    public AuxiliaryHubCampaignData(@NotNull Map<String, Pair<String, String>> map, @NotNull Map<String, ? extends Object> map2, @NotNull Map<String, Pair<String, String>> map3) {
        Intrinsics.checkNotNullParameter(map, "facilityWaitTimesAndStatuses");
        Intrinsics.checkNotNullParameter(map2, "userPreferences");
        Intrinsics.checkNotNullParameter(map3, "mobileOrderData");
        this.facilityWaitTimesAndStatuses = map;
        this.userPreferences = map2;
        this.mobileOrderData = map3;
    }

    @NotNull
    public final Map<String, Pair<String, String>> a() {
        return this.facilityWaitTimesAndStatuses;
    }

    @NotNull
    public final Map<String, Pair<String, String>> b() {
        return this.mobileOrderData;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.userPreferences;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuxiliaryHubCampaignData)) {
            return false;
        }
        AuxiliaryHubCampaignData auxiliaryHubCampaignData = (AuxiliaryHubCampaignData) other;
        return Intrinsics.areEqual(this.facilityWaitTimesAndStatuses, auxiliaryHubCampaignData.facilityWaitTimesAndStatuses) && Intrinsics.areEqual(this.userPreferences, auxiliaryHubCampaignData.userPreferences) && Intrinsics.areEqual(this.mobileOrderData, auxiliaryHubCampaignData.mobileOrderData);
    }

    public int hashCode() {
        return (((this.facilityWaitTimesAndStatuses.hashCode() * 31) + this.userPreferences.hashCode()) * 31) + this.mobileOrderData.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuxiliaryHubCampaignData(facilityWaitTimesAndStatuses=" + this.facilityWaitTimesAndStatuses + ", userPreferences=" + this.userPreferences + ", mobileOrderData=" + this.mobileOrderData + ")";
    }

    public /* synthetic */ AuxiliaryHubCampaignData(Map map, Map map2, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, map2, (i & 4) != 0 ? MapsKt.emptyMap() : map3);
    }
}
