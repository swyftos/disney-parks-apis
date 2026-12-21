package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.AvatarMedia;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvatarEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/AvatarEntity;", "", "characterLarge", "Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "type", "", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/athome/model/reservation/AvatarMedia;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/Media;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/AvatarMedia;)V", "getCharacterLarge", "()Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "getType", "()Ljava/lang/String;", "getMedia", "()Lcom/go/disney/disneycruise/athome/model/reservation/AvatarMedia;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AvatarEntity {
    public static final int $stable = 8;
    private final Media characterLarge;
    private final AvatarMedia media;
    private final String type;

    public static /* synthetic */ AvatarEntity copy$default(AvatarEntity avatarEntity, Media media, String str, AvatarMedia avatarMedia, int i, Object obj) {
        if ((i & 1) != 0) {
            media = avatarEntity.characterLarge;
        }
        if ((i & 2) != 0) {
            str = avatarEntity.type;
        }
        if ((i & 4) != 0) {
            avatarMedia = avatarEntity.media;
        }
        return avatarEntity.copy(media, str, avatarMedia);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Media getCharacterLarge() {
        return this.characterLarge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AvatarMedia getMedia() {
        return this.media;
    }

    public final AvatarEntity copy(Media characterLarge, String type, AvatarMedia media) {
        return new AvatarEntity(characterLarge, type, media);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarEntity)) {
            return false;
        }
        AvatarEntity avatarEntity = (AvatarEntity) other;
        return Intrinsics.areEqual(this.characterLarge, avatarEntity.characterLarge) && Intrinsics.areEqual(this.type, avatarEntity.type) && Intrinsics.areEqual(this.media, avatarEntity.media);
    }

    public int hashCode() {
        Media media = this.characterLarge;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AvatarMedia avatarMedia = this.media;
        return iHashCode2 + (avatarMedia != null ? avatarMedia.hashCode() : 0);
    }

    public String toString() {
        return "AvatarEntity(characterLarge=" + this.characterLarge + ", type=" + this.type + ", media=" + this.media + ")";
    }

    public AvatarEntity(Media media, String str, AvatarMedia avatarMedia) {
        this.characterLarge = media;
        this.type = str;
        this.media = avatarMedia;
    }

    public final Media getCharacterLarge() {
        return this.characterLarge;
    }

    public final String getType() {
        return this.type;
    }

    public final AvatarMedia getMedia() {
        return this.media;
    }
}
