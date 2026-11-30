package tu;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import b1.w0;
import b1.y5;
import cv.a;
import cv.b;
import d3.u;
import g3.z2;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import s1.v;
import u2.d0;
import u3.h;
import y1.e;
import zu.k0;

/* JADX INFO: renamed from: hz.b0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u008f\u0001\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ltu/n;", "headerModel", "", "Lhz/h0;", "locations", "", "noLocationsMessage", "Lkotlin/Function2;", "Lzu/k0;", "", "", "onLocationImageClicked", "Lkotlin/Function1;", "onLocationCardClicked", "onArrivalWindowClicked", "", "onSectionClicked", "g", "(Ltu/n;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderListSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderListSection.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,153:1\n1282#2,6:154\n1282#2,6:160\n1282#2,6:166\n1282#2,6:172\n1282#2,6:178\n1282#2,6:224\n1282#2,6:230\n1282#2,6:238\n87#3:184\n83#3,10:185\n94#3:247\n80#4,6:195\n87#4,3:210\n90#4,2:219\n94#4:246\n391#5,9:201\n400#5:221\n401#5,2:244\n4360#6,6:213\n1878#7,2:222\n1880#7:236\n113#8:237\n*S KotlinDebug\n*F\n+ 1 MobileOrderListSection.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionKt\n*L\n58#1:154,6\n147#1:160,6\n148#1:166,6\n149#1:172,6\n151#1:178,6\n70#1:224,6\n74#1:230,6\n92#1:238,6\n62#1:184\n62#1:185,10\n62#1:247\n62#1:195,6\n62#1:210,3\n62#1:219,2\n62#1:246\n62#1:201,9\n62#1:221\n62#1:244,2\n62#1:213,6\n64#1:222,2\n64#1:236\n91#1:237\n*E\n"})
public final class n {
    public static final void g(final tu.n nVar, final List<MobileOrderLocationCardModel> list, final String str, final Function2<? super k0, ? super Integer, Unit> function2, final Function1<? super k0, Unit> function1, final Function2<? super MobileOrderLocationCardModel, ? super Integer, Unit> function3, final Function2<? super tu.n, ? super Boolean, Unit> function4, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(nVar, "headerModel");
        Intrinsics.checkNotNullParameter(list, "locations");
        Intrinsics.checkNotNullParameter(str, "noLocationsMessage");
        Intrinsics.checkNotNullParameter(function2, "onLocationImageClicked");
        Intrinsics.checkNotNullParameter(function1, "onLocationCardClicked");
        Intrinsics.checkNotNullParameter(function3, "onArrivalWindowClicked");
        Intrinsics.checkNotNullParameter(function4, "onSectionClicked");
        Composer composerD = composer.D(1198127633);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(nVar) : composerD.R(nVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.R(function4) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i2) != 599186, i2 & 1)) {
            if (d.P()) {
                d.Y(1198127633, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSection (MobileOrderListSection.kt:46)");
            }
            tu.n nVar2 = new tu.n(nVar.e(), nVar.a(), nVar.g(), nVar.f(), (Integer) null, (i0) null, nVar.d(), nVar.b(), 48, (DefaultConstructorMarker) null);
            boolean z = (3670016 & i2) == 1048576;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function2() { // from class: hz.v
                    public final Object invoke(Object obj, Object obj2) {
                        return n.h(function4, (n) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                composerD.I(objO);
            }
            m.m((Modifier) null, nVar2, (Function2) objO, v.e(-339949784, true, new Function2() { // from class: hz.w
                public final Object invoke(Object obj, Object obj2) {
                    return n.i(list, str, function2, function1, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (tu.n.$stable << 3) | 3072, 1);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hz.x
                public final Object invoke(Object obj, Object obj2) {
                    return n.m(nVar, list, str, function2, function1, function3, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, tu.n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "model");
        function2.invoke(nVar, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, final String str, final Function2 function2, Function1 function1, final Function2 function3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-339949784, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSection.<anonymous> (MobileOrderListSection.kt:61)");
            }
            Modifier.a aVar = Modifier.a;
            i.m mVarK = i.a.k();
            e.a aVar2 = e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composer, 0);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f0 f0Var = f0.a;
            List list2 = list;
            if (list2.isEmpty()) {
                composer.v(-849503859);
                Modifier modifierN = o2.n(f0Var.b(g3.h(aVar, 0.0f, 1, (Object) null), aVar2.g()), h.h(16));
                boolean zChanged = composer.changed(str);
                Object objO = composer.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: hz.a0
                        public final Object invoke(Object obj) {
                            return n.l(str, (d3.f0) obj);
                        }
                    };
                    composer.I(objO);
                }
                y5.l(str, u.e(modifierN, true, (Function1) objO), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2.c(b.e(), a.k(), 0L, (k3.d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, j.b.a(), 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16744446, (Object) null), composer, 0, 0, 65532);
                composer.t();
            } else {
                composer.v(-850534454);
                final int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MobileOrderLocationCardModel mobileOrderLocationCardModel = (MobileOrderLocationCardModel) obj;
                    MobileOrderLocationCardModel mobileOrderLocationCardModel2 = new MobileOrderLocationCardModel(mobileOrderLocationCardModel.getLocationDetailCardModel(), mobileOrderLocationCardModel.getArrivalWindowsModel());
                    boolean zChanged2 = composer.changed(function2) | composer.z(i2);
                    Object objO2 = composer.O();
                    if (zChanged2 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: hz.y
                            public final Object invoke(Object obj2) {
                                return n.j(function2, i2, (k0) obj2);
                            }
                        };
                        composer.I(objO2);
                    }
                    Function1 function4 = (Function1) objO2;
                    boolean zChanged3 = composer.changed(function3) | composer.z(i2);
                    Object objO3 = composer.O();
                    if (zChanged3 || objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: hz.z
                            public final Object invoke(Object obj2) {
                                return n.k(function3, i2, (MobileOrderLocationCardModel) obj2);
                            }
                        };
                        composer.I(objO3);
                    }
                    g0.d(null, mobileOrderLocationCardModel2, function4, function1, (Function1) objO3, composer, (k0.$stable | zu.z.$stable) << 3, 1);
                    if (i2 != list2.size() - 1) {
                        composer.v(-1969967454);
                        w0.b(g3.h(Modifier.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.k0.d(4293127411L), 0.0f, 0.0f, composer, 54, 12);
                    } else {
                        composer.v(-1973653974);
                    }
                    composer.t();
                    i2 = i3;
                }
                composer.t();
            }
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, int i, k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        function2.invoke(k0Var, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function2 function2, int i, MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        function2.invoke(mobileOrderLocationCardModel, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(tu.n nVar, List list, String str, Function2 function2, Function1 function1, Function2 function3, Function2 function4, int i, Composer composer, int i2) {
        g(nVar, list, str, function2, function1, function3, function4, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
