package u0;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u0010\u0010\u0011\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "f", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lkotlin/Function1;", "Lu0/k0;", "callbackInjector", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lx2/r;", "coordinatesProvider", "Lw0/j;", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)Lw0/j;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,495:1\n1282#2,6:496\n1282#2,6:502\n1282#2,6:509\n1282#2,6:515\n75#3:508\n85#4:521\n117#4,2:522\n85#5,5:524\n66#6,5:529\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n85#1:496,6\n93#1:502,6\n114#1:509,6\n118#1:515,6\n112#1:508\n85#1:521\n85#1:522,2\n93#1:524,5\n120#1:529,5\n*E\n"})
public final class r {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,495:1\n1282#2,6:496\n70#3:502\n67#3,9:503\n77#3:542\n80#4,6:512\n87#4,3:527\n90#4,2:536\n94#4:541\n391#5,9:518\n400#5,3:538\n4360#6,6:530\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2\n*L\n100#1:496,6\n98#1:502\n98#1:503,9\n98#1:542\n98#1:512,6\n98#1:527,3\n98#1:536,2\n98#1:541\n98#1:518,9\n98#1:538,3\n98#1:530,6\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<x2.r> f22054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f22055c;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.e eVar, b2<x2.r> b2Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f22053a = eVar;
            this.f22054b = b2Var;
            this.f22055c = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b2 b2Var, x2.r rVar) {
            r.i(b2Var, rVar);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-291176396, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:97)");
            }
            androidx.compose.ui.e eVar = this.f22053a;
            final b2<x2.r> b2Var = this.f22054b;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: u0.q
                    public final Object invoke(Object obj) {
                        return r.a.c(b2Var, (x2.r) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(eVar, (Function1) objN);
            Function2<p008n1.m, Integer, Unit> function2 = this.f22055c;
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"u0/r$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n1#1,69:1\n120#2:70\n*E\n"})
    public static final class b implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f22056a;

        public b(k kVar) {
            this.f22056a = kVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f22056a.v();
        }
    }

    public static final void e(@Nullable androidx.compose.ui.e eVar, @Nullable final Function1<? super k0, ? extends k0> function1, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(771959668);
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
            i8 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(771959668, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:83)");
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
                objN2 = new Function0() { // from class: u0.o
                    public final Object invoke() {
                        return r.j(b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            p008n1.h0.c(w0.m.f().d(m((Function0) objN2, function1, mVarA, (i8 & 112) | 6, 0)), v1.v.e(-291176396, true, new a(eVar, b2Var, function2), mVarA, 54), mVarA, x2.f19849i | 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        final androidx.compose.ui.e eVar2 = eVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.k(eVar2, function1, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void f(@Nullable final androidx.compose.ui.e eVar, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        final Function2<? super p008n1.m, ? super Integer, Unit> function3;
        p008n1.m mVarA = mVar.A(2064964257);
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
                p008n1.w.Y(2064964257, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:66)");
            }
            int i10 = (i8 & 14) | 48 | ((i8 << 3) & 896);
            androidx.compose.ui.e eVar2 = eVar;
            function3 = function2;
            e(eVar2, null, function3, mVarA, i10, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar = eVar2;
        } else {
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.m
                public final Object invoke(Object obj, Object obj2) {
                    return r.g(eVar, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        f(eVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final x2.r h(b2<x2.r> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(b2<x2.r> b2Var, x2.r rVar) {
        b2Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final x2.r j(b2 b2Var) throws KotlinNothingValueException {
        x2.r rVarH = h(b2Var);
        if (rVarH != null) {
            return rVarH;
        }
        g0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.e eVar, Function1 function1, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        e(eVar, function1, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final w0.j m(@NotNull Function0<? extends x2.r> function0, @Nullable Function1<? super k0, ? extends k0> function1, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(549805508, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:110)");
        }
        View view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
        boolean zChanged = mVar.changed(view);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = new k(view, function1, function0);
            mVar.G(objN);
        }
        final k kVar = (k) objN;
        boolean zP = mVar.P(kVar);
        Object objN2 = mVar.N();
        if (zP || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: u0.n
                public final Object invoke(Object obj) {
                    return r.n(kVar, (p008n1.w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(kVar, (Function1) objN2, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 n(k kVar, p008n1.w0 w0Var) {
        kVar.G();
        return new b(kVar);
    }
}
