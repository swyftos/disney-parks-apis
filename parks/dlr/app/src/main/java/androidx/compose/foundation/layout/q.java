package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\u0018\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\" \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\" \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001f\"\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001a\u0010(\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010'\"\u001a\u0010,\u001a\u0004\u0018\u00010)*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0018\u0010/\u001a\u00020\u0000*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"", "propagate", "Landroidx/collection/t0;", "Lb2/e;", "Lx2/d0;", "f", "(Z)Landroidx/collection/t0;", "alignment", "propagateMinConstraints", "i", "(Lb2/e;Z)Lx2/d0;", "k", "(Lb2/e;ZLn1/m;I)Lx2/d0;", "Landroidx/compose/ui/layout/v$a;", "Landroidx/compose/ui/layout/v;", "placeable", "Lx2/c0;", "measurable", "Lx3/t;", "layoutDirection", "", "boxWidth", "boxHeight", "", "j", "(Landroidx/compose/ui/layout/v$a;Landroidx/compose/ui/layout/v;Lx2/c0;Lx3/t;IILb2/e;)V", "Landroidx/compose/ui/e;", "modifier", "b", "(Landroidx/compose/ui/e;Ln1/m;I)V", "a", "Landroidx/collection/t0;", "Cache1", "Cache2", "c", "Lx2/d0;", "DefaultBoxMeasurePolicy", "d", "getEmptyBoxMeasurePolicy", "()Lx2/d0;", "EmptyBoxMeasurePolicy", "Landroidx/compose/foundation/layout/n;", "g", "(Lx2/c0;)Landroidx/compose/foundation/layout/n;", "boxChildDataNode", "h", "(Lx2/c0;)Z", "matchesParentSize", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,332:1\n80#2,6:333\n87#2,3:348\n90#2,2:357\n94#2:362\n122#2,6:373\n129#2,4:388\n133#2:398\n135#2:401\n391#3,9:339\n400#3,3:359\n316#3,9:379\n325#3,2:399\n4360#4,6:351\n4360#4,6:392\n1282#5,6:363\n30#6:369\n30#6:371\n80#7:370\n80#7:372\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n72#1:333,6\n72#1:348,3\n72#1:357,2\n72#1:362\n234#1:373,6\n234#1:388,4\n234#1:398\n234#1:401\n72#1:339,9\n72#1:359,3\n234#1:379,9\n234#1:399,2\n72#1:351,6\n234#1:392,6\n113#1:363,6\n216#1:369\n217#1:371\n216#1:370\n217#1:372\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final androidx.collection.t0<b2.e, x2.d0> f3724a = f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final androidx.collection.t0<b2.e, x2.d0> f3725b = f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final x2.d0 f3726c = new u(b2.e.INSTANCE.o(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final x2.d0 f3727d = a.f3728a;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements x2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3728a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.ui.layout.v.a aVar) {
            return Unit.INSTANCE;
        }

        @Override // x2.d0
        public final x2.e0 c(androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) {
            return androidx.compose.ui.layout.m.s1(mVar, x3.b.n(j6), x3.b.m(j6), null, new Function1() { // from class: androidx.compose.foundation.layout.p
                public final Object invoke(Object obj) {
                    return q.a.b((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(@NotNull final androidx.compose.ui.e eVar, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-211209833);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-211209833, i7, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            x2.d0 d0Var = f3727d;
            int iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            p008n1.i0 i0VarF = mVarA.f();
            z2.g.Companion aVar = z2.g.INSTANCE;
            Function0<z2.g> function0A = aVar.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            z4.b(mVarA2, eVarE, aVar.f());
            Function2<z2.g, Integer, Unit> function2B = aVar.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        p008n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: androidx.compose.foundation.layout.o
                public final Object invoke(Object obj, Object obj2) {
                    return q.c(eVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, int i6, p008n1.m mVar, int i7) {
        b(eVar, mVar, p008n1.b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final androidx.collection.t0<b2.e, x2.d0> f(boolean z5) {
        androidx.collection.t0<b2.e, x2.d0> t0Var = new androidx.collection.t0<>(9);
        b2.e.Companion companion = b2.e.INSTANCE;
        t0Var.x(companion.o(), new u(companion.o(), z5));
        t0Var.x(companion.m(), new u(companion.m(), z5));
        t0Var.x(companion.n(), new u(companion.n(), z5));
        t0Var.x(companion.h(), new u(companion.h(), z5));
        t0Var.x(companion.e(), new u(companion.e(), z5));
        t0Var.x(companion.f(), new u(companion.f(), z5));
        t0Var.x(companion.d(), new u(companion.d(), z5));
        t0Var.x(companion.b(), new u(companion.b(), z5));
        t0Var.x(companion.c(), new u(companion.c(), z5));
        return t0Var;
    }

    private static final n g(x2.c0 c0Var) {
        Object objG = c0Var.getParentData();
        if (objG instanceof n) {
            return (n) objG;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(x2.c0 c0Var) {
        n nVarG = g(c0Var);
        if (nVarG != null) {
            return nVarG.getMatchParentSize();
        }
        return false;
    }

    @PublishedApi
    @NotNull
    public static final x2.d0 i(@NotNull b2.e eVar, boolean z5) {
        x2.d0 d0VarE = (z5 ? f3724a : f3725b).e(eVar);
        return d0VarE == null ? new u(eVar, z5) : d0VarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(androidx.compose.ui.layout.v.a aVar, androidx.compose.ui.layout.v vVar, x2.c0 c0Var, x3.t tVar, int i6, int i7, b2.e eVar) {
        b2.e alignment;
        n nVarG = g(c0Var);
        androidx.compose.ui.layout.v.a.M(aVar, vVar, ((nVarG == null || (alignment = nVarG.getAlignment()) == null) ? eVar : alignment).a(x3.r.c((((long) vVar.getWidth()) << 32) | (((long) vVar.getHeight()) & 4294967295L)), x3.r.c((((long) i7) & 4294967295L) | (((long) i6) << 32)), tVar), 0.0f, 2, null);
    }

    @PublishedApi
    @NotNull
    public static final x2.d0 k(@NotNull b2.e eVar, boolean z5, @Nullable p008n1.m mVar, int i6) {
        x2.d0 d0Var;
        if (p008n1.w.P()) {
            p008n1.w.Y(56522820, i6, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)");
        }
        if (!Intrinsics.areEqual(eVar, b2.e.INSTANCE.o()) || z5) {
            mVar.s(244414741);
            boolean z6 = ((((i6 & 14) ^ 6) > 4 && mVar.changed(eVar)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && mVar.t(z5)) || (i6 & 48) == 32);
            Object objN = mVar.N();
            if (z6 || objN == p008n1.m.INSTANCE.a()) {
                objN = new u(eVar, z5);
                mVar.G(objN);
            }
            d0Var = (u) objN;
            mVar.q();
        } else {
            mVar.s(244367063);
            mVar.q();
            d0Var = f3726c;
        }
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return d0Var;
    }
}
