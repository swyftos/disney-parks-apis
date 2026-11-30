package com.disney.wdpro.photopasslib.domain;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;", "", "photoPassId", "", "bitmapQR", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getPhotoPassId", "()Ljava/lang/String;", "getBitmapQR", "()Landroid/graphics/Bitmap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhotoPassQR {
    public static final int $stable = 8;

    @Nullable
    private final Bitmap bitmapQR;

    @NotNull
    private final String photoPassId;

    public PhotoPassQR(@NotNull String str, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(str, "photoPassId");
        this.photoPassId = str;
        this.bitmapQR = bitmap;
    }

    public static /* synthetic */ PhotoPassQR copy$default(PhotoPassQR photoPassQR, String str, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoPassQR.photoPassId;
        }
        if ((i & 2) != 0) {
            bitmap = photoPassQR.bitmapQR;
        }
        return photoPassQR.copy(str, bitmap);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoPassId() {
        return this.photoPassId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getBitmapQR() {
        return this.bitmapQR;
    }

    @NotNull
    public final PhotoPassQR copy(@NotNull String photoPassId, @Nullable Bitmap bitmapQR) {
        Intrinsics.checkNotNullParameter(photoPassId, "photoPassId");
        return new PhotoPassQR(photoPassId, bitmapQR);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassQR)) {
            return false;
        }
        PhotoPassQR photoPassQR = (PhotoPassQR) other;
        return Intrinsics.areEqual(this.photoPassId, photoPassQR.photoPassId) && Intrinsics.areEqual(this.bitmapQR, photoPassQR.bitmapQR);
    }

    @Nullable
    public final Bitmap getBitmapQR() {
        return this.bitmapQR;
    }

    @NotNull
    public final String getPhotoPassId() {
        return this.photoPassId;
    }

    public int hashCode() {
        int iHashCode = this.photoPassId.hashCode() * 31;
        Bitmap bitmap = this.bitmapQR;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    @NotNull
    public String toString() {
        return "PhotoPassQR(photoPassId=" + this.photoPassId + ", bitmapQR=" + this.bitmapQR + ")";
    }
}
