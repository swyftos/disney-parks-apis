package p004i1;

import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import b2.e;
import j1.p1;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.n;
import x2.o;
import x3.b;
import x3.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J)\u0010\u0015\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J)\u0010\u0016\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Li1/w1;", "Lx2/d0;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "Lx2/o;", "Lx2/n;", "", "width", "i", "(Lx2/o;Ljava/util/List;I)I", "k", "height", "j", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipLayoutMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2969:1\n117#2,2:2970\n34#2,6:2972\n119#2:2978\n117#2,2:2979\n34#2,6:2981\n119#2:2987\n563#2,2:2988\n34#2,6:2990\n565#2:2996\n320#2,8:2997\n320#2,8:3005\n133#2,3:3013\n34#2,6:3016\n136#2:3022\n133#2,3:3023\n34#2,6:3026\n136#2:3032\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipLayoutMeasurePolicy\n*L\n2264#1:2970,2\n2264#1:2972,6\n2264#1:2978\n2271#1:2979,2\n2271#1:2981,6\n2271#1:2987\n2278#1:2988,2\n2278#1:2990,6\n2278#1:2996\n2300#1:2997,8\n2305#1:3005,8\n2310#1:3013,3\n2310#1:3016,6\n2310#1:3022\n2315#1:3023,3\n2315#1:3026,6\n2315#1:3032\n*E\n"})
final class w1 implements d0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(v vVar, int i6, int i7, v vVar2, int i8, v vVar3, int i9, v.a aVar) {
        if (vVar != null) {
            v.a.Q(aVar, vVar, 0, e.INSTANCE.i().a(i6, i7), 0.0f, 4, null);
        }
        v.a.Q(aVar, vVar2, i8, 0, 0.0f, 4, null);
        if (vVar3 != null) {
            v.a.Q(aVar, vVar3, i8 + vVar2.getWidth(), e.INSTANCE.i().a(i9, i7), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull m mVar, @NotNull List<? extends c0> list, long j6) throws KotlinNothingValueException {
        c0 c0Var;
        c0 c0Var2;
        List<? extends c0> list2 = list;
        int size = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                c0Var = null;
                break;
            }
            c0Var = list.get(i6);
            if (Intrinsics.areEqual(i.a(c0Var), "leadingIcon")) {
                break;
            }
            i6++;
        }
        c0 c0Var3 = c0Var;
        final v vVarU0 = c0Var3 != null ? c0Var3.u0(b.d(j6, 0, 0, 0, 0, 10, null)) : null;
        final int iC = p1.c(vVarU0);
        final int iA = p1.a(vVarU0);
        int size2 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                c0Var2 = null;
                break;
            }
            c0Var2 = list.get(i7);
            if (Intrinsics.areEqual(i.a(c0Var2), "trailingIcon")) {
                break;
            }
            i7++;
        }
        c0 c0Var4 = c0Var2;
        v vVarU1 = c0Var4 != null ? c0Var4.u0(b.d(j6, 0, 0, 0, 0, 10, null)) : null;
        int iC2 = p1.c(vVarU1);
        final int iA2 = p1.a(vVarU1);
        int size3 = list2.size();
        for (int i8 = 0; i8 < size3; i8++) {
            c0 c0Var5 = list.get(i8);
            if (Intrinsics.areEqual(i.a(c0Var5), "label")) {
                final v vVarU2 = c0Var5.u0(c.j(j6, -(iC + iC2), 0, 2, null));
                int width = vVarU2.getWidth() + iC + iC2;
                final int iMax = Math.max(iA, Math.max(vVarU2.getHeight(), iA2));
                final v vVar = vVarU1;
                return m.s1(mVar, width, iMax, null, new Function1() { // from class: i1.v1
                    public final Object invoke(Object obj) {
                        return w1.b(vVarU0, iA, iMax, vVarU2, iC, vVar, iA2, (v.a) obj);
                    }
                }, 4, null);
            }
        }
        z3.b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        int size = list.size();
        int iT0 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iT0 += list.get(i7).t0(i6);
        }
        return iT0;
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).m0(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).m0(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        int size = list.size();
        int iS0 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iS0 += list.get(i7).s0(i6);
        }
        return iS0;
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).X(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).X(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
