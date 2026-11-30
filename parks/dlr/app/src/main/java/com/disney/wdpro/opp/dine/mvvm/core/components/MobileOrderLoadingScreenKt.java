package com.disney.wdpro.opp.dine.mvvm.core.components;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.a6;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.components.MobileOrderLoadingScreenKt;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import e3.a;
import f0.l;
import g3.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "colorBackground", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderLoadingScreen-Iv8Zu3U", "(JLn1/m;II)V", "MobileOrderLoadingScreen", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLoadingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLoadingScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/MobileOrderLoadingScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:56\n87#3,6:62\n94#3:99\n80#4,6:68\n87#4,3:83\n90#4,2:92\n94#4:98\n391#5,9:74\n400#5:94\n401#5,2:96\n4360#6,6:86\n113#7:95\n*S KotlinDebug\n*F\n+ 1 MobileOrderLoadingScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/MobileOrderLoadingScreenKt\n*L\n36#1:50,6\n35#1:56,6\n30#1:62,6\n30#1:99\n30#1:68,6\n30#1:83,3\n30#1:92,2\n30#1:98\n30#1:74,9\n30#1:94\n30#1:96,2\n30#1:86,6\n45#1:95\n*E\n"})
public final class MobileOrderLoadingScreenKt {
    /* JADX INFO: renamed from: MobileOrderLoadingScreen-Iv8Zu3U, reason: not valid java name */
    public static final void m88MobileOrderLoadingScreenIv8Zu3U(long j, @Nullable m mVar, final int i, final int i2) {
        long j2;
        int i3;
        final long loaderScreenBackground;
        m mVarA = mVar.A(1780356642);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            j2 = j;
        } else if ((i & 6) == 0) {
            j2 = j;
            i3 = (mVarA.x(j2) ? 4 : 2) | i;
        } else {
            j2 = j;
            i3 = i;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            loaderScreenBackground = i4 != 0 ? ThemeKt.getLoaderScreenBackground() : j2;
            if (w.P()) {
                w.Y(1780356642, i3, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.MobileOrderLoadingScreen (MobileOrderLoadingScreen.kt:28)");
            }
            e eVarD = h.d(e.a, loaderScreenBackground, (x1) null, 2, (Object) null);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: a30.e
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            e eVarD2 = i3.d(i3.h(z.f(eVarD, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objN2, 28, (Object) null), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.e(), b2.e.a.g(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarD2);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            a6.e((e) null, a.a(R.color.blue_push_notification_popup, mVarA, 0), x3.h.h(3), 0L, 0, mVarA, 384, 25);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            loaderScreenBackground = j2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a30.f
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLoadingScreenKt.MobileOrderLoadingScreen_Iv8Zu3U$lambda$3(loaderScreenBackground, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLoadingScreen_Iv8Zu3U$lambda$3(long j, int i, int i2, m mVar, int i3) {
        m88MobileOrderLoadingScreenIv8Zu3U(j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
