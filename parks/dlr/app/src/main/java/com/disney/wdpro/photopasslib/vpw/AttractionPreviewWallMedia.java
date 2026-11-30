package com.disney.wdpro.photopasslib.vpw;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "Ljava/io/Serializable;", "bundleId", "", "isSelected", "", "displayCaptureDate", "captureDateService", "thumbUri", "mediumUri", "status", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBundleId", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getDisplayCaptureDate", "getCaptureDateService", "getThumbUri", "getMediumUri", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AttractionPreviewWallMedia implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String bundleId;

    @NotNull
    private final String captureDateService;

    @NotNull
    private final String displayCaptureDate;
    private boolean isSelected;

    @NotNull
    private final String mediumUri;

    @NotNull
    private final String status;

    @NotNull
    private final String thumbUri;

    public AttractionPreviewWallMedia(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "bundleId");
        Intrinsics.checkNotNullParameter(str2, "displayCaptureDate");
        Intrinsics.checkNotNullParameter(str3, "captureDateService");
        Intrinsics.checkNotNullParameter(str4, "thumbUri");
        Intrinsics.checkNotNullParameter(str5, "mediumUri");
        Intrinsics.checkNotNullParameter(str6, "status");
        this.bundleId = str;
        this.isSelected = z;
        this.displayCaptureDate = str2;
        this.captureDateService = str3;
        this.thumbUri = str4;
        this.mediumUri = str5;
        this.status = str6;
    }

    public static /* synthetic */ AttractionPreviewWallMedia copy$default(AttractionPreviewWallMedia attractionPreviewWallMedia, String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attractionPreviewWallMedia.bundleId;
        }
        if ((i & 2) != 0) {
            z = attractionPreviewWallMedia.isSelected;
        }
        if ((i & 4) != 0) {
            str2 = attractionPreviewWallMedia.displayCaptureDate;
        }
        if ((i & 8) != 0) {
            str3 = attractionPreviewWallMedia.captureDateService;
        }
        if ((i & 16) != 0) {
            str4 = attractionPreviewWallMedia.thumbUri;
        }
        if ((i & 32) != 0) {
            str5 = attractionPreviewWallMedia.mediumUri;
        }
        if ((i & 64) != 0) {
            str6 = attractionPreviewWallMedia.status;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return attractionPreviewWallMedia.copy(str, z, str10, str3, str9, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBundleId() {
        return this.bundleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayCaptureDate() {
        return this.displayCaptureDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCaptureDateService() {
        return this.captureDateService;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThumbUri() {
        return this.thumbUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMediumUri() {
        return this.mediumUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final AttractionPreviewWallMedia copy(@NotNull String bundleId, boolean isSelected, @NotNull String displayCaptureDate, @NotNull String captureDateService, @NotNull String thumbUri, @NotNull String mediumUri, @NotNull String status) {
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        Intrinsics.checkNotNullParameter(displayCaptureDate, "displayCaptureDate");
        Intrinsics.checkNotNullParameter(captureDateService, "captureDateService");
        Intrinsics.checkNotNullParameter(thumbUri, "thumbUri");
        Intrinsics.checkNotNullParameter(mediumUri, "mediumUri");
        Intrinsics.checkNotNullParameter(status, "status");
        return new AttractionPreviewWallMedia(bundleId, isSelected, displayCaptureDate, captureDateService, thumbUri, mediumUri, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttractionPreviewWallMedia)) {
            return false;
        }
        AttractionPreviewWallMedia attractionPreviewWallMedia = (AttractionPreviewWallMedia) other;
        return Intrinsics.areEqual(this.bundleId, attractionPreviewWallMedia.bundleId) && this.isSelected == attractionPreviewWallMedia.isSelected && Intrinsics.areEqual(this.displayCaptureDate, attractionPreviewWallMedia.displayCaptureDate) && Intrinsics.areEqual(this.captureDateService, attractionPreviewWallMedia.captureDateService) && Intrinsics.areEqual(this.thumbUri, attractionPreviewWallMedia.thumbUri) && Intrinsics.areEqual(this.mediumUri, attractionPreviewWallMedia.mediumUri) && Intrinsics.areEqual(this.status, attractionPreviewWallMedia.status);
    }

    @NotNull
    public final String getBundleId() {
        return this.bundleId;
    }

    @NotNull
    public final String getCaptureDateService() {
        return this.captureDateService;
    }

    @NotNull
    public final String getDisplayCaptureDate() {
        return this.displayCaptureDate;
    }

    @NotNull
    public final String getMediumUri() {
        return this.mediumUri;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getThumbUri() {
        return this.thumbUri;
    }

    public int hashCode() {
        return (((((((((((this.bundleId.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.displayCaptureDate.hashCode()) * 31) + this.captureDateService.hashCode()) * 31) + this.thumbUri.hashCode()) * 31) + this.mediumUri.hashCode()) * 31) + this.status.hashCode();
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        return "AttractionPreviewWallMedia(bundleId=" + this.bundleId + ", isSelected=" + this.isSelected + ", displayCaptureDate=" + this.displayCaptureDate + ", captureDateService=" + this.captureDateService + ", thumbUri=" + this.thumbUri + ", mediumUri=" + this.mediumUri + ", status=" + this.status + ")";
    }

    public /* synthetic */ AttractionPreviewWallMedia(String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, str3, str4, str5, str6);
    }
}
