package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonPortraitDimensions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonDimensions;", "<init>", "()V", "Lx3/h;", "iconSize", "F", "getIconSize-D9Ej5fM", "()F", "iconPadding", "getIconPadding-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCloseButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloseButton.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonPortraitDimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,73:1\n113#2:74\n113#2:75\n*S KotlinDebug\n*F\n+ 1 CloseButton.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonPortraitDimensions\n*L\n52#1:74\n53#1:75\n*E\n"})
final class CloseButtonPortraitDimensions implements CloseButtonDimensions {
    private final float iconSize = x3.h.h(30);
    private final float iconPadding = x3.h.h(5);

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CloseButtonDimensions
    /* JADX INFO: renamed from: getIconPadding-D9Ej5fM, reason: from getter */
    public float getIconPadding() {
        return this.iconPadding;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CloseButtonDimensions
    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: from getter */
    public float getIconSize() {
        return this.iconSize;
    }
}
