package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\u0018\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\" \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\" \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001f\"\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001a\u0010(\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010'\"\u001a\u0010,\u001a\u0004\u0018\u00010)*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0018\u0010/\u001a\u00020\u0000*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"", "propagate", "Landroidx/collection/t0;", "Ly1/e;", "Lu2/d0;", "f", "(Z)Landroidx/collection/t0;", "alignment", "propagateMinConstraints", "i", "(Ly1/e;Z)Lu2/d0;", "k", "(Ly1/e;ZLandroidx/compose/runtime/Composer;I)Lu2/d0;", "Landroidx/compose/ui/layout/v$a;", "Landroidx/compose/ui/layout/v;", "placeable", "Lu2/c0;", "measurable", "Lu3/t;", "layoutDirection", "", "boxWidth", "boxHeight", "", "j", "(Landroidx/compose/ui/layout/v$a;Landroidx/compose/ui/layout/v;Lu2/c0;Lu3/t;IILy1/e;)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "a", "Landroidx/collection/t0;", "Cache1", "Cache2", "c", "Lu2/d0;", "DefaultBoxMeasurePolicy", "d", "getEmptyBoxMeasurePolicy", "()Lu2/d0;", "EmptyBoxMeasurePolicy", "Landroidx/compose/foundation/layout/m;", "g", "(Lu2/c0;)Landroidx/compose/foundation/layout/m;", "boxChildDataNode", "h", "(Lu2/c0;)Z", "matchesParentSize", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,332:1\n80#2,6:333\n87#2,3:348\n90#2,2:357\n94#2:362\n122#2,6:373\n129#2,4:388\n133#2:398\n135#2:401\n391#3,9:339\n400#3,3:359\n316#3,9:379\n325#3,2:399\n4360#4,6:351\n4360#4,6:392\n1282#5,6:363\n30#6:369\n30#6:371\n80#7:370\n80#7:372\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n72#1:333,6\n72#1:348,3\n72#1:357,2\n72#1:362\n234#1:373,6\n234#1:388,4\n234#1:398\n234#1:401\n72#1:339,9\n72#1:359,3\n234#1:379,9\n234#1:399,2\n72#1:351,6\n234#1:392,6\n113#1:363,6\n216#1:369\n217#1:371\n216#1:370\n217#1:372\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.collection.t0<y1.e, u2.d0> f3526a = f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.collection.t0<y1.e, u2.d0> f3527b = f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u2.d0 f3528c = new t(y1.e.INSTANCE.o(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u2.d0 f3529d = a.f3530a;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements u2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3530a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(androidx.compose.ui.layout.v.a aVar) {
            return Unit.INSTANCE;
        }

        @Override // u2.d0
        public final u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
            return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j6), u3.b.m(j6), null, new Function1() { // from class: androidx.compose.foundation.layout.o
                public final Object invoke(Object obj) {
                    return p.a.d((androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(final Modifier modifier, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-211209833);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-211209833, i7, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            u2.d0 d0Var = f3529d;
            int iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            p008k1.c0 c0VarI = composerD.i();
            w2.g.Companion aVar = w2.g.INSTANCE;
            Function0<w2.g> function0A = aVar.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = p008k1.q3.a(composerD);
            p008k1.q3.b(composerA, d0Var, aVar.e());
            p008k1.q3.b(composerA, c0VarI, aVar.g());
            p008k1.q3.b(composerA, modifierE, aVar.f());
            Function2<w2.g, Integer, Unit> function2B = aVar.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.n
                public final Object invoke(Object obj, Object obj2) {
                    return p.c(modifier, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, int i6, Composer composer, int i7) {
        b(modifier, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final androidx.collection.t0<y1.e, u2.d0> f(boolean z6) {
        androidx.collection.t0<y1.e, u2.d0> t0Var = new androidx.collection.t0<>(9);
        y1.e.Companion companion = y1.e.INSTANCE;
        t0Var.x(companion.o(), new t(companion.o(), z6));
        t0Var.x(companion.m(), new t(companion.m(), z6));
        t0Var.x(companion.n(), new t(companion.n(), z6));
        t0Var.x(companion.h(), new t(companion.h(), z6));
        t0Var.x(companion.e(), new t(companion.e(), z6));
        t0Var.x(companion.f(), new t(companion.f(), z6));
        t0Var.x(companion.d(), new t(companion.d(), z6));
        t0Var.x(companion.b(), new t(companion.b(), z6));
        t0Var.x(companion.c(), new t(companion.c(), z6));
        return t0Var;
    }

    private static final m g(u2.c0 c0Var) {
        Object objE = c0Var.getParentData();
        if (objE instanceof m) {
            return (m) objE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(u2.c0 c0Var) {
        m mVarG = g(c0Var);
        if (mVarG != null) {
            return mVarG.getMatchParentSize();
        }
        return false;
    }

    @PublishedApi
    public static final u2.d0 i(y1.e eVar, boolean z6) {
        u2.d0 d0VarE = (z6 ? f3526a : f3527b).e(eVar);
        return d0VarE == null ? new t(eVar, z6) : d0VarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(androidx.compose.ui.layout.v.a aVar, androidx.compose.ui.layout.v vVar, u2.c0 c0Var, u3.t tVar, int i6, int i7, y1.e eVar) {
        y1.e alignment;
        m mVarG = g(c0Var);
        androidx.compose.ui.layout.v.a.N(aVar, vVar, ((mVarG == null || (alignment = mVarG.getAlignment()) == null) ? eVar : alignment).a(u3.r.c((((long) vVar.getWidth()) << 32) | (((long) vVar.getHeight()) & 4294967295L)), u3.r.c((((long) i7) & 4294967295L) | (((long) i6) << 32)), tVar), 0.0f, 2, null);
    }

    @PublishedApi
    public static final u2.d0 k(y1.e eVar, boolean z6, Composer composer, int i6) {
        u2.d0 d0Var;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(56522820, i6, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)");
        }
        if (!Intrinsics.areEqual(eVar, y1.e.INSTANCE.o()) || z6) {
            composer.v(244414741);
            boolean z7 = ((((i6 & 14) ^ 6) > 4 && composer.changed(eVar)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z6)) || (i6 & 48) == 32);
            Object objO = composer.O();
            if (z7 || objO == Composer.INSTANCE.a()) {
                objO = new t(eVar, z6);
                composer.I(objO);
            }
            d0Var = (t) objO;
            composer.t();
        } else {
            composer.v(244367063);
            composer.t();
            d0Var = f3528c;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return d0Var;
    }
}
