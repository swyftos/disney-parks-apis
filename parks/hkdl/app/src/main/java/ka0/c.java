package ka0;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class c {
    private final d a = a();
    private final ka0.b b;
    private final View c;

    private static class b implements d {
        private OnBackInvokedCallback a;

        private b() {
        }

        @Override // ka0.c.d
        public void a(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.a);
            this.a = null;
        }

        @Override // ka0.c.d
        public void b(ka0.b bVar, View view, boolean z) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.a = onBackInvokedCallbackC;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z ? 1000000 : 0, onBackInvokedCallbackC);
            }
        }

        OnBackInvokedCallback c(final ka0.b bVar) {
            Objects.requireNonNull(bVar);
            return new OnBackInvokedCallback() { // from class: ka0.d
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    bVar.c();
                }
            };
        }

        boolean d() {
            return this.a != null;
        }
    }

    /* JADX INFO: renamed from: ka0.c$c, reason: collision with other inner class name */
    private static class C0012c extends b {

        /* JADX INFO: renamed from: ka0.c$c$a */
        class a implements OnBackAnimationCallback {
            final /* synthetic */ ka0.b a;

            a(ka0.b bVar) {
                this.a = bVar;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                if (C0012c.this.d()) {
                    this.a.d();
                }
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.a.c();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                if (C0012c.this.d()) {
                    this.a.b(new androidx.activity.e(backEvent));
                }
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                if (C0012c.this.d()) {
                    this.a.a(new androidx.activity.e(backEvent));
                }
            }
        }

        private C0012c() {
            super();
        }

        @Override // ka0.c.b
        OnBackInvokedCallback c(ka0.b bVar) {
            return new a(bVar);
        }
    }

    private interface d {
        void a(View view);

        void b(ka0.b bVar, View view, boolean z);
    }

    public c(ka0.b bVar, View view) {
        this.b = bVar;
        this.c = view;
    }

    private static d a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            return new C0012c();
        }
        if (i >= 33) {
            return new b();
        }
        return null;
    }

    private void c(boolean z) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.b(this.b, this.c, z);
        }
    }

    public void b() {
        c(false);
    }

    public void d() {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(this.c);
        }
    }
}
