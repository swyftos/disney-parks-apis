package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b implements DefaultLifecycleObserver {

    @NotNull
    public final s0<e0> a;
    public final /* synthetic */ c<z9.a> b;

    public static final class a implements DefaultLifecycleObserver {
        public final /* synthetic */ c<z9.a> a;

        public a(c<z9.a> cVar) {
            this.a = cVar;
        }

        public final void onDestroy(@NotNull e0 e0Var) {
            Intrinsics.checkNotNullParameter(e0Var, "owner");
            this.a.c = null;
        }
    }

    public b(final c<z9.a> cVar) {
        this.b = cVar;
        this.a = new s0() { // from class: com.onetrust.otpublishers.headless.UI.Helper.a
            public final void onChanged(Object obj) {
                b.a(cVar, (e0) obj);
            }
        };
    }

    public static final void a(c cVar, e0 e0Var) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        if (e0Var == null) {
            return;
        }
        e0Var.getLifecycle().a(new a(cVar));
    }

    public final void onCreate(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().observeForever(this.a);
    }

    public final void onDestroy(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().removeObserver(this.a);
    }
}
