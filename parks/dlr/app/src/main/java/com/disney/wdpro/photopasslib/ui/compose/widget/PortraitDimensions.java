package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/PortraitDimensions;", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassPtrHeaderDimensions;", "<init>", "()V", "Lx3/h;", "spinnerSize", "F", "getSpinnerSize-D9Ej5fM", "()F", "startMargin", "getStartMargin-D9Ej5fM", "verticalPadding", "getVerticalPadding-D9Ej5fM", "textMarginStart", "getTextMarginStart-D9Ej5fM", "Lx3/v;", "textSize", "J", "getTextSize-XSAIIZE", "()J", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassPullToRefreshLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassPullToRefreshLayout.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,205:1\n113#2:206\n113#2:207\n113#2:208\n113#2:209\n*S KotlinDebug\n*F\n+ 1 PhotoPassPullToRefreshLayout.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PortraitDimensions\n*L\n157#1:206\n158#1:207\n159#1:208\n160#1:209\n*E\n"})
final class PortraitDimensions implements PhotoPassPtrHeaderDimensions {
    private final float textMarginStart;
    private final float verticalPadding;
    private final float spinnerSize = x3.h.h(24);
    private final float startMargin = x3.h.h(40);
    private final long textSize = x3.w.i(14);

    public PortraitDimensions() {
        float f = 16;
        this.verticalPadding = x3.h.h(f);
        this.textMarginStart = x3.h.h(f);
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderDimensions
    /* JADX INFO: renamed from: getSpinnerSize-D9Ej5fM, reason: from getter */
    public float getSpinnerSize() {
        return this.spinnerSize;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderDimensions
    /* JADX INFO: renamed from: getStartMargin-D9Ej5fM, reason: from getter */
    public float getStartMargin() {
        return this.startMargin;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderDimensions
    /* JADX INFO: renamed from: getTextMarginStart-D9Ej5fM, reason: from getter */
    public float getTextMarginStart() {
        return this.textMarginStart;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderDimensions
    /* JADX INFO: renamed from: getTextSize-XSAIIZE, reason: from getter */
    public long getTextSize() {
        return this.textSize;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderDimensions
    /* JADX INFO: renamed from: getVerticalPadding-D9Ej5fM, reason: from getter */
    public float getVerticalPadding() {
        return this.verticalPadding;
    }
}
