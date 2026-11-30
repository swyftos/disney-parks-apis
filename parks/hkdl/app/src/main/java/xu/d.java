package xu;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import u2.c0;
import u2.d0;
import u2.e0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly1/e$b;", "alignment", "Lu3/h;", "verticalGap", "horizontalGap", "Lkotlin/Function0;", "", UXProxyConstants.FlowControl.CONTENT_KEY, "b", "(Landroidx/compose/ui/Modifier;Ly1/e$b;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,82:1\n113#2:83\n113#2:84\n1282#3,6:85\n80#4,6:91\n87#4,3:106\n90#4,2:115\n94#4:120\n391#5,9:97\n400#5,3:117\n4360#6,6:109\n*S KotlinDebug\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt\n*L\n21#1:83\n22#1:84\n24#1:85,6\n24#1:91,6\n24#1:106,3\n24#1:115,2\n24#1:120\n24#1:97,9\n24#1:117,3\n24#1:109,6\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSimpleFlowRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt$SimpleFlowRow$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1#2:83\n3093#3,5:84\n*S KotlinDebug\n*F\n+ 1 SimpleFlowRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/layouts/SimpleFlowRowKt$SimpleFlowRow$1$1\n*L\n51#1:84,5\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Dp$-horizontalGap$0, reason: not valid java name */
        final /* synthetic */ float f5$$v$c$androidxcomposeuiunitDp$horizontalGap$0;

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Dp$-verticalGap$0, reason: not valid java name */
        final /* synthetic */ float f6$$v$c$androidxcomposeuiunitDp$verticalGap$0;
        final /* synthetic */ e.b $alignment;

        a(float f, float f2, e.b bVar) {
            this.f5$$v$c$androidxcomposeuiunitDp$horizontalGap$0 = f;
            this.f6$$v$c$androidxcomposeuiunitDp$verticalGap$0 = f2;
            this.$alignment = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, e.b bVar, int i, int i2, int i3, v.a aVar) throws Exception {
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
                int iP0 = width;
                for (v vVar : measuredRow.b()) {
                    v.a aVar3 = aVar;
                    v.a.J(aVar3, vVar, iP0, height, 0.0f, 4, (Object) null);
                    iP0 += vVar.P0() + i2;
                    aVar = aVar3;
                }
                height += measuredRow.getHeight() + i3;
                aVar = aVar;
            }
            return Unit.INSTANCE;
        }

        public final e0 e(m mVar, List<? extends c0> list, long j) {
            Integer num;
            Intrinsics.checkNotNullParameter(mVar, "$this$Layout");
            Intrinsics.checkNotNullParameter(list, "measurables");
            final int iO1 = mVar.o1(this.f5$$v$c$androidxcomposeuiunitDp$horizontalGap$0);
            final int iO2 = mVar.o1(this.f6$$v$c$androidxcomposeuiunitDp$verticalGap$0);
            final ArrayList arrayList = new ArrayList();
            long jD = u3.b.d(j, 0, 0, 0, 0, 14, (Object) null);
            for (c0 c0Var : list) {
                MeasuredRow measuredRow = (MeasuredRow) CollectionsKt.lastOrNull(arrayList);
                v vVarN0 = c0Var.n0(jD);
                if (measuredRow == null || measuredRow.getWidth() + iO1 + vVarN0.P0() > u3.b.l(j)) {
                    arrayList.add(new MeasuredRow(CollectionsKt.mutableListOf(new v[]{vVarN0}), vVarN0.P0(), vVarN0.C0()));
                } else {
                    measuredRow.b().add(vVarN0);
                    measuredRow.e(measuredRow.getWidth() + vVarN0.P0() + iO1);
                    measuredRow.d(Math.max(measuredRow.getHeight(), vVarN0.C0()));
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
            int iMax = height + Math.max((arrayList.size() - 1) * iO2, 0);
            final int iCoerceIn = RangesKt.coerceIn(iIntValue, u3.b.n(j), u3.b.l(j));
            int iCoerceIn2 = RangesKt.coerceIn(iMax, u3.b.m(j), u3.b.k(j));
            final e.b bVar = this.$alignment;
            return m.q1(mVar, iCoerceIn, iCoerceIn2, (Map) null, new Function1() { // from class: xu.c
                public final Object invoke(Object obj) {
                    return d.a.d(arrayList, bVar, iCoerceIn, iO1, iO2, (v.a) obj);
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
    public static final void b(Modifier modifier, e.b bVar, float f, float f2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        e.b bVarK;
        int i4;
        float fH;
        int i5;
        int i6;
        float fH2;
        int i7;
        boolean z;
        Modifier modifier3;
        final float f3;
        final float f4;
        d3 d3VarF;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i8;
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        Composer composerD = composer.D(2112143576);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                bVarK = bVar;
                i3 |= composerD.changed(bVarK) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    fH = f;
                    if (composerD.x(fH)) {
                        i5 = 256;
                    } else {
                        i5 = Barcode.ITF;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        fH2 = f2;
                        if (composerD.x(fH2)) {
                            i7 = Barcode.PDF417;
                        } else {
                            i7 = Barcode.UPC_E;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if (composerD.R(function2)) {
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
                    if (composerD.g(z, i3 & 1)) {
                        if (i9 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                        objO = composerD.O();
                        if (z4 || objO == Composer.a.a()) {
                            objO = new a(fH2, fH, bVarK);
                            composerD.I(objO);
                        }
                        d0 d0Var = (d0) objO;
                        int i11 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                        iHashCode = Long.hashCode(g.b(composerD, 0));
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                        w2.g.a aVar = w2.g.y0;
                        function0A = aVar.a();
                        int i12 = ((i11 << 6) & 896) | 6;
                        if (composerD.E() == null) {
                            g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0Var, aVar.e());
                        q3.b(composerA, c0VarI, aVar.g());
                        function2B = aVar.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar.f());
                        function2.invoke(composerD, Integer.valueOf((i12 >> 6) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    f3 = fH;
                    f4 = fH2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier4 = modifier3;
                        final e.b bVar2 = bVarK;
                        d3VarF.a(new Function2() { // from class: xu.b
                            public final Object invoke(Object obj, Object obj2) {
                                return d.c(modifier4, bVar2, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                fH2 = f2;
                if ((i & 24576) == 0) {
                    if (composerD.R(function2)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i9 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                    objO = composerD.O();
                    if (z4) {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    } else {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    }
                    d0 d0Var2 = (d0) objO;
                    int i13 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    int i14 = ((i13 << 6) & 896) | 6;
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var2, aVar2.e());
                    q3.b(composerA, c0VarI2, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar2.f());
                    function2.invoke(composerD, Integer.valueOf((i14 >> 6) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                f3 = fH;
                f4 = fH2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier5 = modifier3;
                    final e.b bVar3 = bVarK;
                    d3VarF.a(new Function2() { // from class: xu.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(modifier5, bVar3, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.x(fH2)) {
                        i7 = Barcode.PDF417;
                    } else {
                        i7 = Barcode.UPC_E;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (composerD.R(function2)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i9 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                    objO = composerD.O();
                    if (z4) {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    } else {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    }
                    d0 d0Var3 = (d0) objO;
                    int i15 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.a aVar3 = w2.g.y0;
                    function0A = aVar3.a();
                    int i16 = ((i15 << 6) & 896) | 6;
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var3, aVar3.e());
                    q3.b(composerA, c0VarI3, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar3.f());
                    function2.invoke(composerD, Integer.valueOf((i16 >> 6) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                f3 = fH;
                f4 = fH2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier6 = modifier3;
                    final e.b bVar4 = bVarK;
                    d3VarF.a(new Function2() { // from class: xu.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(modifier6, bVar4, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            fH2 = f2;
            if ((i & 24576) == 0) {
                if (composerD.R(function2)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i9 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                objO = composerD.O();
                if (z4) {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                } else {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                }
                d0 d0Var4 = (d0) objO;
                int i17 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                int i18 = ((i17 << 6) & 896) | 6;
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var4, aVar4.e());
                q3.b(composerA, c0VarI4, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar4.f());
                function2.invoke(composerD, Integer.valueOf((i18 >> 6) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            f3 = fH;
            f4 = fH2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier7 = modifier3;
                final e.b bVar5 = bVarK;
                d3VarF.a(new Function2() { // from class: xu.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(modifier7, bVar5, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.x(fH)) {
                    i5 = 256;
                } else {
                    i5 = Barcode.ITF;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    fH2 = f2;
                    if (composerD.x(fH2)) {
                        i7 = Barcode.PDF417;
                    } else {
                        i7 = Barcode.UPC_E;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (composerD.R(function2)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i9 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                    objO = composerD.O();
                    if (z4) {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    } else {
                        objO = new a(fH2, fH, bVarK);
                        composerD.I(objO);
                    }
                    d0 d0Var5 = (d0) objO;
                    int i19 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.a aVar5 = w2.g.y0;
                    function0A = aVar5.a();
                    int i110 = ((i19 << 6) & 896) | 6;
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0Var5, aVar5.e());
                    q3.b(composerA, c0VarI5, aVar5.g());
                    function2B = aVar5.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar5.f());
                    function2.invoke(composerD, Integer.valueOf((i110 >> 6) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                f3 = fH;
                f4 = fH2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier8 = modifier3;
                    final e.b bVar6 = bVarK;
                    d3VarF.a(new Function2() { // from class: xu.b
                        public final Object invoke(Object obj, Object obj2) {
                            return d.c(modifier8, bVar6, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            fH2 = f2;
            if ((i & 24576) == 0) {
                if (composerD.R(function2)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i9 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                objO = composerD.O();
                if (z4) {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                } else {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                }
                d0 d0Var6 = (d0) objO;
                int i111 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar6 = w2.g.y0;
                function0A = aVar6.a();
                int i112 = ((i111 << 6) & 896) | 6;
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var6, aVar6.e());
                q3.b(composerA, c0VarI6, aVar6.g());
                function2B = aVar6.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, aVar6.f());
                function2.invoke(composerD, Integer.valueOf((i112 >> 6) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            f3 = fH;
            f4 = fH2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier9 = modifier3;
                final e.b bVar7 = bVarK;
                d3VarF.a(new Function2() { // from class: xu.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(modifier9, bVar7, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.x(fH2)) {
                    i7 = Barcode.PDF417;
                } else {
                    i7 = Barcode.UPC_E;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (composerD.R(function2)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i9 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
                objO = composerD.O();
                if (z4) {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                } else {
                    objO = new a(fH2, fH, bVarK);
                    composerD.I(objO);
                }
                d0 d0Var7 = (d0) objO;
                int i113 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                k1.c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.a aVar7 = w2.g.y0;
                function0A = aVar7.a();
                int i114 = ((i113 << 6) & 896) | 6;
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0Var7, aVar7.e());
                q3.b(composerA, c0VarI7, aVar7.g());
                function2B = aVar7.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar7.f());
                function2.invoke(composerD, Integer.valueOf((i114 >> 6) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            f3 = fH;
            f4 = fH2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier10 = modifier3;
                final e.b bVar8 = bVarK;
                d3VarF.a(new Function2() { // from class: xu.b
                    public final Object invoke(Object obj, Object obj2) {
                        return d.c(modifier10, bVar8, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        fH2 = f2;
        if ((i & 24576) == 0) {
            if (composerD.R(function2)) {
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
        if (composerD.g(z, i3 & 1)) {
            if (i9 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2112143576, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.layouts.SimpleFlowRow (SimpleFlowRow.kt:23)");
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
            objO = composerD.O();
            if (z4) {
                objO = new a(fH2, fH, bVarK);
                composerD.I(objO);
            } else {
                objO = new a(fH2, fH, bVarK);
                composerD.I(objO);
            }
            d0 d0Var8 = (d0) objO;
            int i115 = ((i3 >> 12) & 14) | ((i3 << 3) & 112);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            k1.c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifier3);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
            int i116 = ((i115 << 6) & 896) | 6;
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0Var8, aVar8.e());
            q3.b(composerA, c0VarI8, aVar8.g());
            function2B = aVar8.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar8.f());
            function2.invoke(composerD, Integer.valueOf((i116 >> 6) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        f3 = fH;
        f4 = fH2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier11 = modifier3;
            final e.b bVar9 = bVarK;
            d3VarF.a(new Function2() { // from class: xu.b
                public final Object invoke(Object obj, Object obj2) {
                    return d.c(modifier11, bVar9, f3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, e.b bVar, float f, float f2, Function2 function2, int i, int i2, Composer composer, int i3) {
        b(modifier, bVar, f, f2, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
