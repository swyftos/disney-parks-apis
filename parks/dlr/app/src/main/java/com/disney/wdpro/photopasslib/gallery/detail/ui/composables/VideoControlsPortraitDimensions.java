package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsDimensions;", "<init>", "()V", "Lx3/h;", "trackHeight", "F", "getTrackHeight-D9Ej5fM", "()F", "trackCornerRadius", "getTrackCornerRadius-D9Ej5fM", "timeLabelMinWidth", "getTimeLabelMinWidth-D9Ej5fM", "labelPadding", "getLabelPadding-D9Ej5fM", "progressMargin", "getProgressMargin-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoControls.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,216:1\n113#2:217\n113#2:218\n113#2:219\n113#2:220\n113#2:221\n*S KotlinDebug\n*F\n+ 1 VideoControls.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsPortraitDimensions\n*L\n168#1:217\n169#1:218\n170#1:219\n171#1:220\n172#1:221\n*E\n"})
final class VideoControlsPortraitDimensions implements VideoControlsDimensions {
    private final float trackHeight = x3.h.h(4);
    private final float trackCornerRadius = x3.h.h(5);
    private final float timeLabelMinWidth = x3.h.h(30);
    private final float labelPadding = x3.h.h(12);
    private final float progressMargin = x3.h.h(6);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsDimensions
    /* JADX INFO: renamed from: getLabelPadding-D9Ej5fM, reason: from getter */
    public float getLabelPadding() {
        return this.labelPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsDimensions
    /* JADX INFO: renamed from: getProgressMargin-D9Ej5fM, reason: from getter */
    public float getProgressMargin() {
        return this.progressMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsDimensions
    /* JADX INFO: renamed from: getTimeLabelMinWidth-D9Ej5fM, reason: from getter */
    public float getTimeLabelMinWidth() {
        return this.timeLabelMinWidth;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsDimensions
    /* JADX INFO: renamed from: getTrackCornerRadius-D9Ej5fM, reason: from getter */
    public float getTrackCornerRadius() {
        return this.trackCornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsDimensions
    /* JADX INFO: renamed from: getTrackHeight-D9Ej5fM, reason: from getter */
    public float getTrackHeight() {
        return this.trackHeight;
    }
}
