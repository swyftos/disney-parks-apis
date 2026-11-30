package com.disney.wdpro.photopasslib.gallery.ui.menu;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.common.ui.SheetDragHandleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$PhotoPassGalleryMenuKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGalleryMenuKt INSTANCE = new ComposableSingletons$PhotoPassGalleryMenuKt();

    /* JADX INFO: renamed from: lambda$-649784151, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f36lambda$649784151 = v.c(-649784151, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryMenuKt.lambda__649784151$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__649784151$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-649784151, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.ComposableSingletons$PhotoPassGalleryMenuKt.lambda$-649784151.<anonymous> (PhotoPassGalleryMenu.kt:81)");
            }
            SheetDragHandleKt.m47SheetDragHandle73KfpEQ(p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, e3.e.a(R.dimen.pp_gallery_overflow_menu_drag_handle_padding, mVar, 0), 0.0f, 0.0f, 13, (Object) null), e3.e.a(R.dimen.pp_draggable_icon_width, mVar, 0), e3.e.a(R.dimen.pp_draggable_icon_height, mVar, 0), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-649784151$photopass_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m396getLambda$649784151$photopass_release() {
        return f36lambda$649784151;
    }
}
