package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryDimensions;", "<init>", "()V", "Lx3/h;", "iconSize", "F", "getIconSize-D9Ej5fM", "()F", "iconTopMargin", "getIconTopMargin-D9Ej5fM", "horizontalPadding", "getHorizontalPadding-D9Ej5fM", "headerVerticalPadding", "getHeaderVerticalPadding-D9Ej5fM", "missingPhotosBannerTopMargin", "getMissingPhotosBannerTopMargin-D9Ej5fM", "Lx3/v;", "headerTextSize", "J", "getHeaderTextSize-XSAIIZE", "()J", "bodyTextSize", "getBodyTextSize-XSAIIZE", "bodyLineHeight", "getBodyLineHeight-XSAIIZE", "bodyVerticalPadding", "getBodyVerticalPadding-D9Ej5fM", "purchaseBannerMarginTop", "getPurchaseBannerMarginTop-D9Ej5fM", "purchaseBannerMarginBottom", "getPurchaseBannerMarginBottom-D9Ej5fM", "purchaseBannerMarginHorizontal", "getPurchaseBannerMarginHorizontal-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassEmptyGalleryContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,368:1\n113#2:369\n113#2:370\n113#2:371\n113#2:372\n113#2:373\n113#2:374\n113#2:375\n113#2:376\n113#2:377\n*S KotlinDebug\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryPortraitDimensions\n*L\n243#1:369\n244#1:370\n245#1:371\n246#1:372\n247#1:373\n251#1:374\n252#1:375\n253#1:376\n254#1:377\n*E\n"})
final class EmptyGalleryPortraitDimensions implements EmptyGalleryDimensions {
    private final float headerVerticalPadding;
    private final float horizontalPadding;
    private final float purchaseBannerMarginHorizontal;
    private final float iconSize = x3.h.h(44);
    private final float iconTopMargin = x3.h.h(90);
    private final float missingPhotosBannerTopMargin = x3.h.h(60);
    private final long headerTextSize = x3.w.i(24);
    private final long bodyTextSize = x3.w.i(14);
    private final long bodyLineHeight = x3.w.i(20);
    private final float bodyVerticalPadding = x3.h.h(8);
    private final float purchaseBannerMarginTop = x3.h.h(12);
    private final float purchaseBannerMarginBottom = x3.h.h(32);

    public EmptyGalleryPortraitDimensions() {
        float f = 16;
        this.horizontalPadding = x3.h.h(f);
        this.headerVerticalPadding = x3.h.h(f);
        this.purchaseBannerMarginHorizontal = x3.h.h(f);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getBodyLineHeight-XSAIIZE, reason: from getter */
    public long getBodyLineHeight() {
        return this.bodyLineHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getBodyTextSize-XSAIIZE, reason: from getter */
    public long getBodyTextSize() {
        return this.bodyTextSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getBodyVerticalPadding-D9Ej5fM, reason: from getter */
    public float getBodyVerticalPadding() {
        return this.bodyVerticalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getHeaderTextSize-XSAIIZE, reason: from getter */
    public long getHeaderTextSize() {
        return this.headerTextSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getHeaderVerticalPadding-D9Ej5fM, reason: from getter */
    public float getHeaderVerticalPadding() {
        return this.headerVerticalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getHorizontalPadding-D9Ej5fM, reason: from getter */
    public float getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: from getter */
    public float getIconSize() {
        return this.iconSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getIconTopMargin-D9Ej5fM, reason: from getter */
    public float getIconTopMargin() {
        return this.iconTopMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getMissingPhotosBannerTopMargin-D9Ej5fM, reason: from getter */
    public float getMissingPhotosBannerTopMargin() {
        return this.missingPhotosBannerTopMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getPurchaseBannerMarginBottom-D9Ej5fM, reason: from getter */
    public float getPurchaseBannerMarginBottom() {
        return this.purchaseBannerMarginBottom;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getPurchaseBannerMarginHorizontal-D9Ej5fM, reason: from getter */
    public float getPurchaseBannerMarginHorizontal() {
        return this.purchaseBannerMarginHorizontal;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryDimensions
    /* JADX INFO: renamed from: getPurchaseBannerMarginTop-D9Ej5fM, reason: from getter */
    public float getPurchaseBannerMarginTop() {
        return this.purchaseBannerMarginTop;
    }
}
