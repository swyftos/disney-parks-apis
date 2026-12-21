package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.v;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class BiometricPrompt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f16524a;

    private static class ResetCallbackObserver implements InterfaceC2339l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f16525a;

        @v(AbstractC2335h.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f16525a.get() != null) {
                this.f16525a.get().Z();
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f16526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16527b;

        b(c cVar, int i10) {
            this.f16526a = cVar;
            this.f16527b = i10;
        }

        public int a() {
            return this.f16527b;
        }

        public c b() {
            return this.f16526a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f16532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f16533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f16534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f16535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f16536e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f16537f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f16538g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f16539a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f16540b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f16541c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f16542d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f16543e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f16544f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f16545g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f16539a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.b.e(this.f16545g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.f16545g));
                }
                int i10 = this.f16545g;
                boolean zC = i10 != 0 ? androidx.biometric.b.c(i10) : this.f16544f;
                if (TextUtils.isEmpty(this.f16542d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f16542d) || !zC) {
                    return new d(this.f16539a, this.f16540b, this.f16541c, this.f16542d, this.f16543e, this.f16544f, this.f16545g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(boolean z10) {
                this.f16543e = z10;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f16541c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f16542d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f16539a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f16532a = charSequence;
            this.f16533b = charSequence2;
            this.f16534c = charSequence3;
            this.f16535d = charSequence4;
            this.f16536e = z10;
            this.f16537f = z11;
            this.f16538g = i10;
        }

        public int a() {
            return this.f16538g;
        }

        public CharSequence b() {
            return this.f16534c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f16535d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f16533b;
        }

        public CharSequence e() {
            return this.f16532a;
        }

        public boolean f() {
            return this.f16536e;
        }

        @Deprecated
        public boolean g() {
            return this.f16537f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(ActivityC2321u activityC2321u, Executor executor, a aVar) {
        if (activityC2321u == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        f(activityC2321u.getSupportFragmentManager(), e(activityC2321u), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        FragmentManager fragmentManager = this.f16524a;
        if (fragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (fragmentManager.W0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f16524a).t(dVar, cVar);
        }
    }

    private static androidx.biometric.d c(FragmentManager fragmentManager) {
        return (androidx.biometric.d) fragmentManager.n0("androidx.biometric.BiometricFragment");
    }

    private static androidx.biometric.d d(FragmentManager fragmentManager) {
        androidx.biometric.d dVarC = c(fragmentManager);
        if (dVarC != null) {
            return dVarC;
        }
        androidx.biometric.d dVarJ = androidx.biometric.d.J();
        fragmentManager.r().e(dVarJ, "androidx.biometric.BiometricFragment").j();
        fragmentManager.j0();
        return dVarJ;
    }

    private static f e(ActivityC2321u activityC2321u) {
        if (activityC2321u != null) {
            return (f) new K(activityC2321u).a(f.class);
        }
        return null;
    }

    private void f(FragmentManager fragmentManager, f fVar, Executor executor, a aVar) {
        this.f16524a = fragmentManager;
        if (fVar != null) {
            if (executor != null) {
                fVar.h0(executor);
            }
            fVar.g0(aVar);
        }
    }

    public void a(d dVar, c cVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
        if (androidx.biometric.b.f(androidx.biometric.b.b(dVar, cVar))) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        b(dVar, cVar);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f16528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f16529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f16530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f16531d;

        public c(Signature signature) {
            this.f16528a = signature;
            this.f16529b = null;
            this.f16530c = null;
            this.f16531d = null;
        }

        public Cipher a() {
            return this.f16529b;
        }

        public IdentityCredential b() {
            return this.f16531d;
        }

        public Mac c() {
            return this.f16530c;
        }

        public Signature d() {
            return this.f16528a;
        }

        public c(Cipher cipher) {
            this.f16528a = null;
            this.f16529b = cipher;
            this.f16530c = null;
            this.f16531d = null;
        }

        public c(Mac mac) {
            this.f16528a = null;
            this.f16529b = null;
            this.f16530c = mac;
            this.f16531d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f16528a = null;
            this.f16529b = null;
            this.f16530c = null;
            this.f16531d = identityCredential;
        }
    }

    public static abstract class a {
        public void b() {
        }

        public void c(b bVar) {
        }

        public void a(int i10, CharSequence charSequence) {
        }
    }
}
