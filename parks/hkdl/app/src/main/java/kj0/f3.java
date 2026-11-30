package kj0;

import androidx.compose.animation.f;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import b3.h;
import d3.f0;
import d3.u;
import g1.af;
import g1.k7;
import g1.u7;
import i2.C0108v;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import oj0.e;
import pk0.a;
import pk0.k;
import r3.j;
import s1.v;
import u2.d0;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Loj0/e$a;", "networkIndicatorState", "", "isWithinBusinessHours", "", "i", "(Loj0/e$a;ZLandroidx/compose/runtime/Composer;I)V", "networkConnectivityStatus", "f", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceUnavailableBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceUnavailableBanner.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ServiceUnavailableBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,157:1\n1282#2,6:158\n1282#2,6:164\n99#3,6:170\n106#3:206\n80#4,6:176\n87#4,3:191\n90#4,2:200\n94#4:205\n391#5,9:182\n400#5,3:202\n4360#6,6:194\n*S KotlinDebug\n*F\n+ 1 ServiceUnavailableBanner.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ServiceUnavailableBannerKt\n*L\n46#1:158,6\n100#1:164,6\n93#1:170,6\n93#1:206\n93#1:176,6\n93#1:191,3\n93#1:200,2\n93#1:205\n93#1:182,9\n93#1:202,3\n93#1:194,6\n*E\n"})
public final class f3 {
    private static final void f(final e.a aVar, final boolean z, Composer composer, final int i) {
        int i2;
        BannerResources bannerResources;
        Composer composerD = composer.D(-1582599636);
        if ((i & 6) == 0) {
            i2 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1582599636, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.Banner (ServiceUnavailableBanner.kt:64)");
            }
            if (aVar == e.a.Connected) {
                composerD.v(-459819758);
                String strA = h.a(h.F0, composerD, 0);
                u7 u7Var = u7.a;
                int i3 = u7.b;
                bannerResources = new BannerResources(strA, k.j(u7Var, composerD, i3).getCommon().getSuccess(), k.k(u7Var, composerD, i3).e(composerD, 0), null);
                composerD.t();
            } else if (aVar == e.a.Disconnected) {
                composerD.v(-459809285);
                String strA2 = h.a(h.G0, composerD, 0);
                u7 u7Var2 = u7.a;
                int i4 = u7.b;
                bannerResources = new BannerResources(strA2, k.j(u7Var2, composerD, i4).getChatFeed().getBannerBackground(), k.k(u7Var2, composerD, i4).e(composerD, 0), null);
                composerD.t();
            } else if (z) {
                composerD.v(-1368643663);
                composerD.t();
                bannerResources = null;
            } else {
                composerD.v(-459799847);
                String strA3 = h.a(h.h, composerD, 0);
                u7 u7Var3 = u7.a;
                int i5 = u7.b;
                bannerResources = new BannerResources(strA3, k.j(u7Var3, composerD, i5).getChatFeed().getBannerBackground(), k.k(u7Var3, composerD, i5).d(composerD, 0), null);
                composerD.t();
            }
            if (bannerResources == null) {
                composerD.v(-1368578036);
            } else {
                composerD.v(-1368578035);
                y1.e.c cVarI = y1.e.a.i();
                i.f fVarE = i.a.e();
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(g3.h(aVar2, 0.0f, 1, (Object) null), bannerResources.getBackGroundColor(), (x1) null, 2, (Object) null);
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: yj0.d3
                        public final Object invoke(Object obj) {
                            return f3.g((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE = u.e(modifierD, true, (Function1) objO);
                d0 d0VarB = b3.b(fVarE, cVarI, composerD, 54);
                int iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierE);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                Function2 function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar3.f());
                androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
                i2.d icon = bannerResources.getIcon();
                u7 u7Var4 = u7.a;
                int i6 = u7.b;
                long jB = C0108v.b(k.j(u7Var4, composerD, i6).getChatFeed().getBannerText(), bannerResources.getIcon());
                Modifier modifierR = g3.r(aVar2, a.b.a.c());
                a.c cVar = a.c.a;
                k7.d(icon, (String) null, o2.r(modifierR, cVar.a(), 0.0f, 0.0f, 0.0f, 14, (Object) null), jB, composerD, 432, 0);
                af.g(bannerResources.getText(), o2.n(g3.E(aVar2, (y1.e.b) null, false, 3, (Object) null), cVar.a()), k.j(u7Var4, composerD, i6).getChatFeed().getBannerText(), (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (r3.k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, u7Var4.e(composerD, i6).c(), composerD, 48, 0, 130040);
                composerD = composerD;
                composerD.l();
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.e3
                public final Object invoke(Object obj, Object obj2) {
                    return f3.h(aVar, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e.a aVar, boolean z, int i, Composer composer, int i2) {
        f(aVar, z, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void i(final e.a aVar, final boolean z, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(aVar, "networkIndicatorState");
        Composer composerD = composer.D(899204903);
        if ((i & 6) == 0) {
            i2 = (composerD.z(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(899204903, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ServiceUnavailableBanner (ServiceUnavailableBanner.kt:41)");
            }
            boolean z2 = (z && aVar == e.a.None) ? false : true;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: yj0.a3
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(f3.j(((Integer) obj).intValue()));
                    }
                };
                composerD.I(objO);
            }
            y.d.g(z2, (Modifier) null, f.D((h0) null, (Function1) objO, 1, (Object) null).c(f.m((h0) null, y1.e.a.l(), false, (Function1) null, 13, (Object) null)).c(f.o((h0) null, 0.3f, 1, (Object) null)), f.I((h0) null, (Function1) null, 3, (Object) null).c(f.y((h0) null, (y1.e.c) null, false, (Function1) null, 15, (Object) null)).c(f.q((h0) null, 0.0f, 3, (Object) null)), (String) null, v.e(519457103, true, new Function3() { // from class: yj0.b3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f3.k(aVar, z, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 200064, 18);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.c3
                public final Object invoke(Object obj, Object obj2) {
                    return f3.l(aVar, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(int i) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(e.a aVar, boolean z, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(519457103, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ServiceUnavailableBanner.<anonymous> (ServiceUnavailableBanner.kt:56)");
        }
        f(aVar, z, composer, 0);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(e.a aVar, boolean z, int i, Composer composer, int i2) {
        i(aVar, z, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
