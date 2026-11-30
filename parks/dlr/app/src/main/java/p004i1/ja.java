package p004i1;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import b2.e;
import h2.k;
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
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import x2.c0;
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
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u001a\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001d\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ[\u0010)\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*Jk\u00104\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b4\u00105J¡\u0001\u0010F\u001a\u00020\u0004*\u0002062\u0006\u00107\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u0001082\b\u0010:\u001a\u0004\u0018\u0001082\b\u0010;\u001a\u0004\u0018\u0001082\b\u0010<\u001a\u0004\u0018\u0001082\u0006\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u0001082\u0006\u0010@\u001a\u0002082\b\u0010A\u001a\u0004\u0018\u0001082\u0006\u0010B\u001a\u00020(2\u0006\u0010D\u001a\u00020C2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(2\u0006\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bF\u0010GJ)\u0010K\u001a\u00020J*\u00020H2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020I0\u00132\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\bK\u0010LJ)\u0010M\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bO\u0010NJ)\u0010P\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bP\u0010NJ)\u0010Q\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bQ\u0010NR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Li1/ja;", "Lx2/d0;", "Lkotlin/Function1;", "Lh2/k;", "", "onLabelMeasured", "", "singleLine", "Li1/vf;", "labelPosition", "Lj1/k1;", "labelProgress", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "Lx3/h;", "horizontalIconPadding", "<init>", "(Lkotlin/jvm/functions/Function1;ZLi1/vf;Lj1/k1;Landroidx/compose/foundation/layout/s2;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx2/o;", "", "Lx2/n;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "n", "(Lx2/o;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "m", "Lx3/d;", "leadingPlaceableWidth", "trailingPlaceableWidth", "prefixPlaceableWidth", "suffixPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "Lx3/b;", "constraints", "", "l", "(Lx3/d;IIIIIIIJF)I", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "textFieldHeight", "labelHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "h", "(Lx3/d;IIIIIIIIJZF)I", "Landroidx/compose/ui/layout/v$a;", "totalHeight", "Landroidx/compose/ui/layout/v;", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "containerPlaceable", "supportingPlaceable", "density", "Lx3/t;", "layoutDirection", "iconPadding", "t", "(Landroidx/compose/ui/layout/v$a;IILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;FLx3/t;ZFF)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "k", "(Lx2/o;Ljava/util/List;I)I", "i", "d", "j", "a", "Lkotlin/jvm/functions/Function1;", "b", "Z", "Li1/vf;", "Lj1/k1;", "e", "Landroidx/compose/foundation/layout/s2;", "f", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1438:1\n117#2,2:1439\n34#2,6:1441\n119#2:1447\n117#2,2:1448\n34#2,6:1450\n119#2:1456\n117#2,2:1457\n34#2,6:1459\n119#2:1465\n117#2,2:1466\n34#2,6:1468\n119#2:1474\n117#2,2:1475\n34#2,6:1477\n119#2:1483\n117#2,2:1489\n34#2,6:1491\n119#2:1497\n563#2,2:1498\n34#2,6:1500\n565#2:1506\n117#2,2:1507\n34#2,6:1509\n119#2:1515\n563#2,2:1520\n34#2,6:1522\n565#2:1528\n563#2,2:1529\n34#2,6:1531\n565#2:1537\n117#2,2:1538\n34#2,6:1540\n119#2:1546\n117#2,2:1547\n34#2,6:1549\n119#2:1555\n117#2,2:1556\n34#2,6:1558\n119#2:1564\n117#2,2:1565\n34#2,6:1567\n119#2:1573\n117#2,2:1574\n34#2,6:1576\n119#2:1582\n117#2,2:1583\n34#2,6:1585\n119#2:1591\n117#2,2:1592\n34#2,6:1594\n119#2:1600\n117#2,2:1601\n34#2,6:1603\n119#2:1609\n117#2,2:1610\n34#2,6:1612\n119#2:1618\n117#2,2:1619\n34#2,6:1621\n119#2:1627\n117#2,2:1628\n34#2,6:1630\n119#2:1636\n563#2,2:1637\n34#2,6:1639\n565#2:1645\n117#2,2:1646\n34#2,6:1648\n119#2:1654\n117#2,2:1655\n34#2,6:1657\n119#2:1663\n1#3:1484\n33#4:1485\n33#4:1516\n53#5,3:1486\n53#5,3:1517\n49#6:1664\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldMeasurePolicy\n*L\n819#1:1439,2\n819#1:1441,6\n819#1:1447\n826#1:1448,2\n826#1:1450,6\n826#1:1456\n834#1:1457,2\n834#1:1459,6\n834#1:1465\n842#1:1466,2\n842#1:1468,6\n842#1:1474\n849#1:1475,2\n849#1:1477,6\n849#1:1483\n881#1:1489,2\n881#1:1491,6\n881#1:1497\n907#1:1498,2\n907#1:1500,6\n907#1:1506\n913#1:1507,2\n913#1:1509,6\n913#1:1515\n974#1:1520,2\n974#1:1522,6\n974#1:1528\n1047#1:1529,2\n1047#1:1531,6\n1047#1:1537\n1050#1:1538,2\n1050#1:1540,6\n1050#1:1546\n1054#1:1547,2\n1054#1:1549,6\n1054#1:1555\n1058#1:1556,2\n1058#1:1558,6\n1058#1:1564\n1062#1:1565,2\n1062#1:1567,6\n1062#1:1573\n1066#1:1574,2\n1066#1:1576,6\n1066#1:1582\n1070#1:1583,2\n1070#1:1585,6\n1070#1:1591\n1094#1:1592,2\n1094#1:1594,6\n1094#1:1600\n1104#1:1601,2\n1104#1:1603,6\n1104#1:1609\n1115#1:1610,2\n1115#1:1612,6\n1115#1:1618\n1120#1:1619,2\n1120#1:1621,6\n1120#1:1627\n1131#1:1628,2\n1131#1:1630,6\n1131#1:1636\n1142#1:1637,2\n1142#1:1639,6\n1142#1:1645\n1146#1:1646,2\n1146#1:1648,6\n1146#1:1654\n1151#1:1655,2\n1151#1:1657,6\n1151#1:1663\n870#1:1485\n943#1:1516\n870#1:1486,3\n943#1:1517,3\n1196#1:1664\n*E\n"})
final class ja implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<k, Unit> onLabelMeasured;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final vf labelPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k1 labelProgress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 paddingValues;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float horizontalIconPadding;

    public /* synthetic */ ja(Function1 function1, boolean z5, vf vfVar, k1 k1Var, s2 s2Var, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, z5, vfVar, k1Var, s2Var, f6);
    }

    private final int h(d dVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, long j6, boolean z5, float f6) {
        int iMaxOf = ComparisonsKt.maxOf(i10, new int[]{i12, i8, i9, z5 ? 0 : c.c(i11, 0, f6)});
        float fT1 = dVar.T1(this.paddingValues.getTop());
        if (!z5) {
            fT1 = c.b(fT1, Math.max(fT1, i11 / 2.0f), f6);
        }
        float fT2 = fT1 + iMaxOf + dVar.T1(this.paddingValues.getBottom());
        if (!z5) {
            i11 = 0;
        }
        return x3.c.f(j6, i11 + Math.max(i6, Math.max(i7, MathKt.roundToInt(fT2))) + i13);
    }

    private final int l(d dVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j6, float f6) {
        int i13 = i8 + i9;
        int iMax = i6 + Math.max(i10 + i13, Math.max(i12 + i13, c.c(i11, 0, f6))) + i7;
        s2 s2Var = this.paddingValues;
        t tVar = t.Ltr;
        return x3.c.g(j6, Math.max(iMax, MathKt.roundToInt((i11 + dVar.T1(h.h(s2Var.c(tVar) + this.paddingValues.b(tVar)))) * f6)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int m(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        int iD;
        int iIntValue;
        n nVar2;
        int iIntValue2;
        n nVar3;
        n nVar4;
        int iIntValue3;
        n nVar5;
        int iIntValue4;
        int i7;
        n nVar6;
        n nVar7;
        ja jaVar = this;
        float fInvoke = jaVar.labelProgress.invoke();
        List<? extends n> list2 = list;
        int size = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                nVar = null;
                break;
            }
            nVar = list.get(i8);
            if (Intrinsics.areEqual(p1.b(nVar), "Leading")) {
                break;
            }
            i8++;
        }
        n nVar8 = nVar;
        if (nVar8 != null) {
            iD = p1.d(i6, nVar8.t0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(nVar8, Integer.valueOf(i6))).intValue();
        } else {
            iD = i6;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size2) {
                nVar2 = null;
                break;
            }
            nVar2 = list.get(i9);
            if (Intrinsics.areEqual(p1.b(nVar2), "Trailing")) {
                break;
            }
            i9++;
        }
        n nVar9 = nVar2;
        if (nVar9 != null) {
            iD = p1.d(iD, nVar9.t0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(nVar9, Integer.valueOf(i6))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                nVar3 = null;
                break;
            }
            nVar3 = list.get(i10);
            if (Intrinsics.areEqual(p1.b(nVar3), "Label")) {
                break;
            }
            i10++;
        }
        n nVar10 = nVar3;
        int iIntValue5 = nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(c.c(iD, i6, fInvoke)))).intValue() : 0;
        int size4 = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size4) {
                nVar4 = null;
                break;
            }
            nVar4 = list.get(i11);
            if (Intrinsics.areEqual(p1.b(nVar4), "Prefix")) {
                break;
            }
            i11++;
        }
        n nVar11 = nVar4;
        if (nVar11 != null) {
            iIntValue3 = ((Number) function2.invoke(nVar11, Integer.valueOf(iD))).intValue();
            iD = p1.d(iD, nVar11.t0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size5) {
                nVar5 = null;
                break;
            }
            nVar5 = list.get(i12);
            if (Intrinsics.areEqual(p1.b(nVar5), "Suffix")) {
                break;
            }
            i12++;
        }
        n nVar12 = nVar5;
        if (nVar12 != null) {
            iIntValue4 = ((Number) function2.invoke(nVar12, Integer.valueOf(iD))).intValue();
            iD = p1.d(iD, nVar12.t0(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i13 = 0;
        while (i13 < size6) {
            n nVar13 = list.get(i13);
            if (Intrinsics.areEqual(p1.b(nVar13), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(nVar13, Integer.valueOf(iD))).intValue();
                List<? extends n> list3 = list;
                int size7 = list3.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size7) {
                        i7 = iIntValue6;
                        nVar6 = null;
                        break;
                    }
                    nVar6 = list.get(i14);
                    i7 = iIntValue6;
                    if (Intrinsics.areEqual(p1.b(nVar6), "Hint")) {
                        break;
                    }
                    i14++;
                    iIntValue6 = i7;
                }
                n nVar14 = nVar6;
                int iIntValue7 = nVar14 != null ? ((Number) function2.invoke(nVar14, Integer.valueOf(iD))).intValue() : 0;
                int size8 = list3.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size8) {
                        nVar7 = null;
                        break;
                    }
                    nVar7 = list.get(i15);
                    if (Intrinsics.areEqual(p1.b(nVar7), "Supporting")) {
                        break;
                    }
                    i15++;
                }
                n nVar15 = nVar7;
                return jaVar.h(oVar, iIntValue, iIntValue2, iIntValue3, iIntValue4, i7, iIntValue5, iIntValue7, nVar15 != null ? ((Number) function2.invoke(nVar15, Integer.valueOf(i6))).intValue() : 0, x3.c.b(0, 0, 0, 0, 15, null), jaVar.labelPosition instanceof vf.a, fInvoke);
            }
            i13++;
            iIntValue5 = iIntValue5;
            jaVar = this;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int n(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        n nVar5;
        n nVar6;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            n nVar7 = list.get(i7);
            if (Intrinsics.areEqual(p1.b(nVar7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(nVar7, Integer.valueOf(i6))).intValue();
                List<? extends n> list2 = list;
                int size2 = list2.size();
                int i8 = 0;
                while (true) {
                    nVar = null;
                    if (i8 >= size2) {
                        nVar2 = null;
                        break;
                    }
                    nVar2 = list.get(i8);
                    if (Intrinsics.areEqual(p1.b(nVar2), "Label")) {
                        break;
                    }
                    i8++;
                }
                n nVar8 = nVar2;
                int iIntValue2 = nVar8 != null ? ((Number) function2.invoke(nVar8, Integer.valueOf(i6))).intValue() : 0;
                int size3 = list2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size3) {
                        nVar3 = null;
                        break;
                    }
                    nVar3 = list.get(i9);
                    if (Intrinsics.areEqual(p1.b(nVar3), "Trailing")) {
                        break;
                    }
                    i9++;
                }
                n nVar9 = nVar3;
                int iIntValue3 = nVar9 != null ? ((Number) function2.invoke(nVar9, Integer.valueOf(i6))).intValue() : 0;
                int size4 = list2.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size4) {
                        nVar4 = null;
                        break;
                    }
                    nVar4 = list.get(i10);
                    if (Intrinsics.areEqual(p1.b(nVar4), "Leading")) {
                        break;
                    }
                    i10++;
                }
                n nVar10 = nVar4;
                int iIntValue4 = nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(i6))).intValue() : 0;
                int size5 = list2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size5) {
                        nVar5 = null;
                        break;
                    }
                    nVar5 = list.get(i11);
                    if (Intrinsics.areEqual(p1.b(nVar5), "Prefix")) {
                        break;
                    }
                    i11++;
                }
                n nVar11 = nVar5;
                int iIntValue5 = nVar11 != null ? ((Number) function2.invoke(nVar11, Integer.valueOf(i6))).intValue() : 0;
                int size6 = list2.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size6) {
                        nVar6 = null;
                        break;
                    }
                    nVar6 = list.get(i12);
                    if (Intrinsics.areEqual(p1.b(nVar6), "Suffix")) {
                        break;
                    }
                    i12++;
                }
                n nVar12 = nVar6;
                int iIntValue6 = nVar12 != null ? ((Number) function2.invoke(nVar12, Integer.valueOf(i6))).intValue() : 0;
                int size7 = list2.size();
                for (int i13 = 0; i13 < size7; i13++) {
                    n nVar13 = list.get(i13);
                    if (Intrinsics.areEqual(p1.b(nVar13), "Hint")) {
                        nVar = nVar13;
                        break;
                    }
                }
                n nVar14 = nVar;
                return l(oVar, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, nVar14 != null ? ((Number) function2.invoke(nVar14, Integer.valueOf(i6))).intValue() : 0, x3.c.b(0, 0, 0, 0, 15, null), this.labelProgress.invoke());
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
    public static final Unit q(ja jaVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, Ref.ObjectRef objectRef, v vVar6, v vVar7, v vVar8, m mVar, boolean z5, float f6, v.a aVar) {
        jaVar.t(aVar, i6, i7, vVar, vVar2, vVar3, vVar4, vVar5, (v) objectRef.element, vVar6, vVar7, vVar8, mVar.getDensity(), mVar.getLayoutDirection(), z5, f6, mVar.T1(jaVar.horizontalIconPadding));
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

    private final void t(v.a aVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, v vVar6, v vVar7, v vVar8, v vVar9, float f6, t tVar, boolean z5, float f7, float f8) {
        int i8;
        int i9;
        int i10;
        int iA;
        int iA2 = z5 ? p1.a(vVar6) : 0;
        v.a.K(aVar, vVar8, 0, iA2, 0.0f, 4, null);
        int iA3 = (i6 - p1.a(vVar9)) - (z5 ? p1.a(vVar6) : 0);
        int iRoundToInt = MathKt.roundToInt(this.paddingValues.getTop() * f6);
        if (vVar != null) {
            v.a.Q(aVar, vVar, 0, iA2 + e.INSTANCE.i().a(vVar.getHeight(), iA3), 0.0f, 4, null);
        }
        if (vVar6 != null) {
            if (z5) {
                iA = 0;
            } else {
                iA = this.singleLine ? e.INSTANCE.i().a(vVar6.getHeight(), iA3) : iRoundToInt;
            }
            int iC = c.c(iA, z5 ? 0 : -(vVar6.getHeight() / 2), f7);
            if (z5) {
                v.a.K(aVar, vVar6, p2.H(this.labelPosition).a(vVar6.getWidth(), i7, tVar), iC, 0.0f, 4, null);
            } else {
                float fK = androidx.compose.foundation.layout.p2.k(this.paddingValues, tVar) * f6;
                float fJ = androidx.compose.foundation.layout.p2.j(this.paddingValues, tVar) * f6;
                float width = vVar == null ? fK : vVar.getWidth() + RangesKt.coerceAtLeast(fK - f8, 0.0f);
                float width2 = vVar2 == null ? fJ : vVar2.getWidth() + RangesKt.coerceAtLeast(fJ - f8, 0.0f);
                t tVar2 = t.Ltr;
                v.a.K(aVar, vVar6, MathKt.roundToInt(c.b(p2.D(this.labelPosition).a(vVar6.getWidth(), i7 - MathKt.roundToInt(width + width2), tVar) + (tVar == tVar2 ? width : width2), p2.H(this.labelPosition).a(vVar6.getWidth(), i7 - MathKt.roundToInt(fK + fJ), tVar) + (tVar == tVar2 ? fK : fJ), f7)), iC, 0.0f, 4, null);
            }
        }
        if (vVar3 != null) {
            i8 = iA3;
            i9 = iRoundToInt;
            i10 = iA2;
            v.a.Q(aVar, vVar3, p1.c(vVar), u(i10, this, i8, i9, vVar6, vVar3), 0.0f, 4, null);
        } else {
            i8 = iA3;
            i9 = iRoundToInt;
            i10 = iA2;
        }
        int iC2 = p1.c(vVar) + p1.c(vVar3);
        v.a.Q(aVar, vVar5, iC2, u(i10, this, i8, i9, vVar6, vVar5), 0.0f, 4, null);
        if (vVar7 != null) {
            v.a.Q(aVar, vVar7, iC2, u(i10, this, i8, i9, vVar6, vVar7), 0.0f, 4, null);
        }
        if (vVar4 != null) {
            v.a.Q(aVar, vVar4, (i7 - p1.c(vVar2)) - vVar4.getWidth(), u(i10, this, i8, i9, vVar6, vVar4), 0.0f, 4, null);
        }
        if (vVar2 != null) {
            v.a.Q(aVar, vVar2, i7 - vVar2.getWidth(), i10 + e.INSTANCE.i().a(vVar2.getHeight(), i8), 0.0f, 4, null);
        }
        if (vVar9 != null) {
            v.a.Q(aVar, vVar9, 0, i10 + i8, 0.0f, 4, null);
        }
    }

    private static final int u(int i6, ja jaVar, int i7, int i8, v vVar, v vVar2) {
        if (jaVar.singleLine) {
            i8 = e.INSTANCE.i().a(vVar2.getHeight(), i7);
        }
        int i9 = i6 + i8;
        return jaVar.labelPosition instanceof vf.a ? i9 : Math.max(i9, p1.a(vVar) / 2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull final m mVar, @NotNull List<? extends c0> list, long j6) throws KotlinNothingValueException {
        c0 c0Var;
        c0 c0Var2;
        long j7;
        v vVarU0;
        c0 c0Var3;
        c0 c0Var4;
        c0 c0Var5;
        int iM0;
        List<? extends c0> list2;
        c0 c0Var6;
        c0 c0Var7;
        Ref.ObjectRef objectRef;
        long j8;
        long jB;
        long jB2;
        List<? extends c0> list3 = list;
        final float fInvoke = this.labelProgress.invoke();
        int iR1 = mVar.r1(this.paddingValues.getBottom());
        long jD = x3.b.d(j6, 0, 0, 0, 0, 10, null);
        List<? extends c0> list4 = list3;
        int size = list4.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                c0Var = null;
                break;
            }
            c0Var = list3.get(i6);
            if (Intrinsics.areEqual(i.a(c0Var), "Leading")) {
                break;
            }
            i6++;
        }
        c0 c0Var8 = c0Var;
        v vVarU1 = c0Var8 != null ? c0Var8.u0(jD) : null;
        int iC = p1.c(vVarU1);
        int iMax = Math.max(0, p1.a(vVarU1));
        int size2 = list4.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                c0Var2 = null;
                break;
            }
            c0Var2 = list3.get(i7);
            if (Intrinsics.areEqual(i.a(c0Var2), "Trailing")) {
                break;
            }
            i7++;
        }
        c0 c0Var9 = c0Var2;
        if (c0Var9 != null) {
            j7 = jD;
            vVarU0 = c0Var9.u0(x3.c.j(j7, -iC, 0, 2, null));
        } else {
            j7 = jD;
            vVarU0 = null;
        }
        int iC2 = iC + p1.c(vVarU0);
        int iMax2 = Math.max(iMax, p1.a(vVarU0));
        int size3 = list4.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size3) {
                c0Var3 = null;
                break;
            }
            c0Var3 = list3.get(i8);
            if (Intrinsics.areEqual(i.a(c0Var3), "Prefix")) {
                break;
            }
            i8++;
        }
        c0 c0Var10 = c0Var3;
        v vVarU2 = c0Var10 != null ? c0Var10.u0(x3.c.j(j7, -iC2, 0, 2, null)) : null;
        int iC3 = iC2 + p1.c(vVarU2);
        int iMax3 = Math.max(iMax2, p1.a(vVarU2));
        int size4 = list4.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size4) {
                c0Var4 = null;
                break;
            }
            c0Var4 = list3.get(i9);
            if (Intrinsics.areEqual(i.a(c0Var4), "Suffix")) {
                break;
            }
            i9++;
        }
        c0 c0Var11 = c0Var4;
        v vVarU3 = c0Var11 != null ? c0Var11.u0(x3.c.j(j7, -iC3, 0, 2, null)) : null;
        int iC4 = iC3 + p1.c(vVarU3);
        int iMax4 = Math.max(iMax3, p1.a(vVarU3));
        boolean z5 = this.labelPosition instanceof vf.a;
        int size5 = list4.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size5) {
                c0Var5 = null;
                break;
            }
            c0Var5 = list3.get(i10);
            if (Intrinsics.areEqual(i.a(c0Var5), "Label")) {
                break;
            }
            i10++;
        }
        c0 c0Var12 = c0Var5;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (z5) {
            iM0 = c0Var12 != null ? c0Var12.m0(x3.b.n(j6)) : 0;
        } else {
            int iR2 = mVar.r1(this.paddingValues.c(mVar.getLayoutDirection())) + mVar.r1(this.paddingValues.b(mVar.getLayoutDirection()));
            v vVarU4 = c0Var12 != null ? c0Var12.u0(x3.c.i(j7, -c.c(iC4 + iR2, iR2, fInvoke), -iR1)) : null;
            objectRef2.element = vVarU4;
            if (vVarU4 != null) {
                jB2 = k.d((((long) Float.floatToRawIntBits(vVarU4.getWidth())) << 32) | (((long) Float.floatToRawIntBits(vVarU4.getHeight())) & 4294967295L));
            } else {
                jB2 = k.INSTANCE.b();
            }
            this.onLabelMeasured.invoke(k.c(jB2));
            iM0 = 0;
        }
        int size6 = list4.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size6) {
                list2 = list4;
                c0Var6 = null;
                break;
            }
            c0Var6 = list3.get(i11);
            list2 = list4;
            int i12 = size6;
            if (Intrinsics.areEqual(i.a(c0Var6), "Supporting")) {
                break;
            }
            i11++;
            size6 = i12;
            list4 = list2;
        }
        c0 c0Var13 = c0Var6;
        int iM1 = c0Var13 != null ? c0Var13.m0(x3.b.n(j6)) : 0;
        int iR3 = z5 ? mVar.r1(this.paddingValues.getTop()) : Math.max(p1.a((v) objectRef2.element) / 2, mVar.r1(this.paddingValues.getTop()));
        long jD2 = x3.b.d(x3.c.i(j6, -iC4, (((-iR1) - iR3) - iM0) - iM1), 0, 0, 0, 0, 11, null);
        int size7 = list2.size();
        int i13 = 0;
        while (i13 < size7) {
            c0 c0Var14 = list3.get(i13);
            int i14 = iR1;
            c0 c0Var15 = c0Var13;
            if (Intrinsics.areEqual(i.a(c0Var14), "TextField")) {
                final v vVarU5 = c0Var14.u0(jD2);
                long jD3 = x3.b.d(jD2, 0, 0, 0, 0, 14, null);
                List<? extends c0> list5 = list3;
                int size8 = list5.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size8) {
                        c0Var7 = null;
                        break;
                    }
                    c0Var7 = list3.get(i15);
                    if (Intrinsics.areEqual(i.a(c0Var7), "Hint")) {
                        break;
                    }
                    i15++;
                }
                c0 c0Var16 = c0Var7;
                v vVarU6 = c0Var16 != null ? c0Var16.u0(jD3) : null;
                int iMax5 = Math.max(iMax4, Math.max(p1.a(vVarU5), p1.a(vVarU6)) + iR3 + i14);
                boolean z6 = z5;
                long j9 = j7;
                int iL = l(mVar, p1.c(vVarU1), p1.c(vVarU0), p1.c(vVarU2), p1.c(vVarU3), vVarU5.getWidth(), p1.c((v) objectRef2.element), p1.c(vVarU6), j6, fInvoke);
                if (z6) {
                    objectRef = objectRef2;
                    j8 = j9;
                    v vVarU7 = c0Var12 != null ? c0Var12.u0(x3.b.d(j8, 0, iL, 0, iM0, 5, null)) : null;
                    objectRef.element = vVarU7;
                    if (vVarU7 != null) {
                        jB = k.d((((long) Float.floatToRawIntBits(vVarU7.getWidth())) << 32) | (((long) Float.floatToRawIntBits(vVarU7.getHeight())) & 4294967295L));
                    } else {
                        jB = k.INSTANCE.b();
                    }
                    this.onLabelMeasured.invoke(k.c(jB));
                } else {
                    objectRef = objectRef2;
                    j8 = j9;
                }
                int i16 = iL;
                v vVarU8 = c0Var15 != null ? c0Var15.u0(x3.b.d(x3.c.j(j8, 0, -iMax5, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA = p1.a(vVarU8);
                boolean z7 = z6;
                final Ref.ObjectRef objectRef3 = objectRef;
                final int iH = h(mVar, p1.a(vVarU1), p1.a(vVarU0), p1.a(vVarU2), p1.a(vVarU3), vVarU5.getHeight(), p1.a((v) objectRef.element), p1.a(vVarU6), p1.a(vVarU8), j6, z7, fInvoke);
                int iA2 = (iH - iA) - (z7 ? p1.a((v) objectRef3.element) : 0);
                int size9 = list5.size();
                int i17 = 0;
                while (i17 < size9) {
                    c0 c0Var17 = list.get(i17);
                    if (Intrinsics.areEqual(i.a(c0Var17), "Container")) {
                        final v vVarU9 = c0Var17.u0(x3.c.a(i16 != Integer.MAX_VALUE ? i16 : 0, i16, iA2 != Integer.MAX_VALUE ? iA2 : 0, iA2));
                        final int i18 = i16;
                        final v vVar = vVarU0;
                        final v vVar2 = vVarU2;
                        final v vVar3 = vVarU3;
                        final v vVar4 = vVarU6;
                        final boolean z8 = z7;
                        final v vVar5 = vVarU8;
                        final v vVar6 = vVarU1;
                        return m.s1(mVar, i18, iH, null, new Function1() { // from class: i1.ga
                            public final Object invoke(Object obj) {
                                return ja.q(this.f13444a, iH, i18, vVar6, vVar, vVar2, vVar3, vVarU5, objectRef3, vVar4, vVarU9, vVar5, mVar, z8, fInvoke, (v.a) obj);
                            }
                        }, 4, null);
                    }
                    i17++;
                    iH = iH;
                    i16 = i16;
                    vVarU8 = vVarU8;
                    z7 = z7;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i13++;
            c0Var13 = c0Var15;
            iR1 = i14;
            z5 = z5;
            j7 = j7;
            list3 = list3;
            jD2 = jD2;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return n(oVar, list, i6, new Function2() { // from class: i1.fa
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ja.p((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return m(oVar, list, i6, new Function2() { // from class: i1.ea
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ja.r((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return n(oVar, list, i6, new Function2() { // from class: i1.ia
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ja.s((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return m(oVar, list, i6, new Function2() { // from class: i1.ha
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ja.o((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ja(Function1<? super k, Unit> function1, boolean z5, vf vfVar, k1 k1Var, s2 s2Var, float f6) {
        this.onLabelMeasured = function1;
        this.singleLine = z5;
        this.labelPosition = vfVar;
        this.labelProgress = k1Var;
        this.paddingValues = s2Var;
        this.horizontalIconPadding = f6;
    }
}
