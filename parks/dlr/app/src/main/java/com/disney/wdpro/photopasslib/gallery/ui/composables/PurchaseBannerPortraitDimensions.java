package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/PurchaseBannerPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassPurchaseBannerDimensions;", "<init>", "()V", "Lx3/h;", "cornerRadius", "F", "getCornerRadius-D9Ej5fM", "()F", "borderWidth", "getBorderWidth-D9Ej5fM", "paddingVertical", "getPaddingVertical-D9Ej5fM", "iconContainerSize", "getIconContainerSize-D9Ej5fM", "iconContainerRadius", "getIconContainerRadius-D9Ej5fM", "iconSize", "getIconSize-D9Ej5fM", "iconMarginStart", "getIconMarginStart-D9Ej5fM", "textMarginStart", "getTextMarginStart-D9Ej5fM", "arrowSize", "getArrowSize-D9Ej5fM", "arrowEndPadding", "getArrowEndPadding-D9Ej5fM", "Lx3/v;", "headerSize", "J", "getHeaderSize-XSAIIZE", "()J", "descriptionSize", "getDescriptionSize-XSAIIZE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassPurchaseBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PurchaseBannerPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,201:1\n113#2:202\n113#2:203\n113#2:204\n113#2:205\n113#2:206\n113#2:207\n113#2:208\n113#2:209\n113#2:210\n113#2:211\n*S KotlinDebug\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PurchaseBannerPortraitDimensions\n*L\n148#1:202\n149#1:203\n150#1:204\n151#1:205\n152#1:206\n153#1:207\n154#1:208\n155#1:209\n156#1:210\n157#1:211\n*E\n"})
final class PurchaseBannerPortraitDimensions implements PhotoPassPurchaseBannerDimensions {
    private final float arrowEndPadding;
    private final float arrowSize;
    private final float cornerRadius;
    private final float iconMarginStart;
    private final float paddingVertical;
    private final float textMarginStart;
    private final float borderWidth = x3.h.h(1);
    private final float iconContainerSize = x3.h.h(40);
    private final float iconContainerRadius = x3.h.h(8);
    private final float iconSize = x3.h.h(24);
    private final long headerSize = x3.w.i(16);
    private final long descriptionSize = x3.w.i(14);

    public PurchaseBannerPortraitDimensions() {
        float f = 16;
        this.cornerRadius = x3.h.h(f);
        float f2 = 12;
        this.paddingVertical = x3.h.h(f2);
        this.iconMarginStart = x3.h.h(f);
        this.textMarginStart = x3.h.h(f2);
        this.arrowSize = x3.h.h(f);
        this.arrowEndPadding = x3.h.h(f);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getArrowEndPadding-D9Ej5fM, reason: from getter */
    public float getArrowEndPadding() {
        return this.arrowEndPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getArrowSize-D9Ej5fM, reason: from getter */
    public float getArrowSize() {
        return this.arrowSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getBorderWidth-D9Ej5fM, reason: from getter */
    public float getBorderWidth() {
        return this.borderWidth;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: from getter */
    public float getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getDescriptionSize-XSAIIZE, reason: from getter */
    public long getDescriptionSize() {
        return this.descriptionSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getHeaderSize-XSAIIZE, reason: from getter */
    public long getHeaderSize() {
        return this.headerSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getIconContainerRadius-D9Ej5fM, reason: from getter */
    public float getIconContainerRadius() {
        return this.iconContainerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getIconContainerSize-D9Ej5fM, reason: from getter */
    public float getIconContainerSize() {
        return this.iconContainerSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getIconMarginStart-D9Ej5fM, reason: from getter */
    public float getIconMarginStart() {
        return this.iconMarginStart;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: from getter */
    public float getIconSize() {
        return this.iconSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getPaddingVertical-D9Ej5fM, reason: from getter */
    public float getPaddingVertical() {
        return this.paddingVertical;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDimensions
    /* JADX INFO: renamed from: getTextMarginStart-D9Ej5fM, reason: from getter */
    public float getTextMarginStart() {
        return this.textMarginStart;
    }
}
