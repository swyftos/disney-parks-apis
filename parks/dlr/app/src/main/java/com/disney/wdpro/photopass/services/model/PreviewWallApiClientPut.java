package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/PreviewWallApiClientPut;", "", "previewWall", "", "Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "<init>", "(Ljava/util/List;)V", "getPreviewWall", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class PreviewWallApiClientPut {

    @NotNull
    private final List<PreviewWall> previewWall;

    public PreviewWallApiClientPut(@NotNull List<PreviewWall> list) {
        Intrinsics.checkNotNullParameter(list, "previewWall");
        this.previewWall = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreviewWallApiClientPut copy$default(PreviewWallApiClientPut previewWallApiClientPut, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = previewWallApiClientPut.previewWall;
        }
        return previewWallApiClientPut.copy(list);
    }

    @NotNull
    public final List<PreviewWall> component1() {
        return this.previewWall;
    }

    @NotNull
    public final PreviewWallApiClientPut copy(@NotNull List<PreviewWall> previewWall) {
        Intrinsics.checkNotNullParameter(previewWall, "previewWall");
        return new PreviewWallApiClientPut(previewWall);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PreviewWallApiClientPut) && Intrinsics.areEqual(this.previewWall, ((PreviewWallApiClientPut) other).previewWall);
    }

    @NotNull
    public final List<PreviewWall> getPreviewWall() {
        return this.previewWall;
    }

    public int hashCode() {
        return this.previewWall.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreviewWallApiClientPut(previewWall=" + this.previewWall + ")";
    }
}
