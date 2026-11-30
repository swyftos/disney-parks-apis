package com.disney.wdpro.fnb.commons.compose.ui.components.tabs;

import androidx.compose.foundation.layout.q;
import c1.b9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomTabs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/ComposableSingletons$CustomTabsKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,115:1\n70#2:116\n66#2,10:117\n77#2:157\n80#3,6:127\n87#3,3:142\n90#3,2:151\n94#3:156\n391#4,9:133\n400#4,3:153\n4360#5,6:145\n*S KotlinDebug\n*F\n+ 1 CustomTabs.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/ComposableSingletons$CustomTabsKt\n*L\n57#1:116\n57#1:117,10\n57#1:157\n57#1:127,6\n57#1:142,3\n57#1:151,2\n57#1:156\n57#1:133,9\n57#1:153,3\n57#1:145,6\n*E\n"})
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    private static Function3<List<b9>, m, Integer, Unit> lambda$899650462 = v.c(899650462, false, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.tabs.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return b.c((List) obj, (m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(List list, m mVar, int i) {
        Intrinsics.checkNotNullParameter(list, "it");
        if (w.P()) {
            w.Y(899650462, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.tabs.ComposableSingletons$CustomTabsKt.lambda$899650462.<anonymous> (CustomTabs.kt:56)");
        }
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        d0 d0VarI = q.i(b2.e.a.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
        z2.g.a aVar2 = z2.g.k0;
        Function0 function0A = aVar2.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A);
        } else {
            mVar.g();
        }
        m mVarA = z4.a(mVar);
        z4.b(mVarA, d0VarI, aVar2.e());
        z4.b(mVarA, i0VarF, aVar2.g());
        Function2 function2B = aVar2.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar2.f());
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
        mVar.i();
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<List<b9>, m, Integer, Unit> b() {
        return lambda$899650462;
    }
}
