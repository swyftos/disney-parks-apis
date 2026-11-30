package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "", "bundleId", "", "confirm", "", "captureDate", "thumbUri", "mediumUri", "status", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBundleId", "()Ljava/lang/String;", "getConfirm", "()Z", "getCaptureDate", "getThumbUri", "getMediumUri", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class PreviewWallMedia {

    @NotNull
    private final String bundleId;

    @NotNull
    private final String captureDate;
    private final boolean confirm;

    @NotNull
    private final String mediumUri;

    @NotNull
    private final String status;

    @NotNull
    private final String thumbUri;

    public PreviewWallMedia(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "bundleId");
        Intrinsics.checkNotNullParameter(str2, "captureDate");
        Intrinsics.checkNotNullParameter(str3, "thumbUri");
        Intrinsics.checkNotNullParameter(str4, "mediumUri");
        Intrinsics.checkNotNullParameter(str5, "status");
        this.bundleId = str;
        this.confirm = z;
        this.captureDate = str2;
        this.thumbUri = str3;
        this.mediumUri = str4;
        this.status = str5;
    }

    public static /* synthetic */ PreviewWallMedia copy$default(PreviewWallMedia previewWallMedia, String str, boolean z, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = previewWallMedia.bundleId;
        }
        if ((i & 2) != 0) {
            z = previewWallMedia.confirm;
        }
        if ((i & 4) != 0) {
            str2 = previewWallMedia.captureDate;
        }
        if ((i & 8) != 0) {
            str3 = previewWallMedia.thumbUri;
        }
        if ((i & 16) != 0) {
            str4 = previewWallMedia.mediumUri;
        }
        if ((i & 32) != 0) {
            str5 = previewWallMedia.status;
        }
        String str6 = str4;
        String str7 = str5;
        return previewWallMedia.copy(str, z, str2, str3, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBundleId() {
        return this.bundleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConfirm() {
        return this.confirm;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbUri() {
        return this.thumbUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMediumUri() {
        return this.mediumUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final PreviewWallMedia copy(@NotNull String bundleId, boolean confirm, @NotNull String captureDate, @NotNull String thumbUri, @NotNull String mediumUri, @NotNull String status) {
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        Intrinsics.checkNotNullParameter(captureDate, "captureDate");
        Intrinsics.checkNotNullParameter(thumbUri, "thumbUri");
        Intrinsics.checkNotNullParameter(mediumUri, "mediumUri");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PreviewWallMedia(bundleId, confirm, captureDate, thumbUri, mediumUri, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewWallMedia)) {
            return false;
        }
        PreviewWallMedia previewWallMedia = (PreviewWallMedia) other;
        return Intrinsics.areEqual(this.bundleId, previewWallMedia.bundleId) && this.confirm == previewWallMedia.confirm && Intrinsics.areEqual(this.captureDate, previewWallMedia.captureDate) && Intrinsics.areEqual(this.thumbUri, previewWallMedia.thumbUri) && Intrinsics.areEqual(this.mediumUri, previewWallMedia.mediumUri) && Intrinsics.areEqual(this.status, previewWallMedia.status);
    }

    @NotNull
    public final String getBundleId() {
        return this.bundleId;
    }

    @NotNull
    public final String getCaptureDate() {
        return this.captureDate;
    }

    public final boolean getConfirm() {
        return this.confirm;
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
        return (((((((((this.bundleId.hashCode() * 31) + Boolean.hashCode(this.confirm)) * 31) + this.captureDate.hashCode()) * 31) + this.thumbUri.hashCode()) * 31) + this.mediumUri.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreviewWallMedia(bundleId=" + this.bundleId + ", confirm=" + this.confirm + ", captureDate=" + this.captureDate + ", thumbUri=" + this.thumbUri + ", mediumUri=" + this.mediumUri + ", status=" + this.status + ")";
    }

    public /* synthetic */ PreviewWallMedia(String str, boolean z, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, str3, str4, str5);
    }
}
