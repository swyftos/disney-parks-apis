package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/PreviewWallResponse;", "", "<init>", "()V", "groupId", "", "getGroupId", "()Ljava/lang/String;", "setGroupId", "(Ljava/lang/String;)V", "park", "getPark", "setPark", "attraction", "getAttraction", "setAttraction", "stockImageUri", "getStockImageUri", "setStockImageUri", "hasVideo", "", "getHasVideo", "()Z", "setHasVideo", "(Z)V", "previewWallMediaResponse", "", "Lcom/disney/wdpro/photopass/services/dto/PreviewWallMediaResponse;", "getPreviewWallMediaResponse", "()Ljava/util/List;", "setPreviewWallMediaResponse", "(Ljava/util/List;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class PreviewWallResponse {
    public String attraction;
    public String groupId;
    private boolean hasVideo;
    public String park;

    @SerializedName("previewWallMedia")
    @NotNull
    private List<PreviewWallMediaResponse> previewWallMediaResponse = CollectionsKt.emptyList();
    public String stockImageUri;

    @NotNull
    public final String getAttraction() {
        String str = this.attraction;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attraction");
        return null;
    }

    @NotNull
    public final String getGroupId() {
        String str = this.groupId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("groupId");
        return null;
    }

    public final boolean getHasVideo() {
        return this.hasVideo;
    }

    @NotNull
    public final String getPark() {
        String str = this.park;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("park");
        return null;
    }

    @NotNull
    public final List<PreviewWallMediaResponse> getPreviewWallMediaResponse() {
        return this.previewWallMediaResponse;
    }

    @NotNull
    public final String getStockImageUri() {
        String str = this.stockImageUri;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stockImageUri");
        return null;
    }

    public final void setAttraction(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.attraction = str;
    }

    public final void setGroupId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setHasVideo(boolean z) {
        this.hasVideo = z;
    }

    public final void setPark(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.park = str;
    }

    public final void setPreviewWallMediaResponse(@NotNull List<PreviewWallMediaResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.previewWallMediaResponse = list;
    }

    public final void setStockImageUri(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stockImageUri = str;
    }
}
