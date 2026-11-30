package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;", "", "swid", "", "itineraryDate", "Ljava/time/LocalDate;", "interactionCount", "", "removedByUser", "", RecommenderThemerConstants.TYPE, "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;IZLjava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getItineraryDate", "()Ljava/time/LocalDate;", "getInteractionCount", "()I", "getRemovedByUser", "()Z", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderRAInteraction {
    public static final int $stable = 8;
    private final int interactionCount;

    @NotNull
    private final LocalDate itineraryDate;
    private final boolean removedByUser;

    @NotNull
    private final String swid;

    @NotNull
    private final String type;

    public RecommenderRAInteraction(@NotNull String str, @NotNull LocalDate localDate, int i, boolean z, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(localDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(str2, RecommenderThemerConstants.TYPE);
        this.swid = str;
        this.itineraryDate = localDate;
        this.interactionCount = i;
        this.removedByUser = z;
        this.type = str2;
    }

    public static /* synthetic */ RecommenderRAInteraction copy$default(RecommenderRAInteraction recommenderRAInteraction, String str, LocalDate localDate, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recommenderRAInteraction.swid;
        }
        if ((i2 & 2) != 0) {
            localDate = recommenderRAInteraction.itineraryDate;
        }
        if ((i2 & 4) != 0) {
            i = recommenderRAInteraction.interactionCount;
        }
        if ((i2 & 8) != 0) {
            z = recommenderRAInteraction.removedByUser;
        }
        if ((i2 & 16) != 0) {
            str2 = recommenderRAInteraction.type;
        }
        String str3 = str2;
        int i3 = i;
        return recommenderRAInteraction.copy(str, localDate, i3, z, str3);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInteractionCount() {
        return this.interactionCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRemovedByUser() {
        return this.removedByUser;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final RecommenderRAInteraction copy(@NotNull String swid, @NotNull LocalDate itineraryDate, int interactionCount, boolean removedByUser, @NotNull String type) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        return new RecommenderRAInteraction(swid, itineraryDate, interactionCount, removedByUser, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRAInteraction)) {
            return false;
        }
        RecommenderRAInteraction recommenderRAInteraction = (RecommenderRAInteraction) other;
        return Intrinsics.areEqual(this.swid, recommenderRAInteraction.swid) && Intrinsics.areEqual(this.itineraryDate, recommenderRAInteraction.itineraryDate) && this.interactionCount == recommenderRAInteraction.interactionCount && this.removedByUser == recommenderRAInteraction.removedByUser && Intrinsics.areEqual(this.type, recommenderRAInteraction.type);
    }

    public final int getInteractionCount() {
        return this.interactionCount;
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
        return (((((((this.swid.hashCode() * 31) + this.itineraryDate.hashCode()) * 31) + Integer.hashCode(this.interactionCount)) * 31) + Boolean.hashCode(this.removedByUser)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderRAInteraction(swid=" + this.swid + ", itineraryDate=" + this.itineraryDate + ", interactionCount=" + this.interactionCount + ", removedByUser=" + this.removedByUser + ", type=" + this.type + ")";
    }
}
