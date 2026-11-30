package u0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.j4;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "i", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "d", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lx2/r;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformDefaultTextContextMenuProviders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,86:1\n75#2:87\n75#2:88\n70#3:89\n67#3,9:90\n77#3:129\n80#4,6:99\n87#4,3:114\n90#4,2:123\n94#4:128\n391#5,9:105\n400#5,3:125\n4360#6,6:117\n1282#7,6:130\n1282#7,6:136\n85#8:142\n117#8,2:143\n85#9,5:145\n*S KotlinDebug\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n*L\n39#1:87\n40#1:88\n44#1:89\n44#1:90,9\n44#1:129\n44#1:99,6\n44#1:114,3\n44#1:123,2\n44#1:128\n44#1:105,9\n44#1:125,3\n44#1:117,6\n60#1:130,6\n66#1:136,6\n60#1:142\n60#1:143,2\n67#1:145,5\n*E\n"})
public final class j0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlatformDefaultTextContextMenuProviders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,86:1\n1282#2,6:87\n70#3:93\n67#3,9:94\n77#3:133\n80#4,6:103\n87#4,3:118\n90#4,2:127\n94#4:132\n391#5,9:109\n400#5,3:129\n4360#6,6:121\n*S KotlinDebug\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1\n*L\n79#1:87,6\n77#1:93\n77#1:94,9\n77#1:133\n77#1:103,6\n77#1:118,3\n77#1:127,2\n77#1:132\n77#1:109,9\n77#1:129,3\n77#1:121,6\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<x2.r> f22005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f22006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w0.c f22007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<x2.r> f22008e;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.e eVar, b2<x2.r> b2Var, Function2<? super p008n1.m, ? super Integer, Unit> function2, w0.c cVar, Function0<? extends x2.r> function0) {
            this.f22004a = eVar;
            this.f22005b = b2Var;
            this.f22006c = function2;
            this.f22007d = cVar;
            this.f22008e = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b2 b2Var, x2.r rVar) {
            j0.f(b2Var, rVar);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1070596993, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
            }
            androidx.compose.ui.e eVar = this.f22004a;
            final b2<x2.r> b2Var = this.f22005b;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: u0.i0
                    public final Object invoke(Object obj) {
                        return j0.a.c(b2Var, (x2.r) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(eVar, (Function1) objN);
            Function2<p008n1.m, Integer, Unit> function2 = this.f22006c;
            w0.c cVar = this.f22007d;
            Function0<x2.r> function0 = this.f22008e;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            cVar.d(function0, mVar, 6);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private static final void d(final androidx.compose.ui.e eVar, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(790527681);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(790527681, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
            }
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = j4.h(null, j4.j());
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = new Function0() { // from class: u0.g0
                    public final Object invoke() {
                        return j0.g(b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            Function0 function0 = (Function0) objN2;
            w0.c cVarZ = c0.z(mVarA, 0);
            p008n1.h0.d(new x2[]{w0.m.f().d(r.m(function0, null, mVarA, 6, 2)), w0.m.e().d(cVarZ)}, v1.v.e(1070596993, true, new a(eVar, b2Var, function2, cVarZ, function0), mVarA, 54), mVarA, x2.f19849i | 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.h(eVar, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final x2.r e(b2<x2.r> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(b2<x2.r> b2Var, x2.r rVar) {
        b2Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final x2.r g(b2 b2Var) throws KotlinNothingValueException {
        x2.r rVarE = e(b2Var);
        if (rVarE != null) {
            return rVarE;
        }
        g0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.e eVar, Function2 function2, int i6, p008n1.m mVar, int i7) {
        d(eVar, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(@Nullable final androidx.compose.ui.e eVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(155925518);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(155925518, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
            }
            boolean z5 = mVarA.l(w0.m.e()) != null;
            boolean z6 = mVarA.l(w0.m.f()) != null;
            if (z5 && z6) {
                mVarA.s(-1977156178);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                int iHashCode = Long.hashCode(p008n1.h.b(mVarA, 0));
                p008n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
                z2.g.Companion companion = z2.g.INSTANCE;
                Function0<z2.g> function0A = companion.a();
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
                z4.b(mVarA2, d0VarI, companion.e());
                z4.b(mVarA2, i0VarF, companion.g());
                Function2<z2.g, Integer, Unit> function2B = companion.b();
                if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVarA, Integer.valueOf((i8 >> 3) & 14));
                mVarA.i();
                mVarA.q();
            } else if (z5) {
                mVarA.s(-1976965962);
                r.f(eVar, function2, mVarA, i8 & 126, 0);
                mVarA.q();
            } else if (z6) {
                mVarA.s(-1976815178);
                c0.u(eVar, function2, mVarA, i8 & 126);
                mVarA.q();
            } else {
                mVarA.s(-1976684761);
                d(eVar, function2, mVarA, i8 & 126);
                mVarA.q();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return j0.j(eVar, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.e eVar, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        i(eVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
