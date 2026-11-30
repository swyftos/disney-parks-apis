package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import j3.g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a]\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u000228\b\u0002\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "filterToggleGroupModel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "filterToggleGroup", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filterToggle", StringUtils.EMPTY, "onToggleFilter", "h", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final void h(@Nullable androidx.compose.ui.e eVar, @Nullable FilterToggleGroupModel filterToggleGroupModel, @Nullable Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        FilterToggleGroupModel filterToggleGroupModel2;
        Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function3;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final FilterToggleGroupModel filterToggleGroupModel3;
        final Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function4;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final FilterToggleGroupModel filterToggleGroupModel4;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final String strB;
        boolean zChanged;
        Object objN2;
        n1.m mVarA2 = mVar.A(-1123991477);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                filterToggleGroupModel2 = filterToggleGroupModel;
                int i5 = mVarA2.P(filterToggleGroupModel2) ? 32 : 16;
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
                i3 |= mVarA2.P(function3) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0 || mVarA2.p()) {
                    if (i4 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 2) != 0) {
                        filterToggleGroupModel4 = new FilterToggleGroupModel(StringUtils.EMPTY, "Filter Toggle Group", CollectionsKt.emptyList());
                        i3 &= -113;
                    } else {
                        filterToggleGroupModel4 = filterToggleGroupModel2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.e
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function3 = (Function2) objN;
                    }
                } else {
                    mVarA2.n();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    eVar4 = eVar2;
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                mVarA2.H();
                if (n1.w.P()) {
                    n1.w.Y(-1123991477, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup (FilterToggleGroup.kt:37)");
                }
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar4);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_header, new Object[]{filterToggleGroupModel4.getTitle()}, mVarA2, 0);
                String title = filterToggleGroupModel4.getTitle();
                g3 g3Var = new g3(androidx.compose.ui.graphics.i0.b.a(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                zChanged = mVarA2.changed(strB);
                objN2 = mVarA2.N();
                if (zChanged || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.f
                        public final Object invoke(Object obj) {
                            return l.j(strB, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarF = g3.u.f(aVar2, false, (Function1) objN2, 1, (Object) null);
                final Function2<? super FilterToggleGroupModel, ? super FilterToggleModel, Unit> function5 = function3;
                mVar2 = mVarA2;
                androidx.compose.ui.e eVar5 = eVar4;
                oa.l(title, eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar2, 0, 0, 65532);
                l3.a(i3.i(aVar2, x3.h.h(4)), mVar2, 6);
                com.disney.wdpro.fnb.commons.compose.ui.components.layouts.d.b(null, null, x3.h.h(-6), x3.h.h(12), v1.v.e(719673612, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.g
                    public final Object invoke(Object obj, Object obj2) {
                        return l.k(filterToggleGroupModel4, function5, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54), mVar2, 28032, 3);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                filterToggleGroupModel3 = filterToggleGroupModel4;
                eVar3 = eVar5;
                function4 = function5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
                filterToggleGroupModel3 = filterToggleGroupModel2;
                function4 = function3;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.h
                    public final Object invoke(Object obj, Object obj2) {
                        return l.o(eVar3, filterToggleGroupModel3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA2.e(z, i3 & 1)) {
            mVarA2.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    filterToggleGroupModel4 = new FilterToggleGroupModel(StringUtils.EMPTY, "Filter Toggle Group", CollectionsKt.emptyList());
                    i3 &= -113;
                } else {
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.e
                            public final Object invoke(Object obj, Object obj2) {
                                return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function3 = (Function2) objN;
                }
            } else {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 2) != 0) {
                    filterToggleGroupModel4 = new FilterToggleGroupModel(StringUtils.EMPTY, "Filter Toggle Group", CollectionsKt.emptyList());
                    i3 &= -113;
                } else {
                    filterToggleGroupModel4 = filterToggleGroupModel2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.e
                            public final Object invoke(Object obj, Object obj2) {
                                return l.i((FilterToggleGroupModel) obj, (FilterToggleModel) obj2);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function3 = (Function2) objN;
                }
            }
            mVarA2.H();
            if (n1.w.P()) {
                n1.w.Y(-1123991477, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup (FilterToggleGroup.kt:37)");
            }
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar4);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_header, new Object[]{filterToggleGroupModel4.getTitle()}, mVarA2, 0);
            String title2 = filterToggleGroupModel4.getTitle();
            g3 g3Var2 = new g3(androidx.compose.ui.graphics.i0.b.a(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            zChanged = mVarA2.changed(strB);
            objN2 = mVarA2.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.f
                    public final Object invoke(Object obj) {
                        return l.j(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.f
                    public final Object invoke(Object obj) {
                        return l.j(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(aVar4, false, (Function1) objN2, 1, (Object) null);
            final Function2 function6 = function3;
            mVar2 = mVarA2;
            androidx.compose.ui.e eVar6 = eVar4;
            oa.l(title2, eVarF2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVar2, 0, 0, 65532);
            l3.a(i3.i(aVar4, x3.h.h(4)), mVar2, 6);
            com.disney.wdpro.fnb.commons.compose.ui.components.layouts.d.b(null, null, x3.h.h(-6), x3.h.h(12), v1.v.e(719673612, true, new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.g
                public final Object invoke(Object obj, Object obj2) {
                    return l.k(filterToggleGroupModel4, function6, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), mVar2, 28032, 3);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            filterToggleGroupModel3 = filterToggleGroupModel4;
            eVar3 = eVar6;
            function4 = function6;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
            filterToggleGroupModel3 = filterToggleGroupModel2;
            function4 = function3;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.h
                public final Object invoke(Object obj, Object obj2) {
                    return l.o(eVar3, filterToggleGroupModel3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit j(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(final FilterToggleGroupModel filterToggleGroupModel, final Function2 function2, n1.m mVar, int i) {
        n1.m mVar2;
        int i2 = 0;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(719673612, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.FilterToggleGroup.<anonymous>.<anonymous> (FilterToggleGroup.kt:59)");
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
                s2 s2VarF = p2.f(x3.h.h(16), x3.h.h(6));
                boolean zChanged = mVar.changed(function2) | mVar.P(filterToggleGroupModel);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.i
                        public final Object invoke(Object obj) {
                            return l.l(function2, filterToggleGroupModel, (FilterToggleModel) obj);
                        }
                    };
                    mVar.G(objN);
                }
                final Function1 function1 = (Function1) objN;
                if (filterToggleModel.getRetainState()) {
                    mVar.s(1294812945);
                    int size = filterToggleGroupModel.c().size();
                    boolean zChanged2 = mVar.changed(function1);
                    Object objN2 = mVar.N();
                    if (zChanged2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.j
                            public final Object invoke(Object obj) {
                                return l.m(function1, (FilterToggleModel) obj);
                            }
                        };
                        mVar.G(objN2);
                    }
                    mVar2 = mVar;
                    d.d(null, s2VarF, filterToggleModel, i3, size, (Function1) objN2, mVar2, 48, 1);
                    mVar2.q();
                } else {
                    mVar2 = mVar;
                    mVar2.s(1295222920);
                    int size2 = filterToggleGroupModel.c().size();
                    boolean zChanged3 = mVar2.changed(function1);
                    Object objN3 = mVar2.N();
                    if (zChanged3 || objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.k
                            public final Object invoke(Object obj) {
                                return l.n(function1, (FilterToggleModel) obj);
                            }
                        };
                        mVar2.G(objN3);
                    }
                    d0.g(null, s2VarF, filterToggleModel, i3, size2, (Function1) objN3, mVar2, 48, 1);
                    mVar2.q();
                }
                mVar = mVar2;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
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
    public static final Unit o(androidx.compose.ui.e eVar, FilterToggleGroupModel filterToggleGroupModel, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        h(eVar, filterToggleGroupModel, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
