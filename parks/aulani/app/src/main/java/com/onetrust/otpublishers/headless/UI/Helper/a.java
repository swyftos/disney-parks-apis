package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a implements DefaultLifecycleObserver {
    public final Observer<LifecycleOwner> a;
    public final /* synthetic */ b<ViewBinding> b;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.Helper.a$a, reason: collision with other inner class name */
    public static final class C0021a implements DefaultLifecycleObserver {
        public final /* synthetic */ b<ViewBinding> a;

        public C0021a(b<ViewBinding> bVar) {
            this.a = bVar;
        }

        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            this.a.c = null;
        }
    }

    public a(final b<ViewBinding> bVar) {
        this.b = bVar;
        this.a = new Observer() { // from class: com.onetrust.otpublishers.headless.UI.Helper.a$$ExternalSyntheticLambda0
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
        lifecycleOwner.getLifecycle().addObserver(new C0021a(bVar));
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
