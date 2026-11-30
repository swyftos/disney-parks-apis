package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "", "associated", "", "diversifiedKey", "", "rfidData", "encodingDetails", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;", "mediaDetails", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaDetails;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaDetails;)V", "getAssociated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDiversifiedKey", "()Ljava/lang/String;", "getRfidData", "getEncodingDetails", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;", "getMediaDetails", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaDetails;", "isValidResponse", "isAssociated", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingDetails;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaDetails;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "equals", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class TrackResponse {

    @Nullable
    private final Boolean associated;

    @Nullable
    private final String diversifiedKey;

    @Nullable
    private final EncodingDetails encodingDetails;

    @Nullable
    private final MediaDetails mediaDetails;

    @Nullable
    private final String rfidData;

    public TrackResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TrackResponse copy$default(TrackResponse trackResponse, Boolean bool, String str, String str2, EncodingDetails encodingDetails, MediaDetails mediaDetails, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            bool = trackResponse.getAssociated();
        }
        if ((i & 2) != 0) {
            str = trackResponse.getDiversifiedKey();
        }
        if ((i & 4) != 0) {
            str2 = trackResponse.getRfidData();
        }
        if ((i & 8) != 0) {
            encodingDetails = trackResponse.getEncodingDetails();
        }
        if ((i & 16) != 0) {
            mediaDetails = trackResponse.getMediaDetails();
        }
        MediaDetails mediaDetails2 = mediaDetails;
        String str3 = str2;
        return trackResponse.copy(bool, str, str3, encodingDetails, mediaDetails2);
    }

    @Nullable
    public final Boolean component1() {
        return getAssociated();
    }

    @Nullable
    public final String component2() {
        return getDiversifiedKey();
    }

    @Nullable
    public final String component3() {
        return getRfidData();
    }

    @Nullable
    public final EncodingDetails component4() {
        return getEncodingDetails();
    }

    @Nullable
    public final MediaDetails component5() {
        return getMediaDetails();
    }

    @NotNull
    public final TrackResponse copy(@Nullable Boolean associated, @Nullable String diversifiedKey, @Nullable String rfidData, @Nullable EncodingDetails encodingDetails, @Nullable MediaDetails mediaDetails) {
        return new TrackResponse(associated, diversifiedKey, rfidData, encodingDetails, mediaDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackResponse)) {
            return false;
        }
        TrackResponse trackResponse = (TrackResponse) other;
        return Intrinsics.areEqual(getAssociated(), trackResponse.getAssociated()) && Intrinsics.areEqual(getDiversifiedKey(), trackResponse.getDiversifiedKey()) && Intrinsics.areEqual(getRfidData(), trackResponse.getRfidData()) && Intrinsics.areEqual(getEncodingDetails(), trackResponse.getEncodingDetails()) && Intrinsics.areEqual(getMediaDetails(), trackResponse.getMediaDetails());
    }

    @Nullable
    public Boolean getAssociated() {
        return this.associated;
    }

    @Nullable
    public String getDiversifiedKey() {
        return this.diversifiedKey;
    }

    @Nullable
    public EncodingDetails getEncodingDetails() {
        return this.encodingDetails;
    }

    @Nullable
    public MediaDetails getMediaDetails() {
        return this.mediaDetails;
    }

    @Nullable
    public String getRfidData() {
        return this.rfidData;
    }

    public int hashCode() {
        return ((((((((getAssociated() == null ? 0 : getAssociated().hashCode()) * 31) + (getDiversifiedKey() == null ? 0 : getDiversifiedKey().hashCode())) * 31) + (getRfidData() == null ? 0 : getRfidData().hashCode())) * 31) + (getEncodingDetails() == null ? 0 : getEncodingDetails().hashCode())) * 31) + (getMediaDetails() != null ? getMediaDetails().hashCode() : 0);
    }

    public boolean isAssociated() {
        return getAssociated() != null && Intrinsics.areEqual(getAssociated(), Boolean.TRUE);
    }

    public boolean isValidResponse() {
        String diversifiedKey;
        String rfidData;
        return (getAssociated() == null || (diversifiedKey = getDiversifiedKey()) == null || diversifiedKey.length() == 0 || (rfidData = getRfidData()) == null || rfidData.length() == 0) ? false : true;
    }

    @NotNull
    public String toString() {
        return "TrackResponse(associated=" + getAssociated() + ", diversifiedKey=" + getDiversifiedKey() + ", rfidData=" + getRfidData() + ", encodingDetails=" + getEncodingDetails() + ", mediaDetails=" + getMediaDetails() + ")";
    }

    public TrackResponse(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable EncodingDetails encodingDetails, @Nullable MediaDetails mediaDetails) {
        this.associated = bool;
        this.diversifiedKey = str;
        this.rfidData = str2;
        this.encodingDetails = encodingDetails;
        this.mediaDetails = mediaDetails;
    }

    public /* synthetic */ TrackResponse(Boolean bool, String str, String str2, EncodingDetails encodingDetails, MediaDetails mediaDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : encodingDetails, (i & 16) != 0 ? null : mediaDetails);
    }
}
