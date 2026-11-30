package com.disney.wdpro.recommender.domain.genie_day.cache;

import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/cache/RecommenderMyDayCacheData;", "", "swid", "", "cacheTimestamp", "itineraryDate", "genieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;)V", "getSwid", "()Ljava/lang/String;", "getCacheTimestamp", "getItineraryDate", "getGenieDay", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderMyDayCacheData {
    public static final int $stable = 8;

    @NotNull
    private final String cacheTimestamp;

    @NotNull
    private final RecommenderGenieDay genieDay;

    @NotNull
    private final String itineraryDate;

    @NotNull
    private final String swid;

    public RecommenderMyDayCacheData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull RecommenderGenieDay recommenderGenieDay) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(str2, "cacheTimestamp");
        Intrinsics.checkNotNullParameter(str3, "itineraryDate");
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "genieDay");
        this.swid = str;
        this.cacheTimestamp = str2;
        this.itineraryDate = str3;
        this.genieDay = recommenderGenieDay;
    }

    public static /* synthetic */ RecommenderMyDayCacheData copy$default(RecommenderMyDayCacheData recommenderMyDayCacheData, String str, String str2, String str3, RecommenderGenieDay recommenderGenieDay, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderMyDayCacheData.swid;
        }
        if ((i & 2) != 0) {
            str2 = recommenderMyDayCacheData.cacheTimestamp;
        }
        if ((i & 4) != 0) {
            str3 = recommenderMyDayCacheData.itineraryDate;
        }
        if ((i & 8) != 0) {
            recommenderGenieDay = recommenderMyDayCacheData.genieDay;
        }
        return recommenderMyDayCacheData.copy(str, str2, str3, recommenderGenieDay);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCacheTimestamp() {
        return this.cacheTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecommenderGenieDay getGenieDay() {
        return this.genieDay;
    }

    @NotNull
    public final RecommenderMyDayCacheData copy(@NotNull String swid, @NotNull String cacheTimestamp, @NotNull String itineraryDate, @NotNull RecommenderGenieDay genieDay) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(cacheTimestamp, "cacheTimestamp");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(genieDay, "genieDay");
        return new RecommenderMyDayCacheData(swid, cacheTimestamp, itineraryDate, genieDay);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderMyDayCacheData)) {
            return false;
        }
        RecommenderMyDayCacheData recommenderMyDayCacheData = (RecommenderMyDayCacheData) other;
        return Intrinsics.areEqual(this.swid, recommenderMyDayCacheData.swid) && Intrinsics.areEqual(this.cacheTimestamp, recommenderMyDayCacheData.cacheTimestamp) && Intrinsics.areEqual(this.itineraryDate, recommenderMyDayCacheData.itineraryDate) && Intrinsics.areEqual(this.genieDay, recommenderMyDayCacheData.genieDay);
    }

    @NotNull
    public final String getCacheTimestamp() {
        return this.cacheTimestamp;
    }

    @NotNull
    public final RecommenderGenieDay getGenieDay() {
        return this.genieDay;
    }

    @NotNull
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (((((this.swid.hashCode() * 31) + this.cacheTimestamp.hashCode()) * 31) + this.itineraryDate.hashCode()) * 31) + this.genieDay.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderMyDayCacheData(swid=" + this.swid + ", cacheTimestamp=" + this.cacheTimestamp + ", itineraryDate=" + this.itineraryDate + ", genieDay=" + this.genieDay + ")";
    }
}
