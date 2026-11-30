package com.disney.wdpro.recommender.domain.genie_day;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMyDayDataParams;", "", "swid", "", "itineraryDate", "guestAffiliations", "", "regionIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getSwid", "()Ljava/lang/String;", "getItineraryDate", "getGuestAffiliations", "()Ljava/util/List;", "getRegionIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderMyDayDataParams {
    public static final int $stable = 8;

    @NotNull
    private final List<String> guestAffiliations;

    @NotNull
    private final String itineraryDate;

    @Nullable
    private final List<String> regionIds;

    @NotNull
    private final String swid;

    public RecommenderMyDayDataParams(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(str2, "itineraryDate");
        Intrinsics.checkNotNullParameter(list, "guestAffiliations");
        this.swid = str;
        this.itineraryDate = str2;
        this.guestAffiliations = list;
        this.regionIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderMyDayDataParams copy$default(RecommenderMyDayDataParams recommenderMyDayDataParams, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderMyDayDataParams.swid;
        }
        if ((i & 2) != 0) {
            str2 = recommenderMyDayDataParams.itineraryDate;
        }
        if ((i & 4) != 0) {
            list = recommenderMyDayDataParams.guestAffiliations;
        }
        if ((i & 8) != 0) {
            list2 = recommenderMyDayDataParams.regionIds;
        }
        return recommenderMyDayDataParams.copy(str, str2, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestAffiliations;
    }

    @Nullable
    public final List<String> component4() {
        return this.regionIds;
    }

    @NotNull
    public final RecommenderMyDayDataParams copy(@NotNull String swid, @NotNull String itineraryDate, @NotNull List<String> guestAffiliations, @Nullable List<String> regionIds) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        return new RecommenderMyDayDataParams(swid, itineraryDate, guestAffiliations, regionIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderMyDayDataParams)) {
            return false;
        }
        RecommenderMyDayDataParams recommenderMyDayDataParams = (RecommenderMyDayDataParams) other;
        return Intrinsics.areEqual(this.swid, recommenderMyDayDataParams.swid) && Intrinsics.areEqual(this.itineraryDate, recommenderMyDayDataParams.itineraryDate) && Intrinsics.areEqual(this.guestAffiliations, recommenderMyDayDataParams.guestAffiliations) && Intrinsics.areEqual(this.regionIds, recommenderMyDayDataParams.regionIds);
    }

    @NotNull
    public final List<String> getGuestAffiliations() {
        return this.guestAffiliations;
    }

    @NotNull
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    @Nullable
    public final List<String> getRegionIds() {
        return this.regionIds;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        int iHashCode = ((((this.swid.hashCode() * 31) + this.itineraryDate.hashCode()) * 31) + this.guestAffiliations.hashCode()) * 31;
        List<String> list = this.regionIds;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommenderMyDayDataParams(swid=" + this.swid + ", itineraryDate=" + this.itineraryDate + ", guestAffiliations=" + this.guestAffiliations + ", regionIds=" + this.regionIds + ")";
    }
}
