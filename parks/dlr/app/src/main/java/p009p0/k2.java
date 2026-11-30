package p009p0;

import androidx.compose.ui.focus.d;
import androidx.compose.ui.platform.v2;
import g2.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lp0/k2;", "Lp0/l2;", "Landroidx/compose/ui/platform/v2;", "keyboardController", "<init>", "(Landroidx/compose/ui/platform/v2;)V", "Lo3/t;", "imeAction", "", "a", "(I)Z", "d", "Landroidx/compose/ui/platform/v2;", "Lp0/m2;", "b", "Lp0/m2;", "c", "()Lp0/m2;", "f", "(Lp0/m2;)V", "keyboardActions", "Lg2/i;", "Lg2/i;", "()Lg2/i;", "e", "(Lg2/i;)V", "focusManager", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k2 implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v2 keyboardController;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public m2 keyboardActions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public i focusManager;

    public k2(@Nullable v2 v2Var) {
        this.keyboardController = v2Var;
    }

    private final boolean a(int imeAction) {
        v2 v2Var;
        t.Companion companion = t.INSTANCE;
        if (t.m(imeAction, companion.d())) {
            b().o(d.INSTANCE.e());
            return true;
        }
        if (t.m(imeAction, companion.f())) {
            b().o(d.INSTANCE.f());
            return true;
        }
        if (!t.m(imeAction, companion.b()) || (v2Var = this.keyboardController) == null) {
            return false;
        }
        v2Var.hide();
        return true;
    }

    @NotNull
    public final i b() {
        i iVar = this.focusManager;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    @NotNull
    public final m2 c() {
        m2 m2Var = this.keyboardActions;
        if (m2Var != null) {
            return m2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    public final boolean d(int imeAction) {
        Function1<l2, Unit> function1G;
        t.Companion companion = t.INSTANCE;
        if (t.m(imeAction, companion.b())) {
            function1G = c().b();
        } else if (t.m(imeAction, companion.c())) {
            function1G = c().c();
        } else if (t.m(imeAction, companion.d())) {
            function1G = c().d();
        } else if (t.m(imeAction, companion.f())) {
            function1G = c().e();
        } else if (t.m(imeAction, companion.g())) {
            function1G = c().f();
        } else if (t.m(imeAction, companion.h())) {
            function1G = c().g();
        } else {
            if (!t.m(imeAction, companion.a()) && !t.m(imeAction, companion.e())) {
                throw new IllegalStateException("invalid ImeAction");
            }
            function1G = null;
        }
        if (function1G == null) {
            return a(imeAction);
        }
        function1G.invoke(this);
        return true;
    }

    public final void e(@NotNull i iVar) {
        this.focusManager = iVar;
    }

    public final void f(@NotNull m2 m2Var) {
        this.keyboardActions = m2Var;
    }
}
