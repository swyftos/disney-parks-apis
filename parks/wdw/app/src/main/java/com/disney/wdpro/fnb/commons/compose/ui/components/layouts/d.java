package com.disney.wdpro.fnb.commons.compose.ui.components.layouts;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import b2.e;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.c0;
import x2.d0;
import x2.e0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lb2/e$b;", "alignment", "Lx3/h;", "verticalGap", "horizontalGap", "Lkotlin/Function0;", "", "content", "b", "(Landroidx/compose/ui/e;Lb2/e$b;FFLkotlin/jvm/functions/Function2;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,82:1\n113#2:83\n113#2:84\n1282#3,6:85\n80#4,6:91\n87#4,3:106\n90#4,2:115\n94#4:120\n391#5,9:97\n400#5,3:117\n4360#6,6:109\n*S KotlinDebug\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt\n*L\n21#1:83\n22#1:84\n24#1:85,6\n24#1:91,6\n24#1:106,3\n24#1:115,2\n24#1:120\n24#1:97,9\n24#1:117,3\n24#1:109,6\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSimpleFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt$SimpleFlowRow$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1#2:83\n3093#3,5:84\n*S KotlinDebug\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt$SimpleFlowRow$1$1\n*L\n51#1:84,5\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Dp$-horizontalGap$0, reason: not valid java name */
        final /* synthetic */ float f0$$v$c$androidxcomposeuiunitDp$horizontalGap$0;

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Dp$-verticalGap$0, reason: not valid java name */
        final /* synthetic */ float f1$$v$c$androidxcomposeuiunitDp$verticalGap$0;
        final /* synthetic */ e.b $alignment;

        a(float f, float f2, e.b bVar) {
            this.f0$$v$c$androidxcomposeuiunitDp$horizontalGap$0 = f;
            this.f1$$v$c$androidxcomposeuiunitDp$verticalGap$0 = f2;
            this.$alignment = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(List list, e.b bVar, int i, int i2, int i3, v.a aVar) throws Exception {
            int width;
            Intrinsics.checkNotNullParameter(aVar, "$this$layout");
            Iterator it = list.iterator();
            int height = 0;
            while (it.hasNext()) {
                MeasuredRow measuredRow = (MeasuredRow) it.next();
                e.a aVar2 = e.a;
                if (Intrinsics.areEqual(bVar, aVar2.k())) {
                    width = 0;
                } else if (Intrinsics.areEqual(bVar, aVar2.g())) {
                    width = (i - measuredRow.getWidth()) / 2;
                } else {
                    if (!Intrinsics.areEqual(bVar, aVar2.j())) {
                        throw new Exception("unsupported alignment");
                    }
                    width = i - measuredRow.getWidth();
                }
                int iS0 = width;
                for (v vVar : measuredRow.b()) {
                    v.a aVar3 = aVar;
                    v.a.K(aVar3, vVar, iS0, height, 0.0f, 4, (Object) null);
                    iS0 += vVar.S0() + i2;
                    aVar = aVar3;
                }
                height += measuredRow.getHeight() + i3;
                aVar = aVar;
            }
            return Unit.INSTANCE;
        }

        public final e0 c(m mVar, List<? extends c0> list, long j) {
            Integer num;
            Intrinsics.checkNotNullParameter(mVar, "$this$Layout");
            Intrinsics.checkNotNullParameter(list, "measurables");
            final int iR1 = mVar.r1(this.f0$$v$c$androidxcomposeuiunitDp$horizontalGap$0);
            final int iR2 = mVar.r1(this.f1$$v$c$androidxcomposeuiunitDp$verticalGap$0);
            final ArrayList arrayList = new ArrayList();
            long jD = x3.b.d(j, 0, 0, 0, 0, 14, (Object) null);
            for (c0 c0Var : list) {
                MeasuredRow measuredRow = (MeasuredRow) CollectionsKt.lastOrNull(arrayList);
                v vVarU0 = c0Var.u0(jD);
                if (measuredRow == null || measuredRow.getWidth() + iR1 + vVarU0.S0() > x3.b.l(j)) {
                    arrayList.add(new MeasuredRow(CollectionsKt.mutableListOf(new v[]{vVarU0}), vVarU0.S0(), vVarU0.L0()));
                } else {
                    measuredRow.b().add(vVarU0);
                    measuredRow.e(measuredRow.getWidth() + vVarU0.S0() + iR1);
                    measuredRow.d(Math.max(measuredRow.getHeight(), vVarU0.L0()));
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((MeasuredRow) it.next()).getWidth());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((MeasuredRow) it.next()).getWidth());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            int iIntValue = num != null ? num.intValue() : 0;
            Iterator it2 = arrayList.iterator();
            int height = 0;
            while (it2.hasNext()) {
                height += ((MeasuredRow) it2.next()).getHeight();
            }
            int iMax = height + Math.max((arrayList.size() - 1) * iR2, 0);
            final int iCoerceIn = RangesKt.coerceIn(iIntValue, x3.b.n(j), x3.b.l(j));
            int iCoerceIn2 = RangesKt.coerceIn(iMax, x3.b.m(j), x3.b.k(j));
            final e.b bVar = this.$alignment;
            return m.s1(mVar, iCoerceIn, iCoerceIn2, (Map) null, new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.c
                public final Object invoke(Object obj) {
                    return d.a.b(arrayList, bVar, iCoerceIn, iR1, iR2, (v.a) obj);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:93:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0145  */
    /* JADX WARN: Code duplicated, block: B:97:0x0164  */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    public static final void b(@Nullable androidx.compose.ui.e eVar, @Nullable e.b bVar, float f, float f2, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        e.b bVarK;
        int i4;
        float fH;
        int i5;
        int i6;
        float fH2;
        int i7;
        boolean z;
        androidx.compose.ui.e eVar3;
        final float f3;
        final float f4;
        w3 w3VarC;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i8;
        Intrinsics.checkNotNullParameter(function2, "content");
        n1.m mVarA2 = mVar.A(2112143576);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                bVarK = bVar;
                i3 |= mVarA2.changed(bVarK) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    fH = f;
                    if (mVarA2.u(fH)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        fH2 = f2;
                        if (mVarA2.u(fH2)) {
                            i7 = 2048;
                        } else {
                            i7 = Defaults.RESPONSE_BODY_LIMIT;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if (mVarA2.P(function2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i9 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i10 != 0) {
                            bVarK = e.a.k();
                        }
                        if (i4 != 0) {
                            fH = h.h(0);
                        }
                        if (i6 != 0) {
                            fH2 = h.h(0);
                        }
                        if (w.P()) {
                            w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                        }
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3 | ((i3 & 112) == 32);
                        objN = mVarA2.N();
                        if (z4 || objN == n1.m.a.a()) {
                            objN = new a(fH2, fH, bVarK);
                            mVarA2.G(objN);
                        }
                        d0 d0Var = (d0) objN;
                        int i11 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar3);
                        g.a aVar = g.k0;
                        function0A = aVar.a();
                        int i12 = ((i11 << 6) & 896) | 6;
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
                        z4.b(mVarA, d0Var, aVar.e());
                        z4.b(mVarA, i0VarF, aVar.g());
                        function2B = aVar.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar.f());
                        function2.invoke(mVarA2, Integer.valueOf((i12 >> 6) & 14));
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                    }
                    f3 = fH;
                    f4 = fH2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar4 = eVar3;
                        final e.b bVar2 = bVarK;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                            public final Object invoke(Object obj, Object obj2) {
                                return d.c(eVar4, bVar2, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                fH2 = f2;
                if ((i & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i10 != 0) {
                        bVarK = e.a.k();
                    }
                    if (i4 != 0) {
                        fH = h.h(0);
                    }
                    if (i6 != 0) {
                        fH2 = h.h(0);
                    }
                    if (w.P()) {
                        w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                    }
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3 | ((i3 & 112) == 32);
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    } else {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    }
                    d0 d0Var2 = (d0) objN;
                    int i13 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar3);
                    g.a aVar2 = g.k0;
                    function0A = aVar2.a();
                    int i14 = ((i13 << 6) & 896) | 6;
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
                    z4.b(mVarA, d0Var2, aVar2.e());
                    z4.b(mVarA, i0VarF2, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar2.f());
                    function2.invoke(mVarA2, Integer.valueOf((i14 >> 6) & 14));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                }
                f3 = fH;
                f4 = fH2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar5 = eVar3;
                    final e.b bVar3 = bVarK;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(eVar5, bVar3, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            fH = f;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    fH2 = f2;
                    if (mVarA2.u(fH2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i10 != 0) {
                        bVarK = e.a.k();
                    }
                    if (i4 != 0) {
                        fH = h.h(0);
                    }
                    if (i6 != 0) {
                        fH2 = h.h(0);
                    }
                    if (w.P()) {
                        w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                    }
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3 | ((i3 & 112) == 32);
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    } else {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    }
                    d0 d0Var3 = (d0) objN;
                    int i15 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVar3);
                    g.a aVar3 = g.k0;
                    function0A = aVar3.a();
                    int i16 = ((i15 << 6) & 896) | 6;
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
                    z4.b(mVarA, d0Var3, aVar3.e());
                    z4.b(mVarA, i0VarF3, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar3.f());
                    function2.invoke(mVarA2, Integer.valueOf((i16 >> 6) & 14));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                }
                f3 = fH;
                f4 = fH2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar6 = eVar3;
                    final e.b bVar4 = bVarK;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(eVar6, bVar4, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            fH2 = f2;
            if ((i & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    bVarK = e.a.k();
                }
                if (i4 != 0) {
                    fH = h.h(0);
                }
                if (i6 != 0) {
                    fH2 = h.h(0);
                }
                if (w.P()) {
                    w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                }
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3 | ((i3 & 112) == 32);
                objN = mVarA2.N();
                if (z4) {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                } else {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                }
                d0 d0Var4 = (d0) objN;
                int i17 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVar3);
                g.a aVar4 = g.k0;
                function0A = aVar4.a();
                int i18 = ((i17 << 6) & 896) | 6;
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
                z4.b(mVarA, d0Var4, aVar4.e());
                z4.b(mVarA, i0VarF4, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar4.f());
                function2.invoke(mVarA2, Integer.valueOf((i18 >> 6) & 14));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            f3 = fH;
            f4 = fH2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar7 = eVar3;
                final e.b bVar5 = bVarK;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(eVar7, bVar5, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        bVarK = bVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                fH = f;
                if (mVarA2.u(fH)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    fH2 = f2;
                    if (mVarA2.u(fH2)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i10 != 0) {
                        bVarK = e.a.k();
                    }
                    if (i4 != 0) {
                        fH = h.h(0);
                    }
                    if (i6 != 0) {
                        fH2 = h.h(0);
                    }
                    if (w.P()) {
                        w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                    }
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3 | ((i3 & 112) == 32);
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    } else {
                        objN = new a(fH2, fH, bVarK);
                        mVarA2.G(objN);
                    }
                    d0 d0Var5 = (d0) objN;
                    int i19 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVar3);
                    g.a aVar5 = g.k0;
                    function0A = aVar5.a();
                    int i110 = ((i19 << 6) & 896) | 6;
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
                    z4.b(mVarA, d0Var5, aVar5.e());
                    z4.b(mVarA, i0VarF5, aVar5.g());
                    function2B = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar5.f());
                    function2.invoke(mVarA2, Integer.valueOf((i110 >> 6) & 14));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                }
                f3 = fH;
                f4 = fH2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar8 = eVar3;
                    final e.b bVar6 = bVarK;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(eVar8, bVar6, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            fH2 = f2;
            if ((i & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    bVarK = e.a.k();
                }
                if (i4 != 0) {
                    fH = h.h(0);
                }
                if (i6 != 0) {
                    fH2 = h.h(0);
                }
                if (w.P()) {
                    w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                }
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3 | ((i3 & 112) == 32);
                objN = mVarA2.N();
                if (z4) {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                } else {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                }
                d0 d0Var6 = (d0) objN;
                int i111 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVar3);
                g.a aVar6 = g.k0;
                function0A = aVar6.a();
                int i112 = ((i111 << 6) & 896) | 6;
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
                z4.b(mVarA, d0Var6, aVar6.e());
                z4.b(mVarA, i0VarF6, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE6, aVar6.f());
                function2.invoke(mVarA2, Integer.valueOf((i112 >> 6) & 14));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            f3 = fH;
            f4 = fH2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar9 = eVar3;
                final e.b bVar7 = bVarK;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(eVar9, bVar7, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        fH = f;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                fH2 = f2;
                if (mVarA2.u(fH2)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i10 != 0) {
                    bVarK = e.a.k();
                }
                if (i4 != 0) {
                    fH = h.h(0);
                }
                if (i6 != 0) {
                    fH2 = h.h(0);
                }
                if (w.P()) {
                    w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
                }
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3 | ((i3 & 112) == 32);
                objN = mVarA2.N();
                if (z4) {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                } else {
                    objN = new a(fH2, fH, bVarK);
                    mVarA2.G(objN);
                }
                d0 d0Var7 = (d0) objN;
                int i113 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVar3);
                g.a aVar7 = g.k0;
                function0A = aVar7.a();
                int i114 = ((i113 << 6) & 896) | 6;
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
                z4.b(mVarA, d0Var7, aVar7.e());
                z4.b(mVarA, i0VarF7, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar7.f());
                function2.invoke(mVarA2, Integer.valueOf((i114 >> 6) & 14));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            f3 = fH;
            f4 = fH2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar10 = eVar3;
                final e.b bVar8 = bVarK;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(eVar10, bVar8, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        fH2 = f2;
        if ((i & 24576) == 0) {
            if (mVarA2.P(function2)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i9 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i10 != 0) {
                bVarK = e.a.k();
            }
            if (i4 != 0) {
                fH = h.h(0);
            }
            if (i6 != 0) {
                fH2 = h.h(0);
            }
            if (w.P()) {
                w.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
            }
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3 | ((i3 & 112) == 32);
            objN = mVarA2.N();
            if (z4) {
                objN = new a(fH2, fH, bVarK);
                mVarA2.G(objN);
            } else {
                objN = new a(fH2, fH, bVarK);
                mVarA2.G(objN);
            }
            d0 d0Var8 = (d0) objN;
            int i115 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVar3);
            g.a aVar8 = g.k0;
            function0A = aVar8.a();
            int i116 = ((i115 << 6) & 896) | 6;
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
            z4.b(mVarA, d0Var8, aVar8.e());
            z4.b(mVarA, i0VarF8, aVar8.g());
            function2B = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE8, aVar8.f());
            function2.invoke(mVarA2, Integer.valueOf((i116 >> 6) & 14));
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        f3 = fH;
        f4 = fH2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar11 = eVar3;
            final e.b bVar9 = bVarK;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.layouts.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.c(eVar11, bVar9, f3, f4, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, e.b bVar, float f, float f2, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        b(eVar, bVar, f, f2, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
