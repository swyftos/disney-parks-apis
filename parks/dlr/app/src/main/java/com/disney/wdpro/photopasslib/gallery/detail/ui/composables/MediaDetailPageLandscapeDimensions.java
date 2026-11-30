package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageLandscapeDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageDimensions;", "<init>", "()V", "Lx3/h;", "videoControlsWidth", "F", "getVideoControlsWidth-D9Ej5fM", "()F", "videoControlsOverlap", "getVideoControlsOverlap-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaDetailPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageLandscapeDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,330:1\n113#2:331\n113#2:332\n*S KotlinDebug\n*F\n+ 1 MediaDetailPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaDetailPageLandscapeDimensions\n*L\n263#1:331\n264#1:332\n*E\n"})
final class MediaDetailPageLandscapeDimensions implements MediaDetailPageDimensions {
    private final float videoControlsWidth = x3.h.h(582);
    private final float videoControlsOverlap = x3.h.h(-15);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getButtonsContainerHeight-D9Ej5fM */
    public /* bridge */ float mo285getButtonsContainerHeightD9Ej5fM() {
        return super.mo285getButtonsContainerHeightD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getChromeMargin-D9Ej5fM */
    public /* bridge */ float mo286getChromeMarginD9Ej5fM() {
        return super.mo286getChromeMarginD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getDownloadProgressBottomPadding-D9Ej5fM */
    public /* bridge */ float mo287getDownloadProgressBottomPaddingD9Ej5fM() {
        return super.mo287getDownloadProgressBottomPaddingD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getDownloadProgressContainerHeight-D9Ej5fM */
    public /* bridge */ float mo288getDownloadProgressContainerHeightD9Ej5fM() {
        return super.mo288getDownloadProgressContainerHeightD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getDownloadProgressContainerWidth-D9Ej5fM */
    public /* bridge */ float mo289getDownloadProgressContainerWidthD9Ej5fM() {
        return super.mo289getDownloadProgressContainerWidthD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getToastWidth-D9Ej5fM */
    public /* bridge */ float mo290getToastWidthD9Ej5fM() {
        return super.mo290getToastWidthD9Ej5fM();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getVideoControlsOverlap-D9Ej5fM, reason: from getter */
    public float getVideoControlsOverlap() {
        return this.videoControlsOverlap;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaDetailPageDimensions
    /* JADX INFO: renamed from: getVideoControlsWidth-D9Ej5fM, reason: from getter */
    public float getVideoControlsWidth() {
        return this.videoControlsWidth;
    }
}
