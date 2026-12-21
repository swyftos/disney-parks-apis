package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediasEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/MediasEntity;", "", "standardFinderThumb", "Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "stateroomDetailHeroMedia", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/Media;Lcom/go/disney/disneycruise/athome/model/reservation/Media;)V", "getStandardFinderThumb", "()Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "getStateroomDetailHeroMedia", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MediasEntity {
    public static final int $stable = 8;
    private final Media standardFinderThumb;
    private final Media stateroomDetailHeroMedia;

    public static /* synthetic */ MediasEntity copy$default(MediasEntity mediasEntity, Media media, Media media2, int i, Object obj) {
        if ((i & 1) != 0) {
            media = mediasEntity.standardFinderThumb;
        }
        if ((i & 2) != 0) {
            media2 = mediasEntity.stateroomDetailHeroMedia;
        }
        return mediasEntity.copy(media, media2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Media getStandardFinderThumb() {
        return this.standardFinderThumb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Media getStateroomDetailHeroMedia() {
        return this.stateroomDetailHeroMedia;
    }

    public final MediasEntity copy(Media standardFinderThumb, Media stateroomDetailHeroMedia) {
        return new MediasEntity(standardFinderThumb, stateroomDetailHeroMedia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediasEntity)) {
            return false;
        }
        MediasEntity mediasEntity = (MediasEntity) other;
        return Intrinsics.areEqual(this.standardFinderThumb, mediasEntity.standardFinderThumb) && Intrinsics.areEqual(this.stateroomDetailHeroMedia, mediasEntity.stateroomDetailHeroMedia);
    }

    public int hashCode() {
        Media media = this.standardFinderThumb;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        Media media2 = this.stateroomDetailHeroMedia;
        return iHashCode + (media2 != null ? media2.hashCode() : 0);
    }

    public String toString() {
        return "MediasEntity(standardFinderThumb=" + this.standardFinderThumb + ", stateroomDetailHeroMedia=" + this.stateroomDetailHeroMedia + ")";
    }

    public MediasEntity(Media media, Media media2) {
        this.standardFinderThumb = media;
        this.stateroomDetailHeroMedia = media2;
    }

    public final Media getStandardFinderThumb() {
        return this.standardFinderThumb;
    }

    public final Media getStateroomDetailHeroMedia() {
        return this.stateroomDetailHeroMedia;
    }
}
