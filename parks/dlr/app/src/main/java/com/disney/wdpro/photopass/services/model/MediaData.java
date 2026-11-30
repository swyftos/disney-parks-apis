package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/MediaData;", "", "uri", "", "analyticsUri", "width", "", "height", "renditionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getUri", "()Ljava/lang/String;", "getAnalyticsUri", "getWidth", "()I", "getHeight", "getRenditionType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MediaData {

    @NotNull
    private final String analyticsUri;
    private final int height;

    @NotNull
    private final String renditionType;

    @NotNull
    private final String uri;
    private final int width;

    public MediaData(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(str2, "analyticsUri");
        Intrinsics.checkNotNullParameter(str3, "renditionType");
        this.uri = str;
        this.analyticsUri = str2;
        this.width = i;
        this.height = i2;
        this.renditionType = str3;
    }

    public static /* synthetic */ MediaData copy$default(MediaData mediaData, String str, String str2, int i, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mediaData.uri;
        }
        if ((i3 & 2) != 0) {
            str2 = mediaData.analyticsUri;
        }
        if ((i3 & 4) != 0) {
            i = mediaData.width;
        }
        if ((i3 & 8) != 0) {
            i2 = mediaData.height;
        }
        if ((i3 & 16) != 0) {
            str3 = mediaData.renditionType;
        }
        String str4 = str3;
        int i4 = i;
        return mediaData.copy(str, str2, i4, i2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnalyticsUri() {
        return this.analyticsUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRenditionType() {
        return this.renditionType;
    }

    @NotNull
    public final MediaData copy(@NotNull String uri, @NotNull String analyticsUri, int width, int height, @NotNull String renditionType) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(analyticsUri, "analyticsUri");
        Intrinsics.checkNotNullParameter(renditionType, "renditionType");
        return new MediaData(uri, analyticsUri, width, height, renditionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaData)) {
            return false;
        }
        MediaData mediaData = (MediaData) other;
        return Intrinsics.areEqual(this.uri, mediaData.uri) && Intrinsics.areEqual(this.analyticsUri, mediaData.analyticsUri) && this.width == mediaData.width && this.height == mediaData.height && Intrinsics.areEqual(this.renditionType, mediaData.renditionType);
    }

    @NotNull
    public final String getAnalyticsUri() {
        return this.analyticsUri;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getRenditionType() {
        return this.renditionType;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((this.uri.hashCode() * 31) + this.analyticsUri.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.renditionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "MediaData(uri=" + this.uri + ", analyticsUri=" + this.analyticsUri + ", width=" + this.width + ", height=" + this.height + ", renditionType=" + this.renditionType + ")";
    }
}
