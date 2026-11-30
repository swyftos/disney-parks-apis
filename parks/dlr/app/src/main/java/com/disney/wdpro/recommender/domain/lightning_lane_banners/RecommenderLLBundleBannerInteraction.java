package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteraction;", "", "swid", "", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "removedByUser", "", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Z)V", "getSwid", "()Ljava/lang/String;", "getItineraryDate", "()Ljava/time/LocalDate;", "getType", "getRemovedByUser", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderLLBundleBannerInteraction {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate itineraryDate;
    private final boolean removedByUser;

    @NotNull
    private final String swid;

    @NotNull
    private final String type;

    public RecommenderLLBundleBannerInteraction(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(localDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(str2, RecommenderThemerConstants.TYPE);
        this.swid = str;
        this.itineraryDate = localDate;
        this.type = str2;
        this.removedByUser = z;
    }

    public static /* synthetic */ RecommenderLLBundleBannerInteraction copy$default(RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction, String str, LocalDate localDate, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderLLBundleBannerInteraction.swid;
        }
        if ((i & 2) != 0) {
            localDate = recommenderLLBundleBannerInteraction.itineraryDate;
        }
        if ((i & 4) != 0) {
            str2 = recommenderLLBundleBannerInteraction.type;
        }
        if ((i & 8) != 0) {
            z = recommenderLLBundleBannerInteraction.removedByUser;
        }
        return recommenderLLBundleBannerInteraction.copy(str, localDate, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRemovedByUser() {
        return this.removedByUser;
    }

    @NotNull
    public final RecommenderLLBundleBannerInteraction copy(@NotNull String swid, @NotNull LocalDate itineraryDate, @NotNull String type, boolean removedByUser) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        return new RecommenderLLBundleBannerInteraction(swid, itineraryDate, type, removedByUser);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBundleBannerInteraction)) {
            return false;
        }
        RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction = (RecommenderLLBundleBannerInteraction) other;
        return Intrinsics.areEqual(this.swid, recommenderLLBundleBannerInteraction.swid) && Intrinsics.areEqual(this.itineraryDate, recommenderLLBundleBannerInteraction.itineraryDate) && Intrinsics.areEqual(this.type, recommenderLLBundleBannerInteraction.type) && this.removedByUser == recommenderLLBundleBannerInteraction.removedByUser;
    }

    @NotNull
    public final LocalDate getItineraryDate() {
        return this.itineraryDate;
    }

    public final boolean getRemovedByUser() {
        return this.removedByUser;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.swid.hashCode() * 31) + this.itineraryDate.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.removedByUser);
    }

    @NotNull
    public String toString() {
        return "RecommenderLLBundleBannerInteraction(swid=" + this.swid + ", itineraryDate=" + this.itineraryDate + ", type=" + this.type + ", removedByUser=" + this.removedByUser + ")";
    }
}
