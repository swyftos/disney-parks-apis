package t0;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u0010\u0010\u0011\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "f", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function1;", "Lt0/k0;", "callbackInjector", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lu2/r;", "coordinatesProvider", "Lv0/j;", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lv0/j;", "layoutCoordinates", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,495:1\n1282#2,6:496\n1282#2,6:502\n1282#2,6:509\n1282#2,6:515\n75#3:508\n85#4:521\n117#4,2:522\n85#5,5:524\n66#6,5:529\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n85#1:496,6\n93#1:502,6\n114#1:509,6\n118#1:515,6\n112#1:508\n85#1:521\n85#1:522,2\n93#1:524,5\n120#1:529,5\n*E\n"})
public final class r {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,495:1\n1282#2,6:496\n70#3:502\n67#3,9:503\n77#3:542\n80#4,6:512\n87#4,3:527\n90#4,2:536\n94#4:541\n391#5,9:518\n400#5,3:538\n4360#6,6:530\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2\n*L\n100#1:496,6\n98#1:502\n98#1:503,9\n98#1:542\n98#1:512,6\n98#1:527,3\n98#1:536,2\n98#1:541\n98#1:518,9\n98#1:538,3\n98#1:530,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f21915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1<u2.r> f21916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f21917c;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, o1<u2.r> o1Var, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f21915a = modifier;
            this.f21916b = o1Var;
            this.f21917c = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(o1 o1Var, u2.r rVar) {
            r.i(o1Var, rVar);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-291176396, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:97)");
            }
            Modifier modifier = this.f21915a;
            final o1<u2.r> o1Var = this.f21916b;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: t0.q
                    public final Object invoke(Object obj) {
                        return r.a.c(o1Var, (u2.r) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.layout.o.a(modifier, (Function1) objO);
            Function2<Composer, Integer, Unit> function2 = this.f21917c;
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"t0/r$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n1#1,69:1\n120#2:70\n*E\n"})
    public static final class b implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f21918a;

        public b(k kVar) {
            this.f21918a = kVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f21918a.v();
        }
    }

    public static final void e(Modifier modifier, final Function1<? super k0, ? extends k0> function1, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(771959668);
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
            i8 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(771959668, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:83)");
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
                objO2 = new Function0() { // from class: t0.o
                    public final Object invoke() {
                        return r.j(o1Var);
                    }
                };
                composerD.I(objO2);
            }
            p008k1.b0.c(v0.m.f().d(m((Function0) objO2, function1, composerD, (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6, 0)), s1.v.e(-291176396, true, new a(modifier, o1Var, function2), composerD, 54), composerD, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.k(modifier2, function1, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void f(final Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        Composer composerD = composer.D(2064964257);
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
                androidx.compose.runtime.d.Y(2064964257, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:66)");
            }
            int i10 = (i8 & 14) | 48 | ((i8 << 3) & 896);
            Modifier modifier2 = modifier;
            function3 = function2;
            e(modifier2, null, function3, composerD, i10, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier = modifier2;
        } else {
            function3 = function2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.m
                public final Object invoke(Object obj, Object obj2) {
                    return r.g(modifier, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, Function2 function2, int i6, int i7, Composer composer, int i8) {
        f(modifier, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final u2.r h(o1<u2.r> o1Var) {
        return o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(o1<u2.r> o1Var, u2.r rVar) {
        o1Var.setValue(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final u2.r j(o1 o1Var) throws KotlinNothingValueException {
        u2.r rVarH = h(o1Var);
        if (rVarH != null) {
            return rVarH;
        }
        f0.e.d("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, Function1 function1, Function2 function2, int i6, int i7, Composer composer, int i8) {
        e(modifier, function1, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final v0.j m(Function0<? extends u2.r> function0, Function1<? super k0, ? extends k0> function1, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(549805508, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:110)");
        }
        View view = (View) composer.p(AndroidCompositionLocals_androidKt.k());
        boolean zChanged = composer.changed(view);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new k(view, function1, function0);
            composer.I(objO);
        }
        final k kVar = (k) objO;
        boolean zR = composer.R(kVar);
        Object objO2 = composer.O();
        if (zR || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: t0.n
                public final Object invoke(Object obj) {
                    return r.n(kVar, (p008k1.n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(kVar, (Function1) objO2, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 n(k kVar, p008k1.n0 n0Var) {
        kVar.G();
        return new b(kVar);
    }
}
