package yj;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x3 implements androidx.lifecycle.e0 {
    public boolean a;
    public final androidx.lifecycle.g0 b;

    public static final class a extends qm {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            x3 x3Var = x3.this;
            if (x3Var.a) {
                return;
            }
            androidx.lifecycle.g0 g0Var = x3Var.b;
            if (g0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("registry");
                g0Var = null;
            }
            g0Var.i(androidx.lifecycle.u.a.ON_CREATE);
            x3.this.a = true;
        }
    }

    public x3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(aVar);
        }
        androidx.lifecycle.g0 g0Var = new androidx.lifecycle.g0(this);
        Intrinsics.checkNotNullParameter(g0Var, "<set-?>");
        this.b = g0Var;
    }

    public final androidx.lifecycle.u getLifecycle() {
        androidx.lifecycle.g0 g0Var = this.b;
        if (g0Var != null) {
            return g0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registry");
        return null;
    }
}
