package kotlin;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import g1.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.n;
import x2.o;
import x3.c;
import z3.b;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0011\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0015\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ)\u0010!\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ)\u0010\"\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'¨\u0006("}, d2 = {"Lc1/ca;", "Lx2/d0;", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "<init>", "(ZFLandroidx/compose/foundation/layout/s2;)V", "", "Lx2/n;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "l", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Lx2/o;", "width", "h", "(Lx2/o;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "k", "(Lx2/o;Ljava/util/List;I)I", "i", "d", "j", "a", "Z", "b", "F", "Landroidx/compose/foundation/layout/s2;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1114:1\n117#2,2:1115\n34#2,6:1117\n119#2:1123\n117#2,2:1124\n34#2,6:1126\n119#2:1132\n117#2,2:1133\n34#2,6:1135\n119#2:1141\n563#2,2:1142\n34#2,6:1144\n565#2:1150\n117#2,2:1151\n34#2,6:1153\n119#2:1159\n563#2,2:1160\n34#2,6:1162\n565#2:1168\n117#2,2:1169\n34#2,6:1171\n119#2:1177\n117#2,2:1179\n34#2,6:1181\n119#2:1187\n117#2,2:1188\n34#2,6:1190\n119#2:1196\n117#2,2:1197\n34#2,6:1199\n119#2:1205\n117#2,2:1206\n34#2,6:1208\n119#2:1214\n117#2,2:1215\n34#2,6:1217\n119#2:1223\n117#2,2:1224\n34#2,6:1226\n119#2:1232\n563#2,2:1233\n34#2,6:1235\n565#2:1241\n117#2,2:1242\n34#2,6:1244\n119#2:1250\n1#3:1178\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldMeasurePolicy\n*L\n730#1:1115,2\n730#1:1117,6\n730#1:1123\n736#1:1124,2\n736#1:1126,6\n736#1:1132\n747#1:1133,2\n747#1:1135,6\n747#1:1141\n770#1:1142,2\n770#1:1144,6\n770#1:1150\n776#1:1151,2\n776#1:1153,6\n776#1:1159\n877#1:1160,2\n877#1:1162,6\n877#1:1168\n880#1:1169,2\n880#1:1171,6\n880#1:1177\n884#1:1179,2\n884#1:1181,6\n884#1:1187\n888#1:1188,2\n888#1:1190,6\n888#1:1196\n892#1:1197,2\n892#1:1199,6\n892#1:1205\n912#1:1206,2\n912#1:1208,6\n912#1:1214\n922#1:1215,2\n922#1:1217,6\n922#1:1223\n933#1:1224,2\n933#1:1226,6\n933#1:1232\n937#1:1233,2\n937#1:1235,6\n937#1:1241\n940#1:1242,2\n940#1:1244,6\n940#1:1250\n*E\n"})
final class ca implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float animationProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 paddingValues;

    public ca(boolean z5, float f6, @NotNull s2 s2Var) {
        this.singleLine = z5;
        this.animationProgress = f6;
        this.paddingValues = s2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int h(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        int i7;
        int iIntValue;
        int iA;
        n nVar3;
        int iIntValue2;
        n nVar4;
        List<? extends n> list2 = list;
        int size = list2.size();
        int i8 = 0;
        while (true) {
            nVar = null;
            if (i8 >= size) {
                nVar2 = null;
                break;
            }
            nVar2 = list.get(i8);
            if (Intrinsics.areEqual(u9.k(nVar2), "Leading")) {
                break;
            }
            i8++;
        }
        n nVar5 = nVar2;
        if (nVar5 != null) {
            i7 = i6;
            iA = a.a(i7, nVar5.t0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(nVar5, Integer.valueOf(i7))).intValue();
        } else {
            i7 = i6;
            iIntValue = 0;
            iA = i7;
        }
        int size2 = list2.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size2) {
                nVar3 = null;
                break;
            }
            nVar3 = list.get(i9);
            if (Intrinsics.areEqual(u9.k(nVar3), "Trailing")) {
                break;
            }
            i9++;
        }
        n nVar6 = nVar3;
        if (nVar6 != null) {
            iA = a.a(iA, nVar6.t0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(nVar6, Integer.valueOf(i7))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                nVar4 = null;
                break;
            }
            nVar4 = list.get(i10);
            if (Intrinsics.areEqual(u9.k(nVar4), "Label")) {
                break;
            }
            i10++;
        }
        n nVar7 = nVar4;
        int iIntValue3 = nVar7 != null ? ((Number) function2.invoke(nVar7, Integer.valueOf(iA))).intValue() : 0;
        int size4 = list2.size();
        for (int i11 = 0; i11 < size4; i11++) {
            n nVar8 = list.get(i11);
            if (Intrinsics.areEqual(u9.k(nVar8), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(nVar8, Integer.valueOf(iA))).intValue();
                int size5 = list.size();
                for (int i12 = 0; i12 < size5; i12++) {
                    n nVar9 = list.get(i12);
                    if (Intrinsics.areEqual(u9.k(nVar9), "Hint")) {
                        nVar = nVar9;
                        break;
                    }
                }
                n nVar10 = nVar;
                return w9.h(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(iA))).intValue() : 0, c.b(0, 0, 0, 0, 15, null), oVar.getDensity(), this.paddingValues);
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int l(List<? extends n> measurables, int height, Function2<? super n, ? super Integer, Integer> intrinsicMeasurer) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        int size = measurables.size();
        for (int i6 = 0; i6 < size; i6++) {
            n nVar5 = measurables.get(i6);
            if (Intrinsics.areEqual(u9.k(nVar5), "TextField")) {
                int iIntValue = ((Number) intrinsicMeasurer.invoke(nVar5, Integer.valueOf(height))).intValue();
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
                    if (Intrinsics.areEqual(u9.k(nVar2), "Label")) {
                        break;
                    }
                    i7++;
                }
                n nVar6 = nVar2;
                int iIntValue2 = nVar6 != null ? ((Number) intrinsicMeasurer.invoke(nVar6, Integer.valueOf(height))).intValue() : 0;
                int size3 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size3) {
                        nVar3 = null;
                        break;
                    }
                    nVar3 = measurables.get(i8);
                    if (Intrinsics.areEqual(u9.k(nVar3), "Trailing")) {
                        break;
                    }
                    i8++;
                }
                n nVar7 = nVar3;
                int iIntValue3 = nVar7 != null ? ((Number) intrinsicMeasurer.invoke(nVar7, Integer.valueOf(height))).intValue() : 0;
                int size4 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size4) {
                        nVar4 = null;
                        break;
                    }
                    nVar4 = measurables.get(i9);
                    if (Intrinsics.areEqual(u9.k(nVar4), "Leading")) {
                        break;
                    }
                    i9++;
                }
                n nVar8 = nVar4;
                int iIntValue4 = nVar8 != null ? ((Number) intrinsicMeasurer.invoke(nVar8, Integer.valueOf(height))).intValue() : 0;
                int size5 = list.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    n nVar9 = measurables.get(i10);
                    if (Intrinsics.areEqual(u9.k(nVar9), "Hint")) {
                        nVar = nVar9;
                        break;
                    }
                }
                n nVar10 = nVar;
                return w9.i(iIntValue4, iIntValue3, iIntValue, iIntValue2, nVar10 != null ? ((Number) intrinsicMeasurer.invoke(nVar10, Integer.valueOf(height))).intValue() : 0, c.b(0, 0, 0, 0, 15, null));
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(n nVar, int i6) {
        return nVar.X(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(n nVar, int i6) {
        return nVar.t0(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(v vVar, int i6, int i7, int i8, int i9, v vVar2, v vVar3, v vVar4, v vVar5, ca caVar, int i10, int i11, m mVar, v.a aVar) {
        if (vVar != null) {
            w9.k(aVar, i8, i9, vVar2, vVar, vVar3, vVar4, vVar5, caVar.singleLine, RangesKt.coerceAtLeast(i6 - i7, 0), i10 + i11, caVar.animationProgress, mVar.getDensity());
        } else {
            w9.l(aVar, i8, i9, vVar2, vVar3, vVar4, vVar5, caVar.singleLine, mVar.getDensity(), caVar.paddingValues);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(n nVar, int i6) {
        return nVar.m0(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(n nVar, int i6) {
        return nVar.s0(i6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull m mVar, @NotNull List<? extends c0> list, long j6) throws KotlinNothingValueException {
        c0 c0Var;
        c0 c0Var2;
        int i6;
        c0 c0Var3;
        final int iH;
        c0 c0Var4;
        final ca caVar = this;
        final m mVar2 = mVar;
        List<? extends c0> list2 = list;
        final int iR1 = mVar2.r1(caVar.paddingValues.getTop());
        int iR2 = mVar2.r1(caVar.paddingValues.getBottom());
        final int iR3 = mVar2.r1(w9.j());
        long jD = x3.b.d(j6, 0, 0, 0, 0, 10, null);
        List<? extends c0> list3 = list2;
        int size = list3.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                c0Var = null;
                break;
            }
            c0Var = list2.get(i7);
            if (Intrinsics.areEqual(i.a(c0Var), "Leading")) {
                break;
            }
            i7++;
        }
        c0 c0Var5 = c0Var;
        v vVarU0 = c0Var5 != null ? c0Var5.u0(jD) : null;
        int iN = u9.n(vVarU0);
        int size2 = list3.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                c0Var2 = null;
                break;
            }
            c0Var2 = list2.get(i8);
            if (Intrinsics.areEqual(i.a(c0Var2), "Trailing")) {
                break;
            }
            i8++;
        }
        c0 c0Var6 = c0Var2;
        v vVarU1 = c0Var6 != null ? c0Var6.u0(c.j(jD, -iN, 0, 2, null)) : null;
        int i9 = -iR2;
        int i10 = -(iN + u9.n(vVarU1));
        long jI = c.i(jD, i10, i9);
        int size3 = list3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                i6 = iR2;
                c0Var3 = null;
                break;
            }
            c0Var3 = list2.get(i11);
            i6 = iR2;
            if (Intrinsics.areEqual(i.a(c0Var3), "Label")) {
                break;
            }
            i11++;
            iR2 = i6;
        }
        c0 c0Var7 = c0Var3;
        v vVarU2 = c0Var7 != null ? c0Var7.u0(jI) : null;
        if (vVarU2 != null) {
            iH = vVarU2.H(x2.b.b());
            if (iH == Integer.MIN_VALUE) {
                iH = vVarU2.getHeight();
            }
        } else {
            iH = 0;
        }
        final int iMax = Math.max(iH, iR1);
        v vVar = vVarU2;
        long jI2 = c.i(x3.b.d(j6, 0, 0, 0, 0, 11, null), i10, vVarU2 != null ? (i9 - iR3) - iMax : (-iR1) - i6);
        int size4 = list3.size();
        int i12 = 0;
        while (i12 < size4) {
            c0 c0Var8 = list2.get(i12);
            if (Intrinsics.areEqual(i.a(c0Var8), "TextField")) {
                final v vVarU3 = c0Var8.u0(jI2);
                long jD2 = x3.b.d(jI2, 0, 0, 0, 0, 14, null);
                int size5 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size5) {
                        c0Var4 = null;
                        break;
                    }
                    c0Var4 = list2.get(i13);
                    if (Intrinsics.areEqual(i.a(c0Var4), "Hint")) {
                        break;
                    }
                    i13++;
                    list2 = list;
                }
                c0 c0Var9 = c0Var4;
                final v vVarU4 = c0Var9 != null ? c0Var9.u0(jD2) : null;
                final int i14 = w9.i(u9.n(vVarU0), u9.n(vVarU1), vVarU3.getWidth(), u9.n(vVar), u9.n(vVarU4), j6);
                final int iH2 = w9.h(vVarU3.getHeight(), vVar != null, iMax, u9.m(vVarU0), u9.m(vVarU1), u9.m(vVarU4), j6, mVar2.getDensity(), caVar.paddingValues);
                final v vVar2 = vVarU1;
                final v vVar3 = vVar;
                final v vVar4 = vVarU0;
                return m.s1(mVar, i14, iH2, null, new Function1() { // from class: c1.y9
                    public final Object invoke(Object obj) {
                        return ca.o(vVar3, iR1, iH, i14, iH2, vVarU3, vVarU4, vVar4, vVar2, caVar, iMax, iR3, mVar2, (v.a) obj);
                    }
                }, 4, null);
            }
            i12++;
            caVar = this;
            mVar2 = mVar;
            vVar = vVar;
            list2 = list;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return l(list, i6, new Function2() { // from class: c1.x9
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ca.n((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return h(oVar, list, i6, new Function2() { // from class: c1.z9
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ca.p((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return l(list, i6, new Function2() { // from class: c1.ba
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ca.q((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return h(oVar, list, i6, new Function2() { // from class: c1.aa
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ca.m((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }
}
