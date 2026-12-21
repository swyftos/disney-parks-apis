package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.MediaData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHalfStackHeaderData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackHeaderData;", "", "gratuityHeaderMedia", "Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;)V", "getGratuityHeaderMedia", "()Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "setGratuityHeaderMedia", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityHalfStackHeaderData {
    private MediaData gratuityHeaderMedia;

    public static /* synthetic */ GratuityHalfStackHeaderData copy$default(GratuityHalfStackHeaderData gratuityHalfStackHeaderData, MediaData mediaData, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaData = gratuityHalfStackHeaderData.gratuityHeaderMedia;
        }
        return gratuityHalfStackHeaderData.copy(mediaData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaData getGratuityHeaderMedia() {
        return this.gratuityHeaderMedia;
    }

    public final GratuityHalfStackHeaderData copy(MediaData gratuityHeaderMedia) {
        return new GratuityHalfStackHeaderData(gratuityHeaderMedia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GratuityHalfStackHeaderData) && Intrinsics.areEqual(this.gratuityHeaderMedia, ((GratuityHalfStackHeaderData) other).gratuityHeaderMedia);
    }

    public int hashCode() {
        MediaData mediaData = this.gratuityHeaderMedia;
        if (mediaData == null) {
            return 0;
        }
        return mediaData.hashCode();
    }

    public String toString() {
        return "GratuityHalfStackHeaderData(gratuityHeaderMedia=" + this.gratuityHeaderMedia + ")";
    }

    public GratuityHalfStackHeaderData(MediaData mediaData) {
        this.gratuityHeaderMedia = mediaData;
    }

    public final MediaData getGratuityHeaderMedia() {
        return this.gratuityHeaderMedia;
    }

    public final void setGratuityHeaderMedia(MediaData mediaData) {
        this.gratuityHeaderMedia = mediaData;
    }
}
