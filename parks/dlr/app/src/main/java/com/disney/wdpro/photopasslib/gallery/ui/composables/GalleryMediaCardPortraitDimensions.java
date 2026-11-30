package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardDimensions;", "<init>", "()V", "Lx3/h;", "cornerRadius", "F", "getCornerRadius-D9Ej5fM", "()F", "elevation", "getElevation-D9Ej5fM", "badgeSize", "getBadgeSize-D9Ej5fM", "badgeMargin", "getBadgeMargin-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryMediaCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryMediaCard.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,249:1\n113#2:250\n113#2:251\n113#2:252\n113#2:253\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryMediaCard.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardPortraitDimensions\n*L\n122#1:250\n123#1:251\n124#1:252\n125#1:253\n*E\n"})
final class GalleryMediaCardPortraitDimensions implements GalleryMediaCardDimensions {
    private final float cornerRadius = x3.h.h(8);
    private final float elevation = x3.h.h(4);
    private final float badgeSize = x3.h.h(16);
    private final float badgeMargin = x3.h.h(6);

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryMediaCardDimensions
    /* JADX INFO: renamed from: getBadgeMargin-D9Ej5fM, reason: from getter */
    public float getBadgeMargin() {
        return this.badgeMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryMediaCardDimensions
    /* JADX INFO: renamed from: getBadgeSize-D9Ej5fM, reason: from getter */
    public float getBadgeSize() {
        return this.badgeSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryMediaCardDimensions
    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: from getter */
    public float getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryMediaCardDimensions
    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: from getter */
    public float getElevation() {
        return this.elevation;
    }
}
