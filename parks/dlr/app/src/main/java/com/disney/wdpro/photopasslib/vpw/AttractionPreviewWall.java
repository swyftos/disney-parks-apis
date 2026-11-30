package com.disney.wdpro.photopasslib.vpw;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "Ljava/io/Serializable;", "groupId", "", "park", "attraction", "stockImageUri", "status", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallStatus;", "hasVideo", "", "attractionPreviewWallMedia", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallStatus;ZLjava/util/List;)V", "getGroupId", "()Ljava/lang/String;", "getPark", "getAttraction", "getStockImageUri", "getStatus", "()Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallStatus;", "setStatus", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallStatus;)V", "getHasVideo", "()Z", "getAttractionPreviewWallMedia", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AttractionPreviewWall implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String attraction;

    @NotNull
    private final List<AttractionPreviewWallMedia> attractionPreviewWallMedia;

    @NotNull
    private final String groupId;
    private final boolean hasVideo;

    @NotNull
    private final String park;

    @NotNull
    private AttractionPreviewWallStatus status;

    @NotNull
    private final String stockImageUri;

    public AttractionPreviewWall(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull AttractionPreviewWallStatus attractionPreviewWallStatus, boolean z, @NotNull List<AttractionPreviewWallMedia> list) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(str2, "park");
        Intrinsics.checkNotNullParameter(str3, "attraction");
        Intrinsics.checkNotNullParameter(str4, "stockImageUri");
        Intrinsics.checkNotNullParameter(attractionPreviewWallStatus, "status");
        Intrinsics.checkNotNullParameter(list, "attractionPreviewWallMedia");
        this.groupId = str;
        this.park = str2;
        this.attraction = str3;
        this.stockImageUri = str4;
        this.status = attractionPreviewWallStatus;
        this.hasVideo = z;
        this.attractionPreviewWallMedia = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttractionPreviewWall copy$default(AttractionPreviewWall attractionPreviewWall, String str, String str2, String str3, String str4, AttractionPreviewWallStatus attractionPreviewWallStatus, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attractionPreviewWall.groupId;
        }
        if ((i & 2) != 0) {
            str2 = attractionPreviewWall.park;
        }
        if ((i & 4) != 0) {
            str3 = attractionPreviewWall.attraction;
        }
        if ((i & 8) != 0) {
            str4 = attractionPreviewWall.stockImageUri;
        }
        if ((i & 16) != 0) {
            attractionPreviewWallStatus = attractionPreviewWall.status;
        }
        if ((i & 32) != 0) {
            z = attractionPreviewWall.hasVideo;
        }
        if ((i & 64) != 0) {
            list = attractionPreviewWall.attractionPreviewWallMedia;
        }
        boolean z2 = z;
        List list2 = list;
        AttractionPreviewWallStatus attractionPreviewWallStatus2 = attractionPreviewWallStatus;
        String str5 = str3;
        return attractionPreviewWall.copy(str, str2, str5, str4, attractionPreviewWallStatus2, z2, list2);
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

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AttractionPreviewWallStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    public final List<AttractionPreviewWallMedia> component7() {
        return this.attractionPreviewWallMedia;
    }

    @NotNull
    public final AttractionPreviewWall copy(@NotNull String groupId, @NotNull String park, @NotNull String attraction, @NotNull String stockImageUri, @NotNull AttractionPreviewWallStatus status, boolean hasVideo, @NotNull List<AttractionPreviewWallMedia> attractionPreviewWallMedia) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(attraction, "attraction");
        Intrinsics.checkNotNullParameter(stockImageUri, "stockImageUri");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(attractionPreviewWallMedia, "attractionPreviewWallMedia");
        return new AttractionPreviewWall(groupId, park, attraction, stockImageUri, status, hasVideo, attractionPreviewWallMedia);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttractionPreviewWall)) {
            return false;
        }
        AttractionPreviewWall attractionPreviewWall = (AttractionPreviewWall) other;
        return Intrinsics.areEqual(this.groupId, attractionPreviewWall.groupId) && Intrinsics.areEqual(this.park, attractionPreviewWall.park) && Intrinsics.areEqual(this.attraction, attractionPreviewWall.attraction) && Intrinsics.areEqual(this.stockImageUri, attractionPreviewWall.stockImageUri) && this.status == attractionPreviewWall.status && this.hasVideo == attractionPreviewWall.hasVideo && Intrinsics.areEqual(this.attractionPreviewWallMedia, attractionPreviewWall.attractionPreviewWallMedia);
    }

    @NotNull
    public final String getAttraction() {
        return this.attraction;
    }

    @NotNull
    public final List<AttractionPreviewWallMedia> getAttractionPreviewWallMedia() {
        return this.attractionPreviewWallMedia;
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
    public final AttractionPreviewWallStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStockImageUri() {
        return this.stockImageUri;
    }

    public int hashCode() {
        return (((((((((((this.groupId.hashCode() * 31) + this.park.hashCode()) * 31) + this.attraction.hashCode()) * 31) + this.stockImageUri.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.hasVideo)) * 31) + this.attractionPreviewWallMedia.hashCode();
    }

    public final void setStatus(@NotNull AttractionPreviewWallStatus attractionPreviewWallStatus) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallStatus, "<set-?>");
        this.status = attractionPreviewWallStatus;
    }

    @NotNull
    public String toString() {
        return "AttractionPreviewWall(groupId=" + this.groupId + ", park=" + this.park + ", attraction=" + this.attraction + ", stockImageUri=" + this.stockImageUri + ", status=" + this.status + ", hasVideo=" + this.hasVideo + ", attractionPreviewWallMedia=" + this.attractionPreviewWallMedia + ")";
    }

    public /* synthetic */ AttractionPreviewWall(String str, String str2, String str3, String str4, AttractionPreviewWallStatus attractionPreviewWallStatus, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, attractionPreviewWallStatus, (i & 32) != 0 ? false : z, list);
    }
}
