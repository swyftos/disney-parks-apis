package xj0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import g1.c7;
import g1.g7;
import g1.k7;
import g1.u7;
import i2.C0108v;
import k1.PermissionGateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class t {
    public static final t a = new t();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-1252350912, false, new Function2() { // from class: xj0.p
        public final Object invoke(Object obj, Object obj2) {
            return t.j((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = s1.v.c(540745114, false, new Function2() { // from class: xj0.q
        public final Object invoke(Object obj, Object obj2) {
            return t.i((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<PermissionGateScope, Composer, Integer, Unit> d = s1.v.c(-499860488, false, new Function3() { // from class: xj0.r
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return t.k((PermissionGateScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> e = s1.v.c(286866793, false, new Function2() { // from class: xj0.s
        public final Object invoke(Object obj, Object obj2) {
            return t.h((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(286866793, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$286866793.<anonymous> (AttachmentBottomActionBar.kt:89)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).G(composer, 0), b3.h.a(kj0.h.v0, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getCtaButtons(), pk0.k.k(u7Var, composer, i2).G(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(540745114, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$540745114.<anonymous> (AttachmentBottomActionBar.kt:75)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).l(composer, 0), b3.h.a(kj0.h.t0, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getCtaButtons(), pk0.k.k(u7Var, composer, i2).l(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1252350912, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$-1252350912.<anonymous> (AttachmentBottomActionBar.kt:54)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).x(composer, 0), b3.h.a(kj0.h.u0, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getCtaButtons(), pk0.k.k(u7Var, composer, i2).x(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(PermissionGateScope permissionGateScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(permissionGateScope, "$this$SaveFileButton");
        if ((i & 6) == 0) {
            i |= composer.changed(permissionGateScope) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-499860488, i, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.ComposableSingletons$AttachmentBottomActionBarKt.lambda$-499860488.<anonymous> (AttachmentBottomActionBar.kt:74)");
            }
            g7.c(permissionGateScope.a(), (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, c, composer, 1572864, 62);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> e() {
        return b;
    }

    public final Function3<PermissionGateScope, Composer, Integer, Unit> f() {
        return d;
    }

    public final Function2<Composer, Integer, Unit> g() {
        return e;
    }
}
