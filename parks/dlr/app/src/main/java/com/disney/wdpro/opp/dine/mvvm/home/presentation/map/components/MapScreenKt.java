package com.disney.wdpro.opp.dine.mvvm.home.presentation.map.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.map.components.MapScreenKt;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MapScreen", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/components/MapScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,24:1\n70#2:25\n67#2,9:26\n77#2:66\n80#3,6:35\n87#3,3:50\n90#3,2:59\n94#3:65\n391#4,9:41\n400#4:61\n401#4,2:63\n4360#5,6:53\n113#6:62\n*S KotlinDebug\n*F\n+ 1 MapScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/components/MapScreenKt\n*L\n16#1:25\n16#1:26,9\n16#1:66\n16#1:35,6\n16#1:50,3\n16#1:59,2\n16#1:65\n16#1:41,9\n16#1:61\n16#1:63,2\n16#1:53,6\n21#1:62\n*E\n"})
public final class MapScreenKt {
    public static final void MapScreen(@Nullable m mVar, final int i) {
        m mVar2;
        m mVarA = mVar.A(-1172507389);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1172507389, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.components.MapScreen (MapScreen.kt:14)");
            }
            e.a aVar = e.a;
            e eVarF = i3.f(h.d(aVar, i0.b.b(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarI = q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            mVar2 = mVarA;
            oa.l("Map Screen", p2.n(aVar, x3.h.h(20)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar2, 54, 0, 131068);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e30.a
                public final Object invoke(Object obj, Object obj2) {
                    return MapScreenKt.MapScreen$lambda$1(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapScreen$lambda$1(int i, m mVar, int i2) {
        MapScreen(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
