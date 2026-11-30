package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "", "groupId", "", "park", "attraction", "stockImageUri", "hasVideo", "", "previewWallMedia", "", "Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getGroupId", "()Ljava/lang/String;", "getPark", "getAttraction", "getStockImageUri", "getHasVideo", "()Z", "getPreviewWallMedia", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class PreviewWall {

    @NotNull
    private final String attraction;

    @NotNull
    private final String groupId;
    private final boolean hasVideo;

    @NotNull
    private final String park;

    @NotNull
    private final List<PreviewWallMedia> previewWallMedia;

    @NotNull
    private final String stockImageUri;

    public PreviewWall(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull List<PreviewWallMedia> list) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(str2, "park");
        Intrinsics.checkNotNullParameter(str3, "attraction");
        Intrinsics.checkNotNullParameter(str4, "stockImageUri");
        Intrinsics.checkNotNullParameter(list, "previewWallMedia");
        this.groupId = str;
        this.park = str2;
        this.attraction = str3;
        this.stockImageUri = str4;
        this.hasVideo = z;
        this.previewWallMedia = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreviewWall copy$default(PreviewWall previewWall, String str, String str2, String str3, String str4, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = previewWall.groupId;
        }
        if ((i & 2) != 0) {
            str2 = previewWall.park;
        }
        if ((i & 4) != 0) {
            str3 = previewWall.attraction;
        }
        if ((i & 8) != 0) {
            str4 = previewWall.stockImageUri;
        }
        if ((i & 16) != 0) {
            z = previewWall.hasVideo;
        }
        if ((i & 32) != 0) {
            list = previewWall.previewWallMedia;
        }
        boolean z2 = z;
        List list2 = list;
        return previewWall.copy(str, str2, str3, str4, z2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAttraction() {
        return this.attraction;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStockImageUri() {
        return this.stockImageUri;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    public final List<PreviewWallMedia> component6() {
        return this.previewWallMedia;
    }

    @NotNull
    public final PreviewWall copy(@NotNull String groupId, @NotNull String park, @NotNull String attraction, @NotNull String stockImageUri, boolean hasVideo, @NotNull List<PreviewWallMedia> previewWallMedia) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(attraction, "attraction");
        Intrinsics.checkNotNullParameter(stockImageUri, "stockImageUri");
        Intrinsics.checkNotNullParameter(previewWallMedia, "previewWallMedia");
        return new PreviewWall(groupId, park, attraction, stockImageUri, hasVideo, previewWallMedia);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewWall)) {
            return false;
        }
        PreviewWall previewWall = (PreviewWall) other;
        return Intrinsics.areEqual(this.groupId, previewWall.groupId) && Intrinsics.areEqual(this.park, previewWall.park) && Intrinsics.areEqual(this.attraction, previewWall.attraction) && Intrinsics.areEqual(this.stockImageUri, previewWall.stockImageUri) && this.hasVideo == previewWall.hasVideo && Intrinsics.areEqual(this.previewWallMedia, previewWall.previewWallMedia);
    }

    @NotNull
    public final String getAttraction() {
        return this.attraction;
    }

    @NotNull
    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    public final String getPark() {
        return this.park;
    }

    @NotNull
    public final List<PreviewWallMedia> getPreviewWallMedia() {
        return this.previewWallMedia;
    }

    @NotNull
    public final String getStockImageUri() {
        return this.stockImageUri;
    }

    public int hashCode() {
        return (((((((((this.groupId.hashCode() * 31) + this.park.hashCode()) * 31) + this.attraction.hashCode()) * 31) + this.stockImageUri.hashCode()) * 31) + Boolean.hashCode(this.hasVideo)) * 31) + this.previewWallMedia.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreviewWall(groupId=" + this.groupId + ", park=" + this.park + ", attraction=" + this.attraction + ", stockImageUri=" + this.stockImageUri + ", hasVideo=" + this.hasVideo + ", previewWallMedia=" + this.previewWallMedia + ")";
    }

    public /* synthetic */ PreviewWall(String str, String str2, String str3, String str4, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? false : z, list);
    }
}
