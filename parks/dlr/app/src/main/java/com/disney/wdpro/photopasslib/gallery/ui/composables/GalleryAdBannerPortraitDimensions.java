package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerDimensions;", "<init>", "()V", "Lx3/h;", "height", "F", "getHeight-D9Ej5fM", "()F", "bottomMargin", "getBottomMargin-D9Ej5fM", "guidelineMargin", "getGuidelineMargin-D9Ej5fM", "ctaHeight", "getCtaHeight-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryAdBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,442:1\n113#2:443\n113#2:444\n113#2:445\n113#2:446\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerPortraitDimensions\n*L\n256#1:443\n257#1:444\n258#1:445\n259#1:446\n*E\n"})
final class GalleryAdBannerPortraitDimensions implements GalleryAdBannerDimensions {
    private final float height = x3.h.h(160);
    private final float bottomMargin = x3.h.h(16);
    private final float guidelineMargin = x3.h.h(20);
    private final float ctaHeight = x3.h.h(30);

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryAdBannerDimensions
    /* JADX INFO: renamed from: getBottomMargin-D9Ej5fM, reason: from getter */
    public float getBottomMargin() {
        return this.bottomMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryAdBannerDimensions
    /* JADX INFO: renamed from: getCtaHeight-D9Ej5fM, reason: from getter */
    public float getCtaHeight() {
        return this.ctaHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryAdBannerDimensions
    /* JADX INFO: renamed from: getGuidelineMargin-D9Ej5fM, reason: from getter */
    public float getGuidelineMargin() {
        return this.guidelineMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.GalleryAdBannerDimensions
    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: from getter */
    public float getHeight() {
        return this.height;
    }
}
