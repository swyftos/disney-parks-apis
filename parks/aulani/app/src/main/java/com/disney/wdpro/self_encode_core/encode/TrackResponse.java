package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0006\u0010!\u001a\u00020\u0003J\u0006\u0010\"\u001a\u00020\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;", "", "associated", "", "diversifiedKey", "", "rfidData", "encodingDetails", "Lcom/disney/wdpro/self_encode_core/encode/EncodingDetails;", "mediaDetails", "Lcom/disney/wdpro/self_encode_core/encode/MediaDetails;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/EncodingDetails;Lcom/disney/wdpro/self_encode_core/encode/MediaDetails;)V", "getAssociated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDiversifiedKey", "()Ljava/lang/String;", "getEncodingDetails", "()Lcom/disney/wdpro/self_encode_core/encode/EncodingDetails;", "getMediaDetails", "()Lcom/disney/wdpro/self_encode_core/encode/MediaDetails;", "getRfidData", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/EncodingDetails;Lcom/disney/wdpro/self_encode_core/encode/MediaDetails;)Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;", "equals", "other", "hashCode", "", "isAssociated", "isValidResponse", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TrackResponse {
    private final Boolean associated;
    private final String diversifiedKey;
    private final EncodingDetails encodingDetails;
    private final MediaDetails mediaDetails;
    private final String rfidData;

    public TrackResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TrackResponse copy$default(TrackResponse trackResponse, Boolean bool, String str, String str2, EncodingDetails encodingDetails, MediaDetails mediaDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = trackResponse.associated;
        }
        if ((i & 2) != 0) {
            str = trackResponse.diversifiedKey;
        }
        if ((i & 4) != 0) {
            str2 = trackResponse.rfidData;
        }
        if ((i & 8) != 0) {
            encodingDetails = trackResponse.encodingDetails;
        }
        if ((i & 16) != 0) {
            mediaDetails = trackResponse.mediaDetails;
        }
        MediaDetails mediaDetails2 = mediaDetails;
        String str3 = str2;
        return trackResponse.copy(bool, str, str3, encodingDetails, mediaDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAssociated() {
        return this.associated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRfidData() {
        return this.rfidData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EncodingDetails getEncodingDetails() {
        return this.encodingDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MediaDetails getMediaDetails() {
        return this.mediaDetails;
    }

    public final TrackResponse copy(Boolean associated, String diversifiedKey, String rfidData, EncodingDetails encodingDetails, MediaDetails mediaDetails) {
        return new TrackResponse(associated, diversifiedKey, rfidData, encodingDetails, mediaDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackResponse)) {
            return false;
        }
        TrackResponse trackResponse = (TrackResponse) other;
        return Intrinsics.areEqual(this.associated, trackResponse.associated) && Intrinsics.areEqual(this.diversifiedKey, trackResponse.diversifiedKey) && Intrinsics.areEqual(this.rfidData, trackResponse.rfidData) && Intrinsics.areEqual(this.encodingDetails, trackResponse.encodingDetails) && Intrinsics.areEqual(this.mediaDetails, trackResponse.mediaDetails);
    }

    public int hashCode() {
        Boolean bool = this.associated;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.diversifiedKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rfidData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EncodingDetails encodingDetails = this.encodingDetails;
        int iHashCode4 = (iHashCode3 + (encodingDetails == null ? 0 : encodingDetails.hashCode())) * 31;
        MediaDetails mediaDetails = this.mediaDetails;
        return iHashCode4 + (mediaDetails != null ? mediaDetails.hashCode() : 0);
    }

    public String toString() {
        return "TrackResponse(associated=" + this.associated + ", diversifiedKey=" + this.diversifiedKey + ", rfidData=" + this.rfidData + ", encodingDetails=" + this.encodingDetails + ", mediaDetails=" + this.mediaDetails + ")";
    }

    public TrackResponse(Boolean bool, String str, String str2, EncodingDetails encodingDetails, MediaDetails mediaDetails) {
        this.associated = bool;
        this.diversifiedKey = str;
        this.rfidData = str2;
        this.encodingDetails = encodingDetails;
        this.mediaDetails = mediaDetails;
    }

    public /* synthetic */ TrackResponse(Boolean bool, String str, String str2, EncodingDetails encodingDetails, MediaDetails mediaDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : encodingDetails, (i & 16) != 0 ? null : mediaDetails);
    }

    public final Boolean getAssociated() {
        return this.associated;
    }

    public final String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    public final String getRfidData() {
        return this.rfidData;
    }

    public final EncodingDetails getEncodingDetails() {
        return this.encodingDetails;
    }

    public final MediaDetails getMediaDetails() {
        return this.mediaDetails;
    }

    public final boolean isValidResponse() {
        String str;
        String str2;
        return (this.associated == null || (str = this.diversifiedKey) == null || str.length() == 0 || (str2 = this.rfidData) == null || str2.length() == 0) ? false : true;
    }

    public final boolean isAssociated() {
        Boolean bool = this.associated;
        return bool != null && Intrinsics.areEqual(bool, true);
    }
}
