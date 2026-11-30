package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\bR\u001a\u0010\"\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\bR\u001a\u0010&\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerDimensions;", "<init>", "()V", "Lx3/h;", "cornerRadius", "F", "getCornerRadius-D9Ej5fM", "()F", "innerPaddingVertical", "getInnerPaddingVertical-D9Ej5fM", "innerMarginStart", "getInnerMarginStart-D9Ej5fM", "headerSubheaderSpacing", "getHeaderSubheaderSpacing-D9Ej5fM", "Lx3/v;", "headerTextSize", "J", "getHeaderTextSize-XSAIIZE", "()J", "subheaderTextSize", "getSubheaderTextSize-XSAIIZE", "subheaderLineHeight", "getSubheaderLineHeight-XSAIIZE", "rowLabelTextSize", "getRowLabelTextSize-XSAIIZE", "rowMarginTop", "getRowMarginTop-D9Ej5fM", "rowLabelMarginStart", "getRowLabelMarginStart-D9Ej5fM", "rowEndPadding", "getRowEndPadding-D9Ej5fM", "iconSize", "getIconSize-D9Ej5fM", "dividerHeight", "getDividerHeight-D9Ej5fM", "dividerMargin", "getDividerMargin-D9Ej5fM", "arrowSize", "getArrowSize-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassMissingPhotosBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassMissingPhotosBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,258:1\n113#2:259\n113#2:260\n113#2:261\n113#2:262\n113#2:263\n113#2:264\n113#2:265\n113#2:266\n113#2:267\n113#2:268\n113#2:269\n*S KotlinDebug\n*F\n+ 1 PhotoPassMissingPhotosBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerPortraitDimensions\n*L\n168#1:259\n169#1:260\n170#1:261\n171#1:262\n176#1:263\n177#1:264\n178#1:265\n179#1:266\n180#1:267\n181#1:268\n182#1:269\n*E\n"})
final class MissingPhotosBannerPortraitDimensions implements MissingPhotosBannerDimensions {
    private final float arrowSize;
    private final float cornerRadius;
    private final float dividerMargin;
    private final float innerMarginStart;
    private final float innerPaddingVertical;
    private final float rowEndPadding;
    private final float rowMarginTop;
    private final float headerSubheaderSpacing = x3.h.h(4);
    private final long headerTextSize = x3.w.i(18);
    private final long subheaderTextSize = x3.w.i(14);
    private final long subheaderLineHeight = x3.w.i(21);
    private final long rowLabelTextSize = x3.w.i(16);
    private final float rowLabelMarginStart = x3.h.h(15);
    private final float iconSize = x3.h.h(32);
    private final float dividerHeight = x3.h.h(1);

    public MissingPhotosBannerPortraitDimensions() {
        float f = 16;
        this.cornerRadius = x3.h.h(f);
        float f2 = 20;
        this.innerPaddingVertical = x3.h.h(f2);
        this.innerMarginStart = x3.h.h(f2);
        this.rowMarginTop = x3.h.h(f2);
        this.rowEndPadding = x3.h.h(f);
        this.dividerMargin = x3.h.h(f2);
        this.arrowSize = x3.h.h(f);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getArrowSize-D9Ej5fM, reason: from getter */
    public float getArrowSize() {
        return this.arrowSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: from getter */
    public float getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getDividerHeight-D9Ej5fM, reason: from getter */
    public float getDividerHeight() {
        return this.dividerHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getDividerMargin-D9Ej5fM, reason: from getter */
    public float getDividerMargin() {
        return this.dividerMargin;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getHeaderSubheaderSpacing-D9Ej5fM, reason: from getter */
    public float getHeaderSubheaderSpacing() {
        return this.headerSubheaderSpacing;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getHeaderTextSize-XSAIIZE, reason: from getter */
    public long getHeaderTextSize() {
        return this.headerTextSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: from getter */
    public float getIconSize() {
        return this.iconSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getInnerMarginStart-D9Ej5fM, reason: from getter */
    public float getInnerMarginStart() {
        return this.innerMarginStart;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getInnerPaddingVertical-D9Ej5fM, reason: from getter */
    public float getInnerPaddingVertical() {
        return this.innerPaddingVertical;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getRowEndPadding-D9Ej5fM, reason: from getter */
    public float getRowEndPadding() {
        return this.rowEndPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getRowLabelMarginStart-D9Ej5fM, reason: from getter */
    public float getRowLabelMarginStart() {
        return this.rowLabelMarginStart;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getRowLabelTextSize-XSAIIZE, reason: from getter */
    public long getRowLabelTextSize() {
        return this.rowLabelTextSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getRowMarginTop-D9Ej5fM, reason: from getter */
    public float getRowMarginTop() {
        return this.rowMarginTop;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getSubheaderLineHeight-XSAIIZE, reason: from getter */
    public long getSubheaderLineHeight() {
        return this.subheaderLineHeight;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.composables.MissingPhotosBannerDimensions
    /* JADX INFO: renamed from: getSubheaderTextSize-XSAIIZE, reason: from getter */
    public long getSubheaderTextSize() {
        return this.subheaderTextSize;
    }
}
