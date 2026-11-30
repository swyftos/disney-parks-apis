package p004i1;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import b2.e;
import j1.k1;
import j1.p1;
import j1.p2;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import m1.c0;
import org.jetbrains.annotations.NotNull;
import x2.d0;
import x2.e0;
import x2.n;
import x2.o;
import x3.d;
import x3.h;
import x3.t;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0015\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u0019\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010$\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%Jk\u00101\u001a\u00020\u0011*\u00020&2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J§\u0001\u0010E\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u0002002\u0006\u0010A\u001a\u00020\u00112\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJw\u0010I\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u0010G\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010H\u001a\u000200H\u0002¢\u0006\u0004\bI\u0010JJ)\u0010N\u001a\u00020M*\u00020K2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020L0\u000e2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010OJ)\u0010P\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bP\u0010QJ)\u0010R\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010QJ)\u0010S\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010QJ)\u0010T\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Li1/cg;", "Lx2/d0;", "", "singleLine", "Li1/vf;", "labelPosition", "Lj1/k1;", "labelProgress", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "Lx3/h;", "minimizedLabelHalfHeight", "<init>", "(ZLi1/vf;Lj1/k1;Landroidx/compose/foundation/layout/s2;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Lx2/n;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "n", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Lx2/o;", "width", "m", "(Lx2/o;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "leadingWidth", "trailingWidth", "prefixWidth", "suffixWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Lx3/b;", "constraints", "l", "(IIIIIIIJ)I", "Lx3/d;", "textFieldHeight", "labelHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "", "h", "(Lx3/d;IIIIIIIIJZF)I", "Landroidx/compose/ui/layout/v$a;", "totalHeight", "Landroidx/compose/ui/layout/v;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "containerPlaceable", "supportingPlaceable", "labelStartY", "labelEndY", "textPosition", "Lx3/t;", "layoutDirection", "", "t", "(Landroidx/compose/ui/layout/v$a;IILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;IIZFILx3/t;)V", "textPlaceable", "density", "u", "(Landroidx/compose/ui/layout/v$a;IILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;F)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "k", "(Lx2/o;Ljava/util/List;I)I", "i", "d", "j", "a", "Z", "b", "Li1/vf;", "Lj1/k1;", "Landroidx/compose/foundation/layout/s2;", "e", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1663:1\n117#2,2:1664\n34#2,6:1666\n119#2:1672\n117#2,2:1673\n34#2,6:1675\n119#2:1681\n117#2,2:1682\n34#2,6:1684\n119#2:1690\n117#2,2:1691\n34#2,6:1693\n119#2:1699\n117#2,2:1700\n34#2,6:1702\n119#2:1708\n117#2,2:1709\n34#2,6:1711\n119#2:1717\n563#2,2:1718\n34#2,6:1720\n565#2:1726\n117#2,2:1727\n34#2,6:1729\n119#2:1735\n563#2,2:1736\n34#2,6:1738\n565#2:1744\n563#2,2:1745\n34#2,6:1747\n565#2:1753\n117#2,2:1754\n34#2,6:1756\n119#2:1762\n117#2,2:1764\n34#2,6:1766\n119#2:1772\n117#2,2:1773\n34#2,6:1775\n119#2:1781\n117#2,2:1782\n34#2,6:1784\n119#2:1790\n117#2,2:1791\n34#2,6:1793\n119#2:1799\n117#2,2:1800\n34#2,6:1802\n119#2:1808\n117#2,2:1809\n34#2,6:1811\n119#2:1817\n117#2,2:1818\n34#2,6:1820\n119#2:1826\n117#2,2:1827\n34#2,6:1829\n119#2:1835\n117#2,2:1836\n34#2,6:1838\n119#2:1844\n117#2,2:1845\n34#2,6:1847\n119#2:1853\n563#2,2:1854\n34#2,6:1856\n565#2:1862\n117#2,2:1863\n34#2,6:1865\n119#2:1871\n117#2,2:1872\n34#2,6:1874\n119#2:1880\n1#3:1763\n49#4:1881\n68#4:1882\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldMeasurePolicy\n*L\n833#1:1664,2\n833#1:1666,6\n833#1:1672\n840#1:1673,2\n840#1:1675,6\n840#1:1681\n848#1:1682,2\n848#1:1684,6\n848#1:1690\n856#1:1691,2\n856#1:1693,6\n856#1:1699\n862#1:1700,2\n862#1:1702,6\n862#1:1708\n882#1:1709,2\n882#1:1711,6\n882#1:1717\n899#1:1718,2\n899#1:1720,6\n899#1:1726\n905#1:1727,2\n905#1:1729,6\n905#1:1735\n961#1:1736,2\n961#1:1738,6\n961#1:1744\n1069#1:1745,2\n1069#1:1747,6\n1069#1:1753\n1072#1:1754,2\n1072#1:1756,6\n1072#1:1762\n1076#1:1764,2\n1076#1:1766,6\n1076#1:1772\n1080#1:1773,2\n1080#1:1775,6\n1080#1:1781\n1084#1:1782,2\n1084#1:1784,6\n1084#1:1790\n1088#1:1791,2\n1088#1:1793,6\n1088#1:1799\n1092#1:1800,2\n1092#1:1802,6\n1092#1:1808\n1114#1:1809,2\n1114#1:1811,6\n1114#1:1817\n1124#1:1818,2\n1124#1:1820,6\n1124#1:1826\n1134#1:1827,2\n1134#1:1829,6\n1134#1:1835\n1139#1:1836,2\n1139#1:1838,6\n1139#1:1844\n1150#1:1845,2\n1150#1:1847,6\n1150#1:1853\n1161#1:1854,2\n1161#1:1856,6\n1161#1:1862\n1164#1:1863,2\n1164#1:1865,6\n1164#1:1871\n1169#1:1872,2\n1169#1:1874,6\n1169#1:1880\n1223#1:1881\n1243#1:1882\n*E\n"})
final class cg implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final vf labelPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k1 labelProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 paddingValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float minimizedLabelHalfHeight;

    public /* synthetic */ cg(boolean z5, vf vfVar, k1 k1Var, s2 s2Var, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, vfVar, k1Var, s2Var, f6);
    }

    private final int h(d dVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, long j6, boolean z5, float f6) {
        int iR1 = dVar.r1(h.h(this.paddingValues.getTop() + this.paddingValues.getBottom())) + ((i7 <= 0 || z5) ? 0 : Math.max(dVar.r1(h.h(this.minimizedLabelHalfHeight * 2)), c.c(0, i7, c0.f18208a.a().a(f6)))) + ComparisonsKt.maxOf(i6, new int[]{i12, i10, i11, z5 ? 0 : c.c(i7, 0, f6)});
        if (!z5) {
            i7 = 0;
        }
        return x3.c.f(j6, i7 + Math.max(i8, Math.max(i9, iR1)) + i13);
    }

    private final int l(int leadingWidth, int trailingWidth, int prefixWidth, int suffixWidth, int textFieldWidth, int labelWidth, int placeholderWidth, long constraints) {
        int i6 = prefixWidth + suffixWidth;
        return x3.c.g(constraints, leadingWidth + Math.max(textFieldWidth + i6, Math.max(placeholderWidth + i6, labelWidth)) + trailingWidth);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int m(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        int i7;
        int iD;
        int iIntValue;
        n nVar2;
        int iIntValue2;
        n nVar3;
        n nVar4;
        int iD2;
        int i8;
        n nVar5;
        int iIntValue3;
        int i9;
        n nVar6;
        n nVar7;
        List<? extends n> list2 = list;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                nVar = null;
                break;
            }
            nVar = list.get(i10);
            if (Intrinsics.areEqual(p1.b(nVar), "Leading")) {
                break;
            }
            i10++;
        }
        n nVar8 = nVar;
        if (nVar8 != null) {
            i7 = i6;
            iD = p1.d(i7, nVar8.t0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(nVar8, Integer.valueOf(i7))).intValue();
        } else {
            i7 = i6;
            iD = i7;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                nVar2 = null;
                break;
            }
            nVar2 = list.get(i11);
            if (Intrinsics.areEqual(p1.b(nVar2), "Trailing")) {
                break;
            }
            i11++;
        }
        n nVar9 = nVar2;
        if (nVar9 != null) {
            iD = p1.d(iD, nVar9.t0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(nVar9, Integer.valueOf(i7))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                nVar3 = null;
                break;
            }
            nVar3 = list.get(i12);
            if (Intrinsics.areEqual(p1.b(nVar3), "Label")) {
                break;
            }
            i12++;
        }
        n nVar10 = nVar3;
        int iIntValue4 = nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(iD))).intValue() : 0;
        int size4 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                nVar4 = null;
                break;
            }
            nVar4 = list.get(i13);
            if (Intrinsics.areEqual(p1.b(nVar4), "Prefix")) {
                break;
            }
            i13++;
        }
        n nVar11 = nVar4;
        if (nVar11 != null) {
            int iIntValue5 = ((Number) function2.invoke(nVar11, Integer.valueOf(iD))).intValue();
            int iD3 = p1.d(iD, nVar11.t0(Integer.MAX_VALUE));
            i8 = iIntValue5;
            iD2 = iD3;
        } else {
            iD2 = iD;
            i8 = 0;
        }
        int size5 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                nVar5 = null;
                break;
            }
            nVar5 = list.get(i14);
            if (Intrinsics.areEqual(p1.b(nVar5), "Suffix")) {
                break;
            }
            i14++;
        }
        n nVar12 = nVar5;
        if (nVar12 != null) {
            iIntValue3 = ((Number) function2.invoke(nVar12, Integer.valueOf(iD2))).intValue();
            iD2 = p1.d(iD2, nVar12.t0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size6 = list2.size();
        for (int i15 = 0; i15 < size6; i15++) {
            n nVar13 = list.get(i15);
            if (Intrinsics.areEqual(p1.b(nVar13), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(nVar13, Integer.valueOf(iD2))).intValue();
                List<? extends n> list3 = list;
                int size7 = list3.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size7) {
                        i9 = iIntValue6;
                        nVar6 = null;
                        break;
                    }
                    nVar6 = list.get(i16);
                    i9 = iIntValue6;
                    if (Intrinsics.areEqual(p1.b(nVar6), "Hint")) {
                        break;
                    }
                    i16++;
                    iIntValue6 = i9;
                }
                n nVar14 = nVar6;
                int iIntValue7 = nVar14 != null ? ((Number) function2.invoke(nVar14, Integer.valueOf(iD2))).intValue() : 0;
                int size8 = list3.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size8) {
                        nVar7 = null;
                        break;
                    }
                    nVar7 = list.get(i17);
                    if (Intrinsics.areEqual(p1.b(nVar7), "Supporting")) {
                        break;
                    }
                    i17++;
                }
                n nVar15 = nVar7;
                return h(oVar, i9, iIntValue4, iIntValue, iIntValue2, i8, iIntValue3, iIntValue7, nVar15 != null ? ((Number) function2.invoke(nVar15, Integer.valueOf(i7))).intValue() : 0, x3.c.b(0, 0, 0, 0, 15, null), this.labelPosition instanceof vf.a, this.labelProgress.invoke());
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int n(List<? extends n> measurables, int height, Function2<? super n, ? super Integer, Integer> intrinsicMeasurer) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        n nVar5;
        n nVar6;
        int size = measurables.size();
        for (int i6 = 0; i6 < size; i6++) {
            n nVar7 = measurables.get(i6);
            if (Intrinsics.areEqual(p1.b(nVar7), "TextField")) {
                int iIntValue = ((Number) intrinsicMeasurer.invoke(nVar7, Integer.valueOf(height))).intValue();
                List<? extends n> list = measurables;
                int size2 = list.size();
                int i7 = 0;
                while (true) {
                    nVar = null;
                    if (i7 >= size2) {
                        nVar2 = null;
                        break;
                    }
                    nVar2 = measurables.get(i7);
                    if (Intrinsics.areEqual(p1.b(nVar2), "Label")) {
                        break;
                    }
                    i7++;
                }
                n nVar8 = nVar2;
                int iIntValue2 = nVar8 != null ? ((Number) intrinsicMeasurer.invoke(nVar8, Integer.valueOf(height))).intValue() : 0;
                int size3 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size3) {
                        nVar3 = null;
                        break;
                    }
                    nVar3 = measurables.get(i8);
                    if (Intrinsics.areEqual(p1.b(nVar3), "Trailing")) {
                        break;
                    }
                    i8++;
                }
                n nVar9 = nVar3;
                int iIntValue3 = nVar9 != null ? ((Number) intrinsicMeasurer.invoke(nVar9, Integer.valueOf(height))).intValue() : 0;
                int size4 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size4) {
                        nVar4 = null;
                        break;
                    }
                    nVar4 = measurables.get(i9);
                    if (Intrinsics.areEqual(p1.b(nVar4), "Prefix")) {
                        break;
                    }
                    i9++;
                }
                n nVar10 = nVar4;
                int iIntValue4 = nVar10 != null ? ((Number) intrinsicMeasurer.invoke(nVar10, Integer.valueOf(height))).intValue() : 0;
                int size5 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size5) {
                        nVar5 = null;
                        break;
                    }
                    nVar5 = measurables.get(i10);
                    if (Intrinsics.areEqual(p1.b(nVar5), "Suffix")) {
                        break;
                    }
                    i10++;
                }
                n nVar11 = nVar5;
                int iIntValue5 = nVar11 != null ? ((Number) intrinsicMeasurer.invoke(nVar11, Integer.valueOf(height))).intValue() : 0;
                int size6 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size6) {
                        nVar6 = null;
                        break;
                    }
                    nVar6 = measurables.get(i11);
                    if (Intrinsics.areEqual(p1.b(nVar6), "Leading")) {
                        break;
                    }
                    i11++;
                }
                n nVar12 = nVar6;
                int iIntValue6 = nVar12 != null ? ((Number) intrinsicMeasurer.invoke(nVar12, Integer.valueOf(height))).intValue() : 0;
                int size7 = list.size();
                for (int i12 = 0; i12 < size7; i12++) {
                    n nVar13 = measurables.get(i12);
                    if (Intrinsics.areEqual(p1.b(nVar13), "Hint")) {
                        nVar = nVar13;
                        break;
                    }
                }
                n nVar14 = nVar;
                return l(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, nVar14 != null ? ((Number) intrinsicMeasurer.invoke(nVar14, Integer.valueOf(height))).intValue() : 0, x3.c.b(0, 0, 0, 0, 15, null));
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(n nVar, int i6) {
        return nVar.X(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(n nVar, int i6) {
        return nVar.t0(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Ref.ObjectRef objectRef, boolean z5, cg cgVar, int i6, int i7, m mVar, int i8, int i9, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, v vVar6, v vVar7, v vVar8, float f6, v.a aVar) {
        m mVar2;
        int iR1;
        int i10;
        if (objectRef.element != null) {
            if (z5) {
                mVar2 = mVar;
                i10 = 0;
            } else {
                if (cgVar.singleLine) {
                    iR1 = e.INSTANCE.i().a(((v) objectRef.element).getHeight(), i6);
                    mVar2 = mVar;
                } else {
                    mVar2 = mVar;
                    iR1 = i7 + mVar2.r1(cgVar.minimizedLabelHalfHeight);
                }
                i10 = iR1;
            }
            int i11 = z5 ? 0 : i7;
            Object obj = objectRef.element;
            cgVar.t(aVar, i8, i9, vVar, (v) obj, vVar2, vVar3, vVar4, vVar5, vVar6, vVar7, vVar8, i10, i11, z5, f6, i7 + (z5 ? 0 : ((v) obj).getHeight()), mVar2.getLayoutDirection());
        } else {
            cgVar.u(aVar, i8, i9, vVar, vVar2, vVar3, vVar4, vVar5, vVar6, vVar7, vVar8, mVar.getDensity());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(n nVar, int i6) {
        return nVar.m0(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(n nVar, int i6) {
        return nVar.s0(i6);
    }

    private final void t(v.a aVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, v vVar6, v vVar7, v vVar8, v vVar9, int i8, int i9, boolean z5, float f6, int i10, t tVar) {
        int height = z5 ? vVar2.getHeight() : 0;
        v.a.K(aVar, vVar8, 0, height, 0.0f, 4, null);
        int iA = (i7 - p1.a(vVar9)) - (z5 ? vVar2.getHeight() : 0);
        if (vVar4 != null) {
            v.a.Q(aVar, vVar4, 0, height + e.INSTANCE.i().a(vVar4.getHeight(), iA), 0.0f, 4, null);
        }
        int iC = c.c(i8, i9, f6);
        if (z5) {
            v.a.K(aVar, vVar2, p2.H(this.labelPosition).a(vVar2.getWidth(), i6, tVar), iC, 0.0f, 4, null);
        } else {
            int iC2 = tVar == t.Ltr ? p1.c(vVar4) : p1.c(vVar5);
            v.a.K(aVar, vVar2, c.c(p2.D(this.labelPosition).a(vVar2.getWidth(), (i6 - p1.c(vVar4)) - p1.c(vVar5), tVar) + iC2, p2.H(this.labelPosition).a(vVar2.getWidth(), (i6 - p1.c(vVar4)) - p1.c(vVar5), tVar) + iC2, f6), iC, 0.0f, 4, null);
        }
        if (vVar6 != null) {
            v.a.Q(aVar, vVar6, p1.c(vVar4), height + i10, 0.0f, 4, null);
        }
        int iC3 = p1.c(vVar4) + p1.c(vVar6);
        int i11 = height + i10;
        v.a.Q(aVar, vVar, iC3, i11, 0.0f, 4, null);
        if (vVar3 != null) {
            v.a.Q(aVar, vVar3, iC3, i11, 0.0f, 4, null);
        }
        if (vVar7 != null) {
            v.a.Q(aVar, vVar7, (i6 - p1.c(vVar5)) - vVar7.getWidth(), i11, 0.0f, 4, null);
        }
        if (vVar5 != null) {
            v.a.Q(aVar, vVar5, i6 - vVar5.getWidth(), height + e.INSTANCE.i().a(vVar5.getHeight(), iA), 0.0f, 4, null);
        }
        if (vVar9 != null) {
            v.a.Q(aVar, vVar9, 0, height + iA, 0.0f, 4, null);
        }
    }

    private final void u(v.a aVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, v vVar6, v vVar7, v vVar8, float f6) {
        v.a.M(aVar, vVar7, x3.n.INSTANCE.b(), 0.0f, 2, null);
        int iA = i7 - p1.a(vVar8);
        int iRoundToInt = MathKt.roundToInt(this.paddingValues.getTop() * f6);
        if (vVar3 != null) {
            v.a.Q(aVar, vVar3, 0, e.INSTANCE.i().a(vVar3.getHeight(), iA), 0.0f, 4, null);
        }
        if (vVar5 != null) {
            v.a.Q(aVar, vVar5, p1.c(vVar3), v(this, iA, iRoundToInt, vVar5), 0.0f, 4, null);
        }
        int iC = p1.c(vVar5) + p1.c(vVar3);
        v.a.Q(aVar, vVar, iC, v(this, iA, iRoundToInt, vVar), 0.0f, 4, null);
        if (vVar2 != null) {
            v.a.Q(aVar, vVar2, iC, v(this, iA, iRoundToInt, vVar2), 0.0f, 4, null);
        }
        if (vVar6 != null) {
            v.a.Q(aVar, vVar6, (i6 - p1.c(vVar4)) - vVar6.getWidth(), v(this, iA, iRoundToInt, vVar6), 0.0f, 4, null);
        }
        if (vVar4 != null) {
            v.a.Q(aVar, vVar4, i6 - vVar4.getWidth(), e.INSTANCE.i().a(vVar4.getHeight(), iA), 0.0f, 4, null);
        }
        if (vVar8 != null) {
            v.a.Q(aVar, vVar8, 0, iA, 0.0f, 4, null);
        }
    }

    private static final int v(cg cgVar, int i6, int i7, v vVar) {
        return cgVar.singleLine ? e.INSTANCE.i().a(vVar.getHeight(), i6) : i7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull final m mVar, @NotNull List<? extends x2.c0> list, long j6) throws KotlinNothingValueException {
        x2.c0 c0Var;
        x2.c0 c0Var2;
        long j7;
        v vVarU0;
        x2.c0 c0Var3;
        x2.c0 c0Var4;
        x2.c0 c0Var5;
        int iM0;
        x2.c0 c0Var6;
        int i6;
        x2.c0 c0Var7;
        x2.c0 c0Var8;
        long j8;
        final float fInvoke = this.labelProgress.invoke();
        int iR1 = mVar.r1(this.paddingValues.getTop());
        int iR2 = mVar.r1(this.paddingValues.getBottom());
        long jD = x3.b.d(j6, 0, 0, 0, 0, 10, null);
        List<? extends x2.c0> list2 = list;
        int size = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                c0Var = null;
                break;
            }
            c0Var = list.get(i7);
            if (Intrinsics.areEqual(i.a(c0Var), "Leading")) {
                break;
            }
            i7++;
        }
        x2.c0 c0Var9 = c0Var;
        v vVarU1 = c0Var9 != null ? c0Var9.u0(jD) : null;
        int iC = p1.c(vVarU1);
        int iMax = Math.max(0, p1.a(vVarU1));
        int size2 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                c0Var2 = null;
                break;
            }
            c0Var2 = list.get(i8);
            if (Intrinsics.areEqual(i.a(c0Var2), "Trailing")) {
                break;
            }
            i8++;
        }
        x2.c0 c0Var10 = c0Var2;
        if (c0Var10 != null) {
            j7 = jD;
            vVarU0 = c0Var10.u0(x3.c.j(j7, -iC, 0, 2, null));
        } else {
            j7 = jD;
            vVarU0 = null;
        }
        int iC2 = iC + p1.c(vVarU0);
        int iMax2 = Math.max(iMax, p1.a(vVarU0));
        int size3 = list2.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size3) {
                c0Var3 = null;
                break;
            }
            c0Var3 = list.get(i9);
            if (Intrinsics.areEqual(i.a(c0Var3), "Prefix")) {
                break;
            }
            i9++;
        }
        x2.c0 c0Var11 = c0Var3;
        v vVarU2 = c0Var11 != null ? c0Var11.u0(x3.c.j(j7, -iC2, 0, 2, null)) : null;
        int iC3 = iC2 + p1.c(vVarU2);
        int iMax3 = Math.max(iMax2, p1.a(vVarU2));
        int size4 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size4) {
                c0Var4 = null;
                break;
            }
            c0Var4 = list.get(i10);
            if (Intrinsics.areEqual(i.a(c0Var4), "Suffix")) {
                break;
            }
            i10++;
        }
        x2.c0 c0Var12 = c0Var4;
        v vVarU3 = c0Var12 != null ? c0Var12.u0(x3.c.j(j7, -iC3, 0, 2, null)) : null;
        int iC4 = iC3 + p1.c(vVarU3);
        int iMax4 = Math.max(iMax3, p1.a(vVarU3));
        boolean z5 = this.labelPosition instanceof vf.a;
        int size5 = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size5) {
                c0Var5 = null;
                break;
            }
            c0Var5 = list.get(i11);
            if (Intrinsics.areEqual(i.a(c0Var5), "Label")) {
                break;
            }
            i11++;
        }
        x2.c0 c0Var13 = c0Var5;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z5) {
            iM0 = c0Var13 != null ? c0Var13.m0(x3.b.n(j6)) : 0;
        } else {
            objectRef.element = c0Var13 != null ? c0Var13.u0(x3.c.i(j7, -iC4, -iR2)) : null;
            iM0 = 0;
        }
        int size6 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size6) {
                c0Var6 = c0Var13;
                i6 = iR2;
                c0Var7 = null;
                break;
            }
            c0Var7 = list.get(i12);
            c0Var6 = c0Var13;
            i6 = iR2;
            if (Intrinsics.areEqual(i.a(c0Var7), "Supporting")) {
                break;
            }
            i12++;
            c0Var13 = c0Var6;
            iR2 = i6;
        }
        x2.c0 c0Var14 = c0Var7;
        int iM1 = c0Var14 != null ? c0Var14.m0(x3.b.n(j6)) : 0;
        int iA = p1.a((v) objectRef.element) + iM0 + iR1;
        long jI = x3.c.i(x3.b.d(j6, 0, 0, 0, 0, 11, null), -iC4, ((-iA) - i6) - iM1);
        int size7 = list2.size();
        int i13 = 0;
        while (i13 < size7) {
            x2.c0 c0Var15 = list.get(i13);
            int i14 = size7;
            if (Intrinsics.areEqual(i.a(c0Var15), "TextField")) {
                final v vVarU4 = c0Var15.u0(jI);
                long jD2 = x3.b.d(jI, 0, 0, 0, 0, 14, null);
                List<? extends x2.c0> list3 = list;
                int size8 = list3.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size8) {
                        c0Var8 = null;
                        break;
                    }
                    c0Var8 = list.get(i15);
                    int i16 = size8;
                    if (Intrinsics.areEqual(i.a(c0Var8), "Hint")) {
                        break;
                    }
                    i15++;
                    size8 = i16;
                }
                x2.c0 c0Var16 = c0Var8;
                v vVarU5 = c0Var16 != null ? c0Var16.u0(jD2) : null;
                int iMax5 = Math.max(iMax4, Math.max(p1.a(vVarU4), p1.a(vVarU5)) + iA + i6);
                boolean z6 = z5;
                long j9 = j7;
                final int i17 = iR1;
                x2.c0 c0Var17 = c0Var6;
                final int iL = l(p1.c(vVarU1), p1.c(vVarU0), p1.c(vVarU2), p1.c(vVarU3), vVarU4.getWidth(), p1.c((v) objectRef.element), p1.c(vVarU5), j6);
                if (z6) {
                    j8 = j9;
                    objectRef.element = c0Var17 != null ? c0Var17.u0(x3.b.d(j8, 0, iL, 0, iM0, 5, null)) : null;
                } else {
                    j8 = j9;
                }
                final v vVarU6 = c0Var14 != null ? c0Var14.u0(x3.b.d(x3.c.j(j8, 0, -iMax5, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA2 = p1.a(vVarU6);
                boolean z7 = z6;
                int iH = h(mVar, vVarU4.getHeight(), p1.a((v) objectRef.element), p1.a(vVarU1), p1.a(vVarU0), p1.a(vVarU2), p1.a(vVarU3), p1.a(vVarU5), p1.a(vVarU6), j6, z7, fInvoke);
                final int iA3 = (iH - iA2) - (z7 ? p1.a((v) objectRef.element) : 0);
                int size9 = list3.size();
                int i18 = 0;
                while (i18 < size9) {
                    x2.c0 c0Var18 = list.get(i18);
                    if (Intrinsics.areEqual(i.a(c0Var18), "Container")) {
                        final v vVarU7 = c0Var18.u0(x3.c.a(iL != Integer.MAX_VALUE ? iL : 0, iL, iA3 != Integer.MAX_VALUE ? iA3 : 0, iA3));
                        final int i19 = iH;
                        final boolean z8 = z7;
                        final v vVar = vVarU1;
                        final v vVar2 = vVarU0;
                        final v vVar3 = vVarU2;
                        final v vVar4 = vVarU3;
                        final v vVar5 = vVarU5;
                        return m.s1(mVar, iL, i19, null, new Function1() { // from class: i1.zf
                            public final Object invoke(Object obj) {
                                return cg.q(objectRef, z8, this, iA3, i17, mVar, iL, i19, vVarU4, vVar5, vVar, vVar2, vVar3, vVar4, vVarU7, vVarU6, fInvoke, (v.a) obj);
                            }
                        }, 4, null);
                    }
                    i18++;
                    iH = iH;
                    z7 = z7;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i13++;
            size7 = i14;
            j7 = j7;
            z5 = z5;
            jI = jI;
            iR1 = iR1;
            c0Var6 = c0Var6;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return n(list, i6, new Function2() { // from class: i1.yf
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(cg.p((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return m(oVar, list, i6, new Function2() { // from class: i1.ag
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(cg.r((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return n(list, i6, new Function2() { // from class: i1.xf
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(cg.s((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return m(oVar, list, i6, new Function2() { // from class: i1.bg
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(cg.o((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    private cg(boolean z5, vf vfVar, k1 k1Var, s2 s2Var, float f6) {
        this.singleLine = z5;
        this.labelPosition = vfVar;
        this.labelProgress = k1Var;
        this.paddingValues = s2Var;
        this.minimizedLabelHalfHeight = f6;
    }
}
