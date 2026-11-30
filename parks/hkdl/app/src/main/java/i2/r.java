package i2;

import android.view.KeyEvent;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.q0;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import d2.i;
import e0.f;
import e0.l;
import e0.m;
import g1.u7;
import k1.n3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o2.b;
import o2.c;
import o2.d;
import pk0.k;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/i0;", "borderColor", "a", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "", "isFocused", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
            if (o2.a.q(d.a(keyEvent), o2.a.a.o()) && c.e(d.b(keyEvent), c.a.a())) {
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

    public static final Modifier a(Modifier modifier, long j, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "$this$accessibleFocusIndicator");
        if ((i2 & 1) != 0) {
            j = k.j(u7.a, composer, u7.b).getCommon().getKeyboardFocus();
        }
        long j2 = j;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(823064601, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.accessibleFocusIndicator (ModifierExtensions.kt:32)");
        }
        Object objO = composer.O();
        if (objO == Composer.a.a()) {
            objO = l.a();
            composer.I(objO);
        }
        m mVar = (m) objO;
        n3 n3VarA = f.a(mVar, composer, 6);
        Modifier modifierD = h1.d(q0.b(modifier, false, mVar, 1, (Object) null), mVar, (e1) null);
        if (b(n3VarA)) {
            modifier = androidx.compose.foundation.m.i(modifier, h.h(3), j2, (x1) null, 4, (Object) null);
        }
        Modifier modifierThen = modifierD.then(modifier);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return modifierThen;
    }

    private static final boolean b(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    public static final Modifier c(Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-75517999, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.properFocusTraversal (ModifierExtensions.kt:62)");
        }
        i iVar = (i) composer.p(g1.g());
        boolean zR = composer.R(iVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new a(iVar);
            composer.I(objO);
        }
        Modifier modifierB = androidx.compose.ui.input.key.a.b(modifier, (Function1) objO);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return modifierB;
    }
}
