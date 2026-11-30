package p004i1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import j1.a2;
import j1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import z2.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Li1/p5;", "Li1/h0;", "<init>", "()V", "Li1/i0;", "", "a", "(Li1/i0;Ln1/m;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p5 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p5 f13984a = new p5();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n63#2:514\n1282#3,6:515\n70#4:521\n67#4,9:522\n77#4:561\n79#5,6:531\n86#5,3:546\n89#5,2:555\n93#5:560\n347#6,9:537\n356#6,3:557\n4206#7,6:549\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/DefaultBasicAlertDialogOverride$BasicAlertDialog$1\n*L\n166#1:514\n171#1:515,6\n167#1:521\n167#1:522,9\n167#1:561\n167#1:531,6\n167#1:546,3\n167#1:555,2\n167#1:560\n167#1:537,9\n167#1:557,3\n167#1:549,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i0 f13985a;

        a(i0 i0Var) {
            this.f13985a = i0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, g0 g0Var) {
            d0.m0(g0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1163527043, i6, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog.<anonymous> (AlertDialog.kt:165)");
            }
            a2.Companion companion = a2.INSTANCE;
            final String strB = b2.b(a2.a(wa.m3c_dialog), mVar, 0);
            e eVarV = i3.v(this.f13985a.getModifier(), C0307g.v(), 0.0f, C0307g.u(), 0.0f, 10, null);
            e.Companion companion2 = e.INSTANCE;
            boolean zChanged = mVar.changed(strB);
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.o5
                    public final Object invoke(Object obj) {
                        return p5.a.c(strB, (g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarThen = eVarV.then(u.f(companion2, false, (Function1) objN, 1, null));
            i0 i0Var = this.f13985a;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarThen);
            g.Companion companion3 = g.INSTANCE;
            Function0<g> function0A = companion3.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion3.e());
            z4.b(mVarA, i0VarF, companion3.g());
            Function2<g, Integer, Unit> function2B = companion3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            i0Var.a().invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private p5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(p5 p5Var, i0 i0Var, int i6, m mVar, int i7) {
        p5Var.a(i0Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @Override // p004i1.h0
    public void a(@NotNull final i0 i0Var, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(1565826668);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(i0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(1565826668, i7, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog (AlertDialog.kt:163)");
            }
            androidx.compose.ui.window.a.a(i0Var.c(), i0Var.getProperties(), v.e(1163527043, true, new a(i0Var), mVarA, 54), mVarA, 384, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.n5
                public final Object invoke(Object obj, Object obj2) {
                    return p5.c(this.f13768a, i0Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
