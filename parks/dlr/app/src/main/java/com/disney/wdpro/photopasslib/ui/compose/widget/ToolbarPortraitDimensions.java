package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/ToolbarPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassToolbarDimensions;", "<init>", "()V", "Lx3/h;", "height", "F", "getHeight-D9Ej5fM", "()F", "horizontalPadding", "getHorizontalPadding-D9Ej5fM", "iconSize", "getIconSize-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ToolbarPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,165:1\n113#2:166\n113#2:167\n113#2:168\n*S KotlinDebug\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ToolbarPortraitDimensions\n*L\n107#1:166\n108#1:167\n109#1:168\n*E\n"})
final class ToolbarPortraitDimensions implements PhotoPassToolbarDimensions {
    private final float height = x3.h.h(56);
    private final float horizontalPadding = x3.h.h(16);
    private final float iconSize = x3.h.h(30);

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarDimensions
    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: from getter */
    public float getHeight() {
        return this.height;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarDimensions
    /* JADX INFO: renamed from: getHorizontalPadding-D9Ej5fM, reason: from getter */
    public float getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @Override // com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarDimensions
    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: from getter */
    public float getIconSize() {
        return this.iconSize;
    }
}
