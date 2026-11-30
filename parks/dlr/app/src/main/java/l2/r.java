package l2;

import android.view.KeyEvent;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.q0;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import f0.f;
import f0.l;
import g2.i;
import i1.z7;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r2.b;
import r2.c;
import r2.d;
import x3.h;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/i0;", "borderColor", "a", "(Landroidx/compose/ui/e;JLn1/m;II)Landroidx/compose/ui/e;", "c", "(Landroidx/compose/ui/e;Ln1/m;I)Landroidx/compose/ui/e;", "", "isFocused", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierExtensions.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtensionsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,90:1\n1282#2,6:91\n1282#2,6:99\n113#3:97\n75#4:98\n85#5:105\n*S KotlinDebug\n*F\n+ 1 ModifierExtensions.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ModifierExtensionsKt\n*L\n34#1:91,6\n68#1:99,6\n45#1:97\n65#1:98\n35#1:105\n*E\n"})
public final class r {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<b, Boolean> {
        final /* synthetic */ i a;

        a(i iVar) {
            this.a = iVar;
        }

        public final Boolean a(KeyEvent keyEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(keyEvent, "$v$c$androidx-compose-ui-input-key-KeyEvent$-keyEvent$0");
            if (r2.a.s(d.a(keyEvent), r2.a.a.q()) && c.e(d.b(keyEvent), c.a.a())) {
                this.a.o(d.f(keyEvent) ? androidx.compose.ui.focus.d.b.f() : androidx.compose.ui.focus.d.b.e());
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((b) obj).f());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, long j, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$accessibleFocusIndicator");
        if ((i2 & 1) != 0) {
            j = k.j(z7.a, mVar, z7.b).getCommon().getKeyboardFocus();
        }
        long j2 = j;
        if (w.P()) {
            w.Y(823064601, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.accessibleFocusIndicator (ModifierExtensions.kt:32)");
        }
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = l.a();
            mVar.G(objN);
        }
        f0.m mVar2 = (f0.m) objN;
        v4 v4VarA = f.a(mVar2, mVar, 6);
        e eVarD = h1.d(q0.b(eVar, false, mVar2, 1, (Object) null), mVar2, (e1) null);
        if (b(v4VarA)) {
            eVar = androidx.compose.foundation.m.i(eVar, h.h(3), j2, (x1) null, 4, (Object) null);
        }
        e eVarThen = eVarD.then(eVar);
        if (w.P()) {
            w.X();
        }
        return eVarThen;
    }

    private static final boolean b(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    @NotNull
    public static final e c(@NotNull e eVar, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (w.P()) {
            w.Y(-75517999, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.properFocusTraversal (ModifierExtensions.kt:62)");
        }
        i iVar = (i) mVar.l(g1.g());
        boolean zP = mVar.P(iVar);
        Object objN = mVar.N();
        if (zP || objN == m.a.a()) {
            objN = new a(iVar);
            mVar.G(objN);
        }
        e eVarB = androidx.compose.ui.input.key.a.b(eVar, (Function1) objN);
        if (w.P()) {
            w.X();
        }
        return eVarB;
    }
}
