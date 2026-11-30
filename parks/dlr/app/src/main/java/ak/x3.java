package ak;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class x3 implements androidx.view.e0 {
    public boolean a;
    public final androidx.view.g0 b;

    public static final class a extends qm {
        public a() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            x3 x3Var = x3.this;
            if (x3Var.a) {
                return;
            }
            androidx.view.g0 g0Var = x3Var.b;
            if (g0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("registry");
                g0Var = null;
            }
            g0Var.i(androidx.lifecycle.u.a.ON_CREATE);
            x3.this.a = true;
        }
    }

    public x3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(aVar);
        }
        androidx.view.g0 g0Var = new androidx.view.g0(this);
        Intrinsics.checkNotNullParameter(g0Var, "<set-?>");
        this.b = g0Var;
    }

    @Override // androidx.view.e0
    @NotNull
    public final androidx.view.u getLifecycle() {
        androidx.view.g0 g0Var = this.b;
        if (g0Var != null) {
            return g0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registry");
        return null;
    }
}
