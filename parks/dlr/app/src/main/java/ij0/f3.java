package ij0;

import i1.jg;
import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0120v;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lyi0/e$a;", "networkIndicatorState", "", "isWithinBusinessHours", "", "i", "(Lyi0/e$a;ZLn1/m;I)V", "networkConnectivityStatus", "f", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceUnavailableBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceUnavailableBanner.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ServiceUnavailableBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,157:1\n1282#2,6:158\n1282#2,6:164\n99#3,6:170\n106#3:206\n80#4,6:176\n87#4,3:191\n90#4,2:200\n94#4:205\n391#5,9:182\n400#5,3:202\n4360#6,6:194\n*S KotlinDebug\n*F\n+ 1 ServiceUnavailableBanner.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ServiceUnavailableBannerKt\n*L\n46#1:158,6\n100#1:164,6\n93#1:170,6\n93#1:206\n93#1:176,6\n93#1:191,3\n93#1:200,2\n93#1:205\n93#1:182,9\n93#1:202,3\n93#1:194,6\n*E\n"})
public final class f3 {
    private static final void f(final yi0.e.a aVar, final boolean z, n1.m mVar, final int i) {
        int i2;
        BannerResources bannerResources;
        n1.m mVarA = mVar.A(-1582599636);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1582599636, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.Banner (ServiceUnavailableBanner.kt:64)");
            }
            if (aVar == yi0.e.a.Connected) {
                mVarA.s(-459819758);
                String strA = e3.h.a(ui0.h.F0, mVarA, 0);
                z7 z7Var = z7.a;
                int i3 = z7.b;
                bannerResources = new BannerResources(strA, zj0.k.j(z7Var, mVarA, i3).getCommon().getSuccess(), zj0.k.k(z7Var, mVarA, i3).e(mVarA, 0), null);
                mVarA.q();
            } else if (aVar == yi0.e.a.Disconnected) {
                mVarA.s(-459809285);
                String strA2 = e3.h.a(ui0.h.G0, mVarA, 0);
                z7 z7Var2 = z7.a;
                int i4 = z7.b;
                bannerResources = new BannerResources(strA2, zj0.k.j(z7Var2, mVarA, i4).getChatFeed().getBannerBackground(), zj0.k.k(z7Var2, mVarA, i4).e(mVarA, 0), null);
                mVarA.q();
            } else if (z) {
                mVarA.s(-1368643663);
                mVarA.q();
                bannerResources = null;
            } else {
                mVarA.s(-459799847);
                String strA3 = e3.h.a(ui0.h.h, mVarA, 0);
                z7 z7Var3 = z7.a;
                int i5 = z7.b;
                bannerResources = new BannerResources(strA3, zj0.k.j(z7Var3, mVarA, i5).getChatFeed().getBannerBackground(), zj0.k.k(z7Var3, mVarA, i5).d(mVarA, 0), null);
                mVarA.q();
            }
            if (bannerResources == null) {
                mVarA.s(-1368578036);
            } else {
                mVarA.s(-1368578035);
                b2.e.c cVarI = b2.e.a.i();
                androidx.compose.foundation.layout.j.f fVarE = androidx.compose.foundation.layout.j.a.e();
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.h(aVar2, 0.0f, 1, (Object) null), bannerResources.getBackGroundColor(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: ij0.d3
                        public final Object invoke(Object obj) {
                            return f3.g((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVarD, true, (Function1) objN);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(fVarE, cVarI, mVarA, 54);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarB, aVar3.e());
                z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                l2.d icon = bannerResources.getIcon();
                z7 z7Var4 = z7.a;
                int i6 = z7.b;
                long jB = C0120v.b(zj0.k.j(z7Var4, mVarA, i6).getChatFeed().getBannerText(), bannerResources.getIcon());
                androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.i3.r(aVar2, zj0.a.b.a.c());
                zj0.a.c cVar = zj0.a.c.a;
                p7.d(icon, (String) null, androidx.compose.foundation.layout.p2.r(eVarR, cVar.a(), 0.0f, 0.0f, 0.0f, 14, (Object) null), jB, mVarA, 432, 0);
                jg.j(bannerResources.getText(), androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.E(aVar2, (b2.e.b) null, false, 3, (Object) null), cVar.a()), zj0.k.j(z7Var4, mVarA, i6).getChatFeed().getBannerText(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, z7Var4.e(mVarA, i6).e(), mVarA, 48, 0, 130040);
                mVarA = mVarA;
                mVarA.i();
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.e3
                public final Object invoke(Object obj, Object obj2) {
                    return f3.h(aVar, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(yi0.e.a aVar, boolean z, int i, n1.m mVar, int i2) {
        f(aVar, z, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull final yi0.e.a aVar, final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(aVar, "networkIndicatorState");
        n1.m mVarA = mVar.A(899204903);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(aVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(899204903, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ServiceUnavailableBanner (ServiceUnavailableBanner.kt:41)");
            }
            boolean z2 = (z && aVar == yi0.e.a.None) ? false : true;
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: ij0.a3
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(f3.j(((Integer) obj).intValue()));
                    }
                };
                mVarA.G(objN);
            }
            z.d.g(z2, (androidx.compose.ui.e) null, androidx.compose.animation.f.D((a0.h0) null, (Function1) objN, 1, (Object) null).c(androidx.compose.animation.f.m((a0.h0) null, b2.e.a.l(), false, (Function1) null, 13, (Object) null)).c(androidx.compose.animation.f.o((a0.h0) null, 0.3f, 1, (Object) null)), androidx.compose.animation.f.I((a0.h0) null, (Function1) null, 3, (Object) null).c(androidx.compose.animation.f.y((a0.h0) null, (b2.e.c) null, false, (Function1) null, 15, (Object) null)).c(androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null)), (String) null, v1.v.e(519457103, true, new Function3() { // from class: ij0.b3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f3.k(aVar, z, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 200064, 18);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.c3
                public final Object invoke(Object obj, Object obj2) {
                    return f3.l(aVar, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(int i) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(yi0.e.a aVar, boolean z, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(519457103, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ServiceUnavailableBanner.<anonymous> (ServiceUnavailableBanner.kt:56)");
        }
        f(aVar, z, mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(yi0.e.a aVar, boolean z, int i, n1.m mVar, int i2) {
        i(aVar, z, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
