package t0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import p008k1.o1;
import p008k1.q3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "i", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lu2/r;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformDefaultTextContextMenuProviders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,86:1\n75#2:87\n75#2:88\n70#3:89\n67#3,9:90\n77#3:129\n80#4,6:99\n87#4,3:114\n90#4,2:123\n94#4:128\n391#5,9:105\n400#5,3:125\n4360#6,6:117\n1282#7,6:130\n1282#7,6:136\n85#8:142\n117#8,2:143\n85#9,5:145\n*S KotlinDebug\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n*L\n39#1:87\n40#1:88\n44#1:89\n44#1:90,9\n44#1:129\n44#1:99,6\n44#1:114,3\n44#1:123,2\n44#1:128\n44#1:105,9\n44#1:125,3\n44#1:117,6\n60#1:130,6\n66#1:136,6\n60#1:142\n60#1:143,2\n67#1:145,5\n*E\n"})
public final class j0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlatformDefaultTextContextMenuProviders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,86:1\n1282#2,6:87\n70#3:93\n67#3,9:94\n77#3:133\n80#4,6:103\n87#4,3:118\n90#4,2:127\n94#4:132\n391#5,9:109\n400#5,3:129\n4360#6,6:121\n*S KotlinDebug\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1\n*L\n79#1:87,6\n77#1:93\n77#1:94,9\n77#1:133\n77#1:103,6\n77#1:118,3\n77#1:127,2\n77#1:132\n77#1:109,9\n77#1:129,3\n77#1:121,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f21866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1<u2.r> f21867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f21868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v0.c f21869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<u2.r> f21870e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, o1<u2.r> o1Var, Function2<? super Composer, ? super Integer, Unit> function2, v0.c cVar, Function0<? extends u2.r> function0) {
            this.f21866a = modifier;
            this.f21867b = o1Var;
            this.f21868c = function2;
            this.f21869d = cVar;
            this.f21870e = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(o1 o1Var, u2.r rVar) {
            j0.f(o1Var, rVar);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1070596993, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
            }
            Modifier modifier = this.f21866a;
            final o1<u2.r> o1Var = this.f21867b;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: t0.i0
                    public final Object invoke(Object obj) {
                        return j0.a.c(o1Var, (u2.r) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.layout.o.a(modifier, (Function1) objO);
            Function2<Composer, Integer, Unit> function2 = this.f21868c;
            v0.c cVar = this.f21869d;
            Function0<u2.r> function0 = this.f21870e;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composer, 0);
            cVar.d(function0, composer, 6);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private static final void d(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(790527681);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(790527681, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
            }
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = androidx.compose.runtime.d0.h(null, androidx.compose.runtime.d0.j());
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            Object objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = new Function0() { // from class: t0.g0
                    public final Object invoke() {
                        return j0.g(o1Var);
                    }
                };
                composerD.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            v0.c cVarZ = c0.z(composerD, 0);
            p008k1.b0.d(new h2[]{v0.m.f().d(r.m(function0, null, composerD, 6, 2)), v0.m.e().d(cVarZ)}, s1.v.e(1070596993, true, new a(modifier, o1Var, function2, cVarZ, function0), composerD, 54), composerD, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.h(modifier, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final u2.r e(o1<u2.r> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(o1<u2.r> o1Var, u2.r rVar) {
        o1Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final u2.r g(o1 o1Var) throws KotlinNothingValueException {
        u2.r rVarE = e(o1Var);
        if (rVarE != null) {
            return rVarE;
        }
        f0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, Function2 function2, int i6, Composer composer, int i7) {
        d(modifier, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(155925518);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(155925518, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
            }
            boolean z6 = composerD.p(v0.m.e()) != null;
            boolean z7 = composerD.p(v0.m.f()) != null;
            if (z6 && z7) {
                composerD.v(-1977156178);
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                int iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
                w2.g.Companion companion = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                function2.invoke(composerD, Integer.valueOf((i8 >> 3) & 14));
                composerD.l();
                composerD.t();
            } else if (z6) {
                composerD.v(-1976965962);
                r.f(modifier, function2, composerD, i8 & 126, 0);
                composerD.t();
            } else if (z7) {
                composerD.v(-1976815178);
                c0.u(modifier, function2, composerD, i8 & 126);
                composerD.t();
            } else {
                composerD.v(-1976684761);
                d(modifier, function2, composerD, i8 & 126);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.j(modifier, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Modifier modifier, Function2 function2, int i6, int i7, Composer composer, int i8) {
        i(modifier, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
