package kotlin;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import g1.a;
import h2.k;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.n;
import x2.o;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJC\u0010\u0016\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0019\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J)\u0010\u001f\u001a\u00020\u001e*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\"J)\u0010$\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\"J)\u0010%\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\"R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+¨\u0006,"}, d2 = {"Lc1/u5;", "Lx2/d0;", "Lkotlin/Function1;", "Lh2/k;", "", "onLabelMeasured", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/s2;)V", "Lx2/o;", "", "Lx2/n;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "l", "(Lx2/o;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "h", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "k", "(Lx2/o;Ljava/util/List;I)I", "i", "d", "j", "a", "Lkotlin/jvm/functions/Function1;", "b", "Z", "F", "Landroidx/compose/foundation/layout/s2;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1200:1\n117#2,2:1201\n34#2,6:1203\n119#2:1209\n117#2,2:1210\n34#2,6:1212\n119#2:1218\n117#2,2:1219\n34#2,6:1221\n119#2:1227\n563#2,2:1233\n34#2,6:1235\n565#2:1241\n117#2,2:1242\n34#2,6:1244\n119#2:1250\n563#2,2:1251\n34#2,6:1253\n565#2:1259\n563#2,2:1260\n34#2,6:1262\n565#2:1268\n117#2,2:1269\n34#2,6:1271\n119#2:1277\n117#2,2:1278\n34#2,6:1280\n119#2:1286\n117#2,2:1287\n34#2,6:1289\n119#2:1295\n117#2,2:1296\n34#2,6:1298\n119#2:1304\n117#2,2:1305\n34#2,6:1307\n119#2:1313\n117#2,2:1314\n34#2,6:1316\n119#2:1322\n117#2,2:1323\n34#2,6:1325\n119#2:1331\n563#2,2:1332\n34#2,6:1334\n565#2:1340\n117#2,2:1341\n34#2,6:1343\n119#2:1349\n1#3:1228\n33#4:1229\n53#5,3:1230\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldMeasurePolicy\n*L\n777#1:1201,2\n777#1:1203,6\n777#1:1209\n783#1:1210,2\n783#1:1212,6\n783#1:1218\n802#1:1219,2\n802#1:1221,6\n802#1:1227\n820#1:1233,2\n820#1:1235,6\n820#1:1241\n826#1:1242,2\n826#1:1244,6\n826#1:1250\n856#1:1251,2\n856#1:1253,6\n856#1:1259\n926#1:1260,2\n926#1:1262,6\n926#1:1268\n929#1:1269,2\n929#1:1271,6\n929#1:1277\n933#1:1278,2\n933#1:1280,6\n933#1:1286\n937#1:1287,2\n937#1:1289,6\n937#1:1295\n941#1:1296,2\n941#1:1298,6\n941#1:1304\n964#1:1305,2\n964#1:1307,6\n964#1:1313\n974#1:1314,2\n974#1:1316,6\n974#1:1322\n985#1:1323,2\n985#1:1325,6\n985#1:1331\n989#1:1332,2\n989#1:1334,6\n989#1:1340\n992#1:1341,2\n992#1:1343,6\n992#1:1349\n804#1:1229\n804#1:1230,3\n*E\n"})
final class u5 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<k, Unit> onLabelMeasured;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float animationProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 paddingValues;

    /* JADX WARN: Multi-variable type inference failed */
    public u5(@NotNull Function1<? super k, Unit> function1, boolean z5, float f6, @NotNull s2 s2Var) {
        this.onLabelMeasured = function1;
        this.singleLine = z5;
        this.animationProgress = f6;
        this.paddingValues = s2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int h(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        int iA;
        int iIntValue;
        n nVar3;
        int iIntValue2;
        n nVar4;
        List<? extends n> list2 = list;
        int size = list2.size();
        int i7 = 0;
        while (true) {
            nVar = null;
            if (i7 >= size) {
                nVar2 = null;
                break;
            }
            nVar2 = list.get(i7);
            if (Intrinsics.areEqual(u9.k(nVar2), "Leading")) {
                break;
            }
            i7++;
        }
        n nVar5 = nVar2;
        if (nVar5 != null) {
            iA = a.a(i6, nVar5.t0(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(nVar5, Integer.valueOf(i6))).intValue();
        } else {
            iA = i6;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                nVar3 = null;
                break;
            }
            nVar3 = list.get(i8);
            if (Intrinsics.areEqual(u9.k(nVar3), "Trailing")) {
                break;
            }
            i8++;
        }
        n nVar6 = nVar3;
        if (nVar6 != null) {
            iA = a.a(iA, nVar6.t0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(nVar6, Integer.valueOf(i6))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size3) {
                nVar4 = null;
                break;
            }
            nVar4 = list.get(i9);
            if (Intrinsics.areEqual(u9.k(nVar4), "Label")) {
                break;
            }
            i9++;
        }
        n nVar7 = nVar4;
        int iIntValue3 = nVar7 != null ? ((Number) function2.invoke(nVar7, Integer.valueOf(c.c(iA, i6, this.animationProgress)))).intValue() : 0;
        int size4 = list2.size();
        for (int i10 = 0; i10 < size4; i10++) {
            n nVar8 = list.get(i10);
            if (Intrinsics.areEqual(u9.k(nVar8), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(nVar8, Integer.valueOf(iA))).intValue();
                int size5 = list.size();
                for (int i11 = 0; i11 < size5; i11++) {
                    n nVar9 = list.get(i11);
                    if (Intrinsics.areEqual(u9.k(nVar9), "Hint")) {
                        nVar = nVar9;
                        break;
                    }
                }
                n nVar10 = nVar;
                return o5.m(iIntValue, iIntValue2, iIntValue4, iIntValue3, nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(iA))).intValue() : 0, this.animationProgress, x3.c.b(0, 0, 0, 0, 15, null), oVar.getDensity(), this.paddingValues);
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final int l(o oVar, List<? extends n> list, int i6, Function2<? super n, ? super Integer, Integer> function2) throws KotlinNothingValueException {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            n nVar5 = list.get(i7);
            if (Intrinsics.areEqual(u9.k(nVar5), "TextField")) {
                int iIntValue = ((Number) function2.invoke(nVar5, Integer.valueOf(i6))).intValue();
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
                    if (Intrinsics.areEqual(u9.k(nVar2), "Label")) {
                        break;
                    }
                    i8++;
                }
                n nVar6 = nVar2;
                int iIntValue2 = nVar6 != null ? ((Number) function2.invoke(nVar6, Integer.valueOf(i6))).intValue() : 0;
                int size3 = list2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size3) {
                        nVar3 = null;
                        break;
                    }
                    nVar3 = list.get(i9);
                    if (Intrinsics.areEqual(u9.k(nVar3), "Trailing")) {
                        break;
                    }
                    i9++;
                }
                n nVar7 = nVar3;
                int iIntValue3 = nVar7 != null ? ((Number) function2.invoke(nVar7, Integer.valueOf(i6))).intValue() : 0;
                int size4 = list2.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size4) {
                        nVar4 = null;
                        break;
                    }
                    nVar4 = list.get(i10);
                    if (Intrinsics.areEqual(u9.k(nVar4), "Leading")) {
                        break;
                    }
                    i10++;
                }
                n nVar8 = nVar4;
                int iIntValue4 = nVar8 != null ? ((Number) function2.invoke(nVar8, Integer.valueOf(i6))).intValue() : 0;
                int size5 = list2.size();
                for (int i11 = 0; i11 < size5; i11++) {
                    n nVar9 = list.get(i11);
                    if (Intrinsics.areEqual(u9.k(nVar9), "Hint")) {
                        nVar = nVar9;
                        break;
                    }
                }
                n nVar10 = nVar;
                return o5.n(iIntValue4, iIntValue3, iIntValue, iIntValue2, nVar10 != null ? ((Number) function2.invoke(nVar10, Integer.valueOf(i6))).intValue() : 0, this.animationProgress, x3.c.b(0, 0, 0, 0, 15, null), oVar.getDensity(), this.paddingValues);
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
    public static final Unit o(int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, v vVar6, u5 u5Var, m mVar, v.a aVar) {
        o5.q(aVar, i6, i7, vVar, vVar2, vVar3, vVar4, vVar5, vVar6, u5Var.animationProgress, u5Var.singleLine, mVar.getDensity(), mVar.getLayoutDirection(), u5Var.paddingValues);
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
    public e0 c(@NotNull final m mVar, @NotNull List<? extends c0> list, long j6) throws KotlinNothingValueException {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        long jB;
        c0 c0Var4;
        final u5 u5Var = this;
        m mVar2 = mVar;
        int iR1 = mVar2.r1(u5Var.paddingValues.getBottom());
        long jD = x3.b.d(j6, 0, 0, 0, 0, 10, null);
        List<? extends c0> list2 = list;
        int size = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                c0Var = null;
                break;
            }
            c0Var = list.get(i6);
            if (Intrinsics.areEqual(i.a(c0Var), "Leading")) {
                break;
            }
            i6++;
        }
        c0 c0Var5 = c0Var;
        v vVarU0 = c0Var5 != null ? c0Var5.u0(jD) : null;
        int iN = u9.n(vVarU0);
        int size2 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                c0Var2 = null;
                break;
            }
            c0Var2 = list.get(i7);
            if (Intrinsics.areEqual(i.a(c0Var2), "Trailing")) {
                break;
            }
            i7++;
        }
        c0 c0Var6 = c0Var2;
        v vVarU1 = c0Var6 != null ? c0Var6.u0(x3.c.j(jD, -iN, 0, 2, null)) : null;
        int iN2 = iN + u9.n(vVarU1);
        int iR2 = mVar2.r1(u5Var.paddingValues.c(mVar2.getLayoutDirection())) + mVar2.r1(u5Var.paddingValues.b(mVar2.getLayoutDirection()));
        int i8 = -iN2;
        int i9 = -iR1;
        long jI = x3.c.i(jD, c.c(i8 - iR2, -iR2, u5Var.animationProgress), i9);
        int size3 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                c0Var3 = null;
                break;
            }
            c0Var3 = list.get(i10);
            if (Intrinsics.areEqual(i.a(c0Var3), "Label")) {
                break;
            }
            i10++;
        }
        c0 c0Var7 = c0Var3;
        final v vVarU2 = c0Var7 != null ? c0Var7.u0(jI) : null;
        if (vVarU2 != null) {
            jB = k.d((((long) Float.floatToRawIntBits(vVarU2.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(vVarU2.getWidth())) << 32));
        } else {
            jB = k.INSTANCE.b();
        }
        u5Var.onLabelMeasured.invoke(k.c(jB));
        long j7 = j6;
        long jD2 = x3.b.d(x3.c.i(j7, i8, i9 - Math.max(u9.m(vVarU2) / 2, mVar2.r1(u5Var.paddingValues.getTop()))), 0, 0, 0, 0, 11, null);
        int size4 = list2.size();
        int i11 = 0;
        while (i11 < size4) {
            c0 c0Var8 = list.get(i11);
            if (Intrinsics.areEqual(i.a(c0Var8), "TextField")) {
                v vVarU3 = c0Var8.u0(jD2);
                long jD3 = x3.b.d(jD2, 0, 0, 0, 0, 14, null);
                List<? extends c0> list3 = list;
                int size5 = list3.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size5) {
                        c0Var4 = null;
                        break;
                    }
                    c0Var4 = list.get(i12);
                    if (Intrinsics.areEqual(i.a(c0Var4), "Hint")) {
                        break;
                    }
                    i12++;
                }
                c0 c0Var9 = c0Var4;
                final v vVarU4 = c0Var9 != null ? c0Var9.u0(jD3) : null;
                int iN3 = o5.n(u9.n(vVarU0), u9.n(vVarU1), vVarU3.getWidth(), u9.n(vVarU2), u9.n(vVarU4), u5Var.animationProgress, j7, mVar2.getDensity(), u5Var.paddingValues);
                int iM = o5.m(u9.m(vVarU0), u9.m(vVarU1), vVarU3.getHeight(), u9.m(vVarU2), u9.m(vVarU4), u5Var.animationProgress, j6, mVar2.getDensity(), u5Var.paddingValues);
                int size6 = list3.size();
                int i13 = 0;
                while (i13 < size6) {
                    c0 c0Var10 = list.get(i13);
                    if (Intrinsics.areEqual(i.a(c0Var10), "border")) {
                        final v vVarU5 = c0Var10.u0(x3.c.a(iN3 != Integer.MAX_VALUE ? iN3 : 0, iN3, iM != Integer.MAX_VALUE ? iM : 0, iM));
                        final int i14 = iM;
                        final v vVar = vVarU1;
                        final v vVar2 = vVarU3;
                        final int i15 = iN3;
                        final v vVar3 = vVarU0;
                        return m.s1(mVar, i15, i14, null, new Function1() { // from class: c1.r5
                            public final Object invoke(Object obj) {
                                return u5.o(i14, i15, vVar3, vVar, vVar2, vVarU2, vVarU4, vVarU5, u5Var, mVar, (v.a) obj);
                            }
                        }, 4, null);
                    }
                    i13++;
                    u5Var = this;
                    iN3 = iN3;
                    vVarU3 = vVarU3;
                    vVarU1 = vVarU1;
                    iM = iM;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i11++;
            u5Var = this;
            mVar2 = mVar;
            j7 = j6;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return l(oVar, list, i6, new Function2() { // from class: c1.q5
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(u5.n((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return h(oVar, list, i6, new Function2() { // from class: c1.p5
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(u5.p((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return l(oVar, list, i6, new Function2() { // from class: c1.s5
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(u5.q((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        return h(oVar, list, i6, new Function2() { // from class: c1.t5
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(u5.m((n) obj, ((Integer) obj2).intValue()));
            }
        });
    }
}
