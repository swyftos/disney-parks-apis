package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressDimensions;", "<init>", "()V", "Lx3/h;", "cancelIconSize", "F", "getCancelIconSize-D9Ej5fM", "()F", "percentBottomPadding", "getPercentBottomPadding-D9Ej5fM", "cancelStartPadding", "getCancelStartPadding-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadProgress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadProgress.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,136:1\n113#2:137\n113#2:138\n113#2:139\n*S KotlinDebug\n*F\n+ 1 DownloadProgress.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressPortraitDimensions\n*L\n95#1:137\n96#1:138\n97#1:139\n*E\n"})
final class DownloadProgressPortraitDimensions implements DownloadProgressDimensions {
    private final float cancelIconSize = x3.h.h(24);
    private final float percentBottomPadding = x3.h.h(8);
    private final float cancelStartPadding = x3.h.h(12);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressDimensions
    /* JADX INFO: renamed from: getCancelIconSize-D9Ej5fM, reason: from getter */
    public float getCancelIconSize() {
        return this.cancelIconSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressDimensions
    /* JADX INFO: renamed from: getCancelStartPadding-D9Ej5fM, reason: from getter */
    public float getCancelStartPadding() {
        return this.cancelStartPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressDimensions
    /* JADX INFO: renamed from: getPercentBottomPadding-D9Ej5fM, reason: from getter */
    public float getPercentBottomPadding() {
        return this.percentBottomPadding;
    }
}
