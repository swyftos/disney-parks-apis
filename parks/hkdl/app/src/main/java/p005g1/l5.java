package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import h1.a2;
import h1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lg1/l5;", "Lg1/j0;", "<init>", "()V", "Lg1/k0;", "", "a", "(Lg1/k0;Landroidx/compose/runtime/Composer;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l5 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l5 f13872a = new l5();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n63#2:514\n1282#3,6:515\n70#4:521\n67#4,9:522\n77#4:561\n79#5,6:531\n86#5,3:546\n89#5,2:555\n93#5:560\n347#6,9:537\n356#6,3:557\n4206#7,6:549\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n*L\n166#1:514\n171#1:515,6\n167#1:521\n167#1:522,9\n167#1:561\n167#1:531,6\n167#1:546,3\n167#1:555,2\n167#1:560\n167#1:537,9\n167#1:557,3\n167#1:549,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k0 f13873a;

        a(k0 k0Var) {
            this.f13873a = k0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, f0 f0Var) {
            d0.k0(f0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1163527043, i6, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog.<anonymous> (AlertDialog.kt:165)");
            }
            a2.Companion companion = a2.INSTANCE;
            final String strB = b2.b(a2.a(ra.D), composer, 0);
            Modifier modifierV = g3.v(this.f13873a.getModifier(), C0335g.v(), 0.0f, C0335g.u(), 0.0f, 10, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zChanged = composer.changed(strB);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.k5
                    public final Object invoke(Object obj) {
                        return l5.a.c(strB, (f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierThen = modifierV.then(u.f(companion2, false, (Function1) objO, 1, null));
            k0 k0Var = this.f13873a;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierThen);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            v vVar = v.f3649a;
            k0Var.a().invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private l5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(l5 l5Var, k0 k0Var, int i6, Composer composer, int i7) {
        l5Var.a(k0Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @Override // p005g1.j0
    public void a(final k0 k0Var, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1565826668);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(k0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (d.P()) {
                d.Y(1565826668, i7, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog (AlertDialog.kt:163)");
            }
            androidx.compose.ui.window.a.a(k0Var.c(), k0Var.getProperties(), s1.v.e(1163527043, true, new a(k0Var), composerD, 54), composerD, 384, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.j5
                public final Object invoke(Object obj, Object obj2) {
                    return l5.c(this.f13672a, k0Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
