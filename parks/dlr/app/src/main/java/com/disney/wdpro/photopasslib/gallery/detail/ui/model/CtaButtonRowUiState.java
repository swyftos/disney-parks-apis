package com.disney.wdpro.photopasslib.gallery.detail.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;", "", "isBuyVisible", "", "isDownloadVisible", "photoGiftsMode", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/PhotoGiftsMode;", "isMoreVisible", "<init>", "(ZZLcom/disney/wdpro/photopasslib/gallery/detail/ui/model/PhotoGiftsMode;Z)V", "()Z", "getPhotoGiftsMode", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/PhotoGiftsMode;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaButtonRowUiState {
    public static final int $stable = 0;
    private final boolean isBuyVisible;
    private final boolean isDownloadVisible;
    private final boolean isMoreVisible;

    @Nullable
    private final PhotoGiftsMode photoGiftsMode;

    public CtaButtonRowUiState() {
        this(false, false, null, false, 15, null);
    }

    public static /* synthetic */ CtaButtonRowUiState copy$default(CtaButtonRowUiState ctaButtonRowUiState, boolean z, boolean z2, PhotoGiftsMode photoGiftsMode, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = ctaButtonRowUiState.isBuyVisible;
        }
        if ((i & 2) != 0) {
            z2 = ctaButtonRowUiState.isDownloadVisible;
        }
        if ((i & 4) != 0) {
            photoGiftsMode = ctaButtonRowUiState.photoGiftsMode;
        }
        if ((i & 8) != 0) {
            z3 = ctaButtonRowUiState.isMoreVisible;
        }
        return ctaButtonRowUiState.copy(z, z2, photoGiftsMode, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBuyVisible() {
        return this.isBuyVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDownloadVisible() {
        return this.isDownloadVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoGiftsMode getPhotoGiftsMode() {
        return this.photoGiftsMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMoreVisible() {
        return this.isMoreVisible;
    }

    @NotNull
    public final CtaButtonRowUiState copy(boolean isBuyVisible, boolean isDownloadVisible, @Nullable PhotoGiftsMode photoGiftsMode, boolean isMoreVisible) {
        return new CtaButtonRowUiState(isBuyVisible, isDownloadVisible, photoGiftsMode, isMoreVisible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaButtonRowUiState)) {
            return false;
        }
        CtaButtonRowUiState ctaButtonRowUiState = (CtaButtonRowUiState) other;
        return this.isBuyVisible == ctaButtonRowUiState.isBuyVisible && this.isDownloadVisible == ctaButtonRowUiState.isDownloadVisible && this.photoGiftsMode == ctaButtonRowUiState.photoGiftsMode && this.isMoreVisible == ctaButtonRowUiState.isMoreVisible;
    }

    @Nullable
    public final PhotoGiftsMode getPhotoGiftsMode() {
        return this.photoGiftsMode;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isBuyVisible) * 31) + Boolean.hashCode(this.isDownloadVisible)) * 31;
        PhotoGiftsMode photoGiftsMode = this.photoGiftsMode;
        return ((iHashCode + (photoGiftsMode == null ? 0 : photoGiftsMode.hashCode())) * 31) + Boolean.hashCode(this.isMoreVisible);
    }

    public final boolean isBuyVisible() {
        return this.isBuyVisible;
    }

    public final boolean isDownloadVisible() {
        return this.isDownloadVisible;
    }

    public final boolean isMoreVisible() {
        return this.isMoreVisible;
    }

    @NotNull
    public String toString() {
        return "CtaButtonRowUiState(isBuyVisible=" + this.isBuyVisible + ", isDownloadVisible=" + this.isDownloadVisible + ", photoGiftsMode=" + this.photoGiftsMode + ", isMoreVisible=" + this.isMoreVisible + ")";
    }

    public CtaButtonRowUiState(boolean z, boolean z2, @Nullable PhotoGiftsMode photoGiftsMode, boolean z3) {
        this.isBuyVisible = z;
        this.isDownloadVisible = z2;
        this.photoGiftsMode = photoGiftsMode;
        this.isMoreVisible = z3;
    }

    public /* synthetic */ CtaButtonRowUiState(boolean z, boolean z2, PhotoGiftsMode photoGiftsMode, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : photoGiftsMode, (i & 8) != 0 ? true : z3);
    }
}
