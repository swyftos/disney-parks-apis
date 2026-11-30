package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastDimensions;", "<init>", "()V", "Lx3/h;", "cornerRadius", "F", "getCornerRadius-D9Ej5fM", "()F", "borderWidth", "getBorderWidth-D9Ej5fM", "checkmarkSize", "getCheckmarkSize-D9Ej5fM", "contentPadding", "getContentPadding-D9Ej5fM", "textPadding", "getTextPadding-D9Ej5fM", "dismissIconSize", "getDismissIconSize-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadCompleteToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadCompleteToast.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,112:1\n113#2:113\n113#2:114\n113#2:115\n113#2:116\n113#2:117\n113#2:118\n*S KotlinDebug\n*F\n+ 1 DownloadCompleteToast.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastPortraitDimensions\n*L\n89#1:113\n90#1:114\n91#1:115\n92#1:116\n93#1:117\n94#1:118\n*E\n"})
final class DownloadCompleteToastPortraitDimensions implements DownloadCompleteToastDimensions {
    private final float cornerRadius = x3.h.h(8);
    private final float borderWidth = x3.h.h(1);
    private final float checkmarkSize = x3.h.h(24);
    private final float contentPadding = x3.h.h(16);
    private final float textPadding = x3.h.h(12);
    private final float dismissIconSize = x3.h.h(10);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getBorderWidth-D9Ej5fM, reason: from getter */
    public float getBorderWidth() {
        return this.borderWidth;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getCheckmarkSize-D9Ej5fM, reason: from getter */
    public float getCheckmarkSize() {
        return this.checkmarkSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getContentPadding-D9Ej5fM, reason: from getter */
    public float getContentPadding() {
        return this.contentPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: from getter */
    public float getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getDismissIconSize-D9Ej5fM, reason: from getter */
    public float getDismissIconSize() {
        return this.dismissIconSize;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastDimensions
    /* JADX INFO: renamed from: getTextPadding-D9Ej5fM, reason: from getter */
    public float getTextPadding() {
        return this.textPadding;
    }
}
