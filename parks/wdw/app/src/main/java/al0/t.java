package al0;

import androidx.compose.ui.graphics.x1;
import i1.h7;
import i1.l7;
import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import l2.C0077v;
import org.jetbrains.annotations.NotNull;
import p000qk0.PermissionGateScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class t {

    @NotNull
    public static final t a = new t();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(-1252350912, false, new Function2() { // from class: al0.p
        public final Object invoke(Object obj, Object obj2) {
            return t.j((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> c = v1.v.c(540745114, false, new Function2() { // from class: al0.q
        public final Object invoke(Object obj, Object obj2) {
            return t.i((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function3<PermissionGateScope, n1.m, Integer, Unit> d = v1.v.c(-499860488, false, new Function3() { // from class: al0.r
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return t.k((PermissionGateScope) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> e = v1.v.c(286866793, false, new Function2() { // from class: al0.s
        public final Object invoke(Object obj, Object obj2) {
            return t.h((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(286866793, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$286866793.<anonymous> (AttachmentBottomActionBar.kt:89)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).G(mVar, 0), e3.h.a(nk0.h.smi_image_viewer_share_photo_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getCommon().getCtaButtons(), sl0.k.k(z7Var, mVar, i2).G(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(540745114, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$540745114.<anonymous> (AttachmentBottomActionBar.kt:75)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).l(mVar, 0), e3.h.a(nk0.h.smi_image_viewer_download_photo_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getCommon().getCtaButtons(), sl0.k.k(z7Var, mVar, i2).l(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1252350912, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$-1252350912.<anonymous> (AttachmentBottomActionBar.kt:54)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).x(mVar, 0), e3.h.a(nk0.h.smi_image_viewer_jump_to_photo_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getCommon().getCtaButtons(), sl0.k.k(z7Var, mVar, i2).x(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(PermissionGateScope permissionGateScope, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(permissionGateScope, "$this$SaveFileButton");
        if ((i & 6) == 0) {
            i |= mVar.changed(permissionGateScope) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-499860488, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$-499860488.<anonymous> (AttachmentBottomActionBar.kt:74)");
            }
            l7.c(permissionGateScope.a(), (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, c, mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> e() {
        return b;
    }

    @NotNull
    public final Function3<PermissionGateScope, n1.m, Integer, Unit> f() {
        return d;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> g() {
        return e;
    }
}
