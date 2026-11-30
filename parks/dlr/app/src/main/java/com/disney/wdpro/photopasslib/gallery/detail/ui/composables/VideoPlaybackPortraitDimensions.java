package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackDimensions;", "<init>", "()V", "Lx3/h;", "playButtonSize", "F", "getPlayButtonSize-D9Ej5fM", "()F", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlayback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayback.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,177:1\n113#2:178\n*S KotlinDebug\n*F\n+ 1 VideoPlayback.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackPortraitDimensions\n*L\n120#1:178\n*E\n"})
final class VideoPlaybackPortraitDimensions implements VideoPlaybackDimensions {
    private final float playButtonSize = x3.h.h(64);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlaybackDimensions
    /* JADX INFO: renamed from: getPlayButtonSize-D9Ej5fM, reason: from getter */
    public float getPlayButtonSize() {
        return this.playButtonSize;
    }
}
