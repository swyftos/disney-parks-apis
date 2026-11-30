package com.disney.wdpro.photopasslib.gallery.ui.model;

import androidx.work.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;", "", "", "detailCtasVisible", "Landroidx/work/s0$c;", "downloadState", "", "downloadProgress", "<init>", "(ZLandroidx/work/s0$c;I)V", "component1", "()Z", "component2", "()Landroidx/work/s0$c;", "component3", "()I", "copy", "(ZLandroidx/work/s0$c;I)Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getDetailCtasVisible", "Landroidx/work/s0$c;", "getDownloadState", "I", "getDownloadProgress", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UIDisplayState {
    public static final int $stable = 0;
    private final boolean detailCtasVisible;
    private final int downloadProgress;

    @Nullable
    private final s0.c downloadState;

    public UIDisplayState() {
        this(false, null, 0, 7, null);
    }

    public static /* synthetic */ UIDisplayState copy$default(UIDisplayState uIDisplayState, boolean z, s0.c cVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = uIDisplayState.detailCtasVisible;
        }
        if ((i2 & 2) != 0) {
            cVar = uIDisplayState.downloadState;
        }
        if ((i2 & 4) != 0) {
            i = uIDisplayState.downloadProgress;
        }
        return uIDisplayState.copy(z, cVar, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDetailCtasVisible() {
        return this.detailCtasVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final s0.c getDownloadState() {
        return this.downloadState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    @NotNull
    public final UIDisplayState copy(boolean detailCtasVisible, @Nullable s0.c downloadState, int downloadProgress) {
        return new UIDisplayState(detailCtasVisible, downloadState, downloadProgress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIDisplayState)) {
            return false;
        }
        UIDisplayState uIDisplayState = (UIDisplayState) other;
        return this.detailCtasVisible == uIDisplayState.detailCtasVisible && this.downloadState == uIDisplayState.downloadState && this.downloadProgress == uIDisplayState.downloadProgress;
    }

    public final boolean getDetailCtasVisible() {
        return this.detailCtasVisible;
    }

    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    @Nullable
    public final s0.c getDownloadState() {
        return this.downloadState;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.detailCtasVisible) * 31;
        s0.c cVar = this.downloadState;
        return ((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31) + Integer.hashCode(this.downloadProgress);
    }

    @NotNull
    public String toString() {
        return "UIDisplayState(detailCtasVisible=" + this.detailCtasVisible + ", downloadState=" + this.downloadState + ", downloadProgress=" + this.downloadProgress + ")";
    }

    public UIDisplayState(boolean z, @Nullable s0.c cVar, int i) {
        this.detailCtasVisible = z;
        this.downloadState = cVar;
        this.downloadProgress = i;
    }

    public /* synthetic */ UIDisplayState(boolean z, s0.c cVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? null : cVar, (i2 & 4) != 0 ? 0 : i);
    }
}
