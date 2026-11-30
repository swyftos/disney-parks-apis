package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowDimensions;", "<init>", "()V", "Lx3/h;", "pillCornerRadius", "F", "getPillCornerRadius-D9Ej5fM", "()F", "outerPadding", "getOuterPadding-D9Ej5fM", "mediumSpacing", "getMediumSpacing-D9Ej5fM", "smallSpacing", "getSmallSpacing-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCtaButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CtaButtonRow.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,276:1\n113#2:277\n113#2:278\n113#2:279\n113#2:280\n*S KotlinDebug\n*F\n+ 1 CtaButtonRow.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowPortraitDimensions\n*L\n222#1:277\n223#1:278\n224#1:279\n225#1:280\n*E\n"})
final class CtaButtonRowPortraitDimensions implements CtaButtonRowDimensions {
    private final float pillCornerRadius = x3.h.h(22);
    private final float outerPadding = x3.h.h(20);
    private final float mediumSpacing = x3.h.h(12);
    private final float smallSpacing = x3.h.h(8);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowDimensions
    /* JADX INFO: renamed from: getMediumSpacing-D9Ej5fM, reason: from getter */
    public float getMediumSpacing() {
        return this.mediumSpacing;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowDimensions
    /* JADX INFO: renamed from: getOuterPadding-D9Ej5fM, reason: from getter */
    public float getOuterPadding() {
        return this.outerPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowDimensions
    /* JADX INFO: renamed from: getPillCornerRadius-D9Ej5fM, reason: from getter */
    public float getPillCornerRadius() {
        return this.pillCornerRadius;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowDimensions
    /* JADX INFO: renamed from: getSmallSpacing-D9Ej5fM, reason: from getter */
    public float getSmallSpacing() {
        return this.smallSpacing;
    }
}
