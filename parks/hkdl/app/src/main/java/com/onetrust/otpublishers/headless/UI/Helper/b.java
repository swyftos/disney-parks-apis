package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b implements DefaultLifecycleObserver {
    public final s0<e0> a;
    public final /* synthetic */ c<s9.a> b;

    public static final class a implements DefaultLifecycleObserver {
        public final /* synthetic */ c<s9.a> a;

        public a(c<s9.a> cVar) {
            this.a = cVar;
        }

        public final void onDestroy(e0 e0Var) {
            Intrinsics.checkNotNullParameter(e0Var, "owner");
            this.a.c = null;
        }
    }

    public b(final c<s9.a> cVar) {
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

    public final void onCreate(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().observeForever(this.a);
    }

    public final void onDestroy(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().removeObserver(this.a);
    }
}
