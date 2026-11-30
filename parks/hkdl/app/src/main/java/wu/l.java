package wu;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import b1.y5;
import com.google.android.gms.vision.barcode.Barcode;
import g3.z2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a]\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u000228\b\u0002\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwu/m;", "filterToggleGroupModel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "filterToggleGroup", "Lwu/n;", "filterToggle", "", "onToggleFilter", "h", "(Landroidx/compose/ui/Modifier;Lwu/m;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterToggleGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterToggleGroup.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/FilterToggleGroupKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1282#2,6:97\n1282#2,6:140\n1282#2,6:156\n1282#2,6:162\n1282#2,6:168\n87#3:103\n84#3,9:104\n94#3:152\n80#4,6:113\n87#4,3:128\n90#4,2:137\n94#4:151\n391#5,9:119\n400#5:139\n401#5,2:149\n4360#6,6:131\n113#7:146\n113#7:147\n113#7:148\n113#7:155\n1878#8,2:153\n1880#8:174\n1563#8:175\n1634#8,3:176\n*S KotlinDebug\n*F\n+ 1 FilterToggleGroup.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/FilterToggleGroupKt\n*L\n37#1:97,6\n51#1:140,6\n62#1:156,6\n76#1:162,6\n86#1:168,6\n39#1:103\n39#1:104,9\n39#1:152\n39#1:113,6\n39#1:128,3\n39#1:137,2\n39#1:151\n39#1:119,9\n39#1:139\n39#1:149,2\n39#1:131,6\n55#1:146\n57#1:147\n58#1:148\n61#1:155\n60#1:153,2\n60#1:174\n65#1:175\n65#1:176,3\n*E\n"})
public final class l {
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x013b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0252  */
    /* JADX WARN: Code duplicated, block: B:86:0x025a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0268  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void h(Modifier modifier, FilterToggleGroupModel filterToggleGroupModel, Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        FilterToggleGroupModel filterToggleGroupModel2;
        Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function3;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final FilterToggleGroupModel filterToggleGroupModel3;
        final Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function4;
        d3 d3VarF;
        Modifier modifier4;
        final FilterToggleGroupModel filterToggleGroupModel4;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final String strB;
        boolean zChanged;
        Object objO2;
        Composer composerD = composer.D(-1123991477);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                filterToggleGroupModel2 = filterToggleGroupModel;
                int i5 = composerD.R(filterToggleGroupModel2) ? 32 : 16;
                i3 |= i5;
            } else {
                filterToggleGroupModel2 = filterToggleGroupModel;
            }
            i3 |= i5;
        } else {
            filterToggleGroupModel2 = filterToggleGroupModel;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function3 = function2;
                i3 |= composerD.R(function3) ? 256 : Barcode.ITF;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i4 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        filterToggleGroupModel4 = new FilterToggleGroupModel("", "Filter Toggle Group", CollectionsKt.emptyList());
                        i3 &= -113;
                    } else {
                        filterToggleGroupModel4 = filterToggleGroupModel2;
                    }
                    if (i6 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function2() { // from class: wu.e
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function2) objO;
                    }
                } else {
                    composerD.r();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    modifier4 = modifier2;
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1123991477, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup (FilterToggleGroup.kt:37)");
                }
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier4);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                strB = b3.h.b(pu.f.mobile_order_filter_sheet_header, new Object[]{filterToggleGroupModel4.getTitle()}, composerD, 0);
                String title = filterToggleGroupModel4.getTitle();
                z2 z2Var = new z2(androidx.compose.ui.graphics.i0.b.a(), u3.w.f(20), (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777180, (DefaultConstructorMarker) null);
                Modifier.a aVar2 = Modifier.a;
                zChanged = composerD.changed(strB);
                objO2 = composerD.O();
                if (zChanged || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: wu.f
                        public final Object invoke(Object obj) {
                            return l.j(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF = d3.u.f(aVar2, false, (Function1) objO2, 1, (Object) null);
                final Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function5 = function3;
                composer2 = composerD;
                Modifier modifier5 = modifier4;
                y5.l(title, modifierF, 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2Var, composer2, 0, 0, 65532);
                j3.a(g3.i(aVar2, u3.h.h(4)), composer2, 6);
                xu.d.b(null, null, u3.h.h(-6), u3.h.h(12), s1.v.e(719673612, true, new Function2() { // from class: wu.g
                    public final Object invoke(Object obj, Object obj2) {
                        return l.k(filterToggleGroupModel4, function5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 28032, 3);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                filterToggleGroupModel3 = filterToggleGroupModel4;
                modifier3 = modifier5;
                function4 = function5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                filterToggleGroupModel3 = filterToggleGroupModel2;
                function4 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.h
                    public final Object invoke(Object obj, Object obj2) {
                        return l.o(modifier3, filterToggleGroupModel3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 2) != 0) {
                    filterToggleGroupModel4 = new FilterToggleGroupModel("", "Filter Toggle Group", CollectionsKt.emptyList());
                    i3 &= -113;
                } else {
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                if (i6 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function2() { // from class: wu.e
                            public final Object invoke(Object obj, Object obj2) {
                                return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function2) objO;
                }
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 2) != 0) {
                    filterToggleGroupModel4 = new FilterToggleGroupModel("", "Filter Toggle Group", CollectionsKt.emptyList());
                    i3 &= -113;
                } else {
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                if (i6 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function2() { // from class: wu.e
                            public final Object invoke(Object obj, Object obj2) {
                                return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function2) objO;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1123991477, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup (FilterToggleGroup.kt:37)");
            }
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 48);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier4);
            w2.g.a aVar3 = w2.g.y0;
            function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA2, aVar3.e());
            q3.b(composerA, c0VarI2, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            strB = b3.h.b(pu.f.mobile_order_filter_sheet_header, new Object[]{filterToggleGroupModel4.getTitle()}, composerD, 0);
            String title2 = filterToggleGroupModel4.getTitle();
            z2 z2Var2 = new z2(androidx.compose.ui.graphics.i0.b.a(), u3.w.f(20), (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777180, (DefaultConstructorMarker) null);
            Modifier.a aVar4 = Modifier.a;
            zChanged = composerD.changed(strB);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function1() { // from class: wu.f
                    public final Object invoke(Object obj) {
                        return l.j(strB, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: wu.f
                    public final Object invoke(Object obj) {
                        return l.j(strB, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF2 = d3.u.f(aVar4, false, (Function1) objO2, 1, (Object) null);
            final Function2 function6 = function3;
            composer2 = composerD;
            Modifier modifier6 = modifier4;
            y5.l(title2, modifierF2, 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2Var2, composer2, 0, 0, 65532);
            j3.a(g3.i(aVar4, u3.h.h(4)), composer2, 6);
            xu.d.b(null, null, u3.h.h(-6), u3.h.h(12), s1.v.e(719673612, true, new Function2() { // from class: wu.g
                public final Object invoke(Object obj, Object obj2) {
                    return l.k(filterToggleGroupModel4, function6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, 28032, 3);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            filterToggleGroupModel3 = filterToggleGroupModel4;
            modifier3 = modifier6;
            function4 = function6;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            filterToggleGroupModel3 = filterToggleGroupModel2;
            function4 = function3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wu.h
                public final Object invoke(Object obj, Object obj2) {
                    return l.o(modifier3, filterToggleGroupModel3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(FilterToggleGroupModel filterToggleGroupModel, FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleGroupModel, "<unused var>");
        Intrinsics.checkNotNullParameter(filterToggleModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(final FilterToggleGroupModel filterToggleGroupModel, final Function2 function2, Composer composer, int i) {
        Composer composer2;
        int i2 = 0;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(719673612, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup.<anonymous>.<anonymous> (FilterToggleGroup.kt:59)");
            }
            Iterator<T> it = filterToggleGroupModel.c().iterator();
            while (true) {
                int i3 = i2;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                i2 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                FilterToggleModel filterToggleModel = (FilterToggleModel) next;
                r2 r2VarF = o2.f(u3.h.h(16), u3.h.h(6));
                boolean zChanged = composer.changed(function2) | composer.R(filterToggleGroupModel);
                Object objO = composer.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: wu.i
                        public final Object invoke(Object obj) {
                            return l.l(function2, filterToggleGroupModel, (FilterToggleModel) obj);
                        }
                    };
                    composer.I(objO);
                }
                final Function1 function1 = (Function1) objO;
                if (filterToggleModel.getRetainState()) {
                    composer.v(1294812945);
                    int size = filterToggleGroupModel.c().size();
                    boolean zChanged2 = composer.changed(function1);
                    Object objO2 = composer.O();
                    if (zChanged2 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: wu.j
                            public final Object invoke(Object obj) {
                                return l.m(function1, (FilterToggleModel) obj);
                            }
                        };
                        composer.I(objO2);
                    }
                    composer2 = composer;
                    d.d(null, r2VarF, filterToggleModel, i3, size, (Function1) objO2, composer2, 48, 1);
                    composer2.t();
                } else {
                    composer2 = composer;
                    composer2.v(1295222920);
                    int size2 = filterToggleGroupModel.c().size();
                    boolean zChanged3 = composer2.changed(function1);
                    Object objO3 = composer2.O();
                    if (zChanged3 || objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: wu.k
                            public final Object invoke(Object obj) {
                                return l.n(function1, (FilterToggleModel) obj);
                            }
                        };
                        composer2.I(objO3);
                    }
                    d0.g(null, r2VarF, filterToggleModel, i3, size2, (Function1) objO3, composer2, 48, 1);
                    composer2.t();
                }
                composer = composer2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function2 function2, FilterToggleGroupModel filterToggleGroupModel, FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "filterToggle");
        List<FilterToggleModel> listC = filterToggleGroupModel.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (FilterToggleModel filterToggleModel2 : listC) {
            if (Intrinsics.areEqual(filterToggleModel2.getText(), filterToggleModel.getText())) {
                filterToggleModel2 = filterToggleModel;
            }
            arrayList.add(filterToggleModel2);
        }
        function2.invoke(FilterToggleGroupModel.b(filterToggleGroupModel, null, null, arrayList, 3, null), filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "it");
        function1.invoke(filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "it");
        function1.invoke(filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Modifier modifier, FilterToggleGroupModel filterToggleGroupModel, Function2 function2, int i, int i2, Composer composer, int i3) {
        h(modifier, filterToggleGroupModel, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
