package com.onetrust.otpublishers.headless.cmp.ui.helper;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a implements DefaultLifecycleObserver {
    public final Observer<LifecycleOwner> a;
    public final /* synthetic */ b<ViewBinding> b;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.helper.a$a, reason: collision with other inner class name */
    public static final class C0067a implements DefaultLifecycleObserver {
        public final /* synthetic */ b<ViewBinding> a;

        public C0067a(b<ViewBinding> bVar) {
            this.a = bVar;
        }

        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            this.a.c = null;
        }
    }

    public a(final b<ViewBinding> bVar) {
        this.b = bVar;
        this.a = new Observer() { // from class: com.onetrust.otpublishers.headless.cmp.ui.helper.a$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                a.a(bVar, (LifecycleOwner) obj);
            }
        };
    }

    public static final void a(b bVar, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        if (lifecycleOwner == null) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new C0067a(bVar));
    }

    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().observeForever(this.a);
    }

    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.b.a.getViewLifecycleOwnerLiveData().removeObserver(this.a);
    }
}
