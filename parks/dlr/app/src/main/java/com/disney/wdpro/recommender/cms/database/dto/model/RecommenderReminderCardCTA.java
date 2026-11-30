package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderTextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderReminderCardCTA;", "", "deeplink", "", "isRounded", "", "textWithAccessibility", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderTextWithAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderTextWithAccessibility;)V", "getDeeplink", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTextWithAccessibility", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderTextWithAccessibility;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderTextWithAccessibility;)Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderReminderCardCTA;", "equals", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderReminderCardCTA {

    @Nullable
    private final String deeplink;

    @Nullable
    private final Boolean isRounded;

    @Nullable
    private final RecommenderTextWithAccessibility textWithAccessibility;

    public RecommenderReminderCardCTA() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RecommenderReminderCardCTA copy$default(RecommenderReminderCardCTA recommenderReminderCardCTA, String str, Boolean bool, RecommenderTextWithAccessibility recommenderTextWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderReminderCardCTA.deeplink;
        }
        if ((i & 2) != 0) {
            bool = recommenderReminderCardCTA.isRounded;
        }
        if ((i & 4) != 0) {
            recommenderTextWithAccessibility = recommenderReminderCardCTA.textWithAccessibility;
        }
        return recommenderReminderCardCTA.copy(str, bool, recommenderTextWithAccessibility);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsRounded() {
        return this.isRounded;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommenderTextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @NotNull
    public final RecommenderReminderCardCTA copy(@Nullable String deeplink, @Nullable Boolean isRounded, @Nullable RecommenderTextWithAccessibility textWithAccessibility) {
        return new RecommenderReminderCardCTA(deeplink, isRounded, textWithAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderReminderCardCTA)) {
            return false;
        }
        RecommenderReminderCardCTA recommenderReminderCardCTA = (RecommenderReminderCardCTA) other;
        return Intrinsics.areEqual(this.deeplink, recommenderReminderCardCTA.deeplink) && Intrinsics.areEqual(this.isRounded, recommenderReminderCardCTA.isRounded) && Intrinsics.areEqual(this.textWithAccessibility, recommenderReminderCardCTA.textWithAccessibility);
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    public final RecommenderTextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        String str = this.deeplink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isRounded;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        RecommenderTextWithAccessibility recommenderTextWithAccessibility = this.textWithAccessibility;
        return iHashCode2 + (recommenderTextWithAccessibility != null ? recommenderTextWithAccessibility.hashCode() : 0);
    }

    @Nullable
    public final Boolean isRounded() {
        return this.isRounded;
    }

    @NotNull
    public String toString() {
        return "RecommenderReminderCardCTA(deeplink=" + this.deeplink + ", isRounded=" + this.isRounded + ", textWithAccessibility=" + this.textWithAccessibility + ")";
    }

    public RecommenderReminderCardCTA(@Nullable String str, @Nullable Boolean bool, @Nullable RecommenderTextWithAccessibility recommenderTextWithAccessibility) {
        this.deeplink = str;
        this.isRounded = bool;
        this.textWithAccessibility = recommenderTextWithAccessibility;
    }

    public /* synthetic */ RecommenderReminderCardCTA(String str, Boolean bool, RecommenderTextWithAccessibility recommenderTextWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : recommenderTextWithAccessibility);
    }
}
