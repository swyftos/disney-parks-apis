package com.disney.wdpro.recommender.domain.genie_day.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderGuestData;", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderGuest;", "guestId", "", "avatarImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getAvatarImageUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGuestData implements RecommenderGuest {
    public static final int $stable = 0;

    @NotNull
    private final String avatarImageUrl;

    @NotNull
    private final String guestId;

    public RecommenderGuestData(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "avatarImageUrl");
        this.guestId = str;
        this.avatarImageUrl = str2;
    }

    public static /* synthetic */ RecommenderGuestData copy$default(RecommenderGuestData recommenderGuestData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderGuestData.guestId;
        }
        if ((i & 2) != 0) {
            str2 = recommenderGuestData.avatarImageUrl;
        }
        return recommenderGuestData.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @NotNull
    public final RecommenderGuestData copy(@NotNull String guestId, @NotNull String avatarImageUrl) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(avatarImageUrl, "avatarImageUrl");
        return new RecommenderGuestData(guestId, avatarImageUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGuestData)) {
            return false;
        }
        RecommenderGuestData recommenderGuestData = (RecommenderGuestData) other;
        return Intrinsics.areEqual(this.guestId, recommenderGuestData.guestId) && Intrinsics.areEqual(this.avatarImageUrl, recommenderGuestData.avatarImageUrl);
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.model.RecommenderGuest
    @NotNull
    public String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.model.RecommenderGuest
    @NotNull
    public String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.avatarImageUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderGuestData(guestId=" + this.guestId + ", avatarImageUrl=" + this.avatarImageUrl + ")";
    }
}
