package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.ActivityC0848u;
import androidx.fragment.app.FragmentManager;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.K;
import androidx.p005lifecycle.v;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class BiometricPrompt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f7172a;

    private static class ResetCallbackObserver implements InterfaceC0866l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f7173a;

        @v(AbstractC0862h.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f7173a.get() != null) {
                this.f7173a.get().Z();
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f7174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7175b;

        b(c cVar, int i5) {
            this.f7174a = cVar;
            this.f7175b = i5;
        }

        public int a() {
            return this.f7175b;
        }

        public c b() {
            return this.f7174a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f7180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f7181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f7182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f7183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f7184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f7185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7186g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f7187a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f7188b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f7189c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f7190d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f7191e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f7192f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f7193g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f7187a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.b.e(this.f7193g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.f7193g));
                }
                int i5 = this.f7193g;
                boolean zC = i5 != 0 ? androidx.biometric.b.c(i5) : this.f7192f;
                if (TextUtils.isEmpty(this.f7190d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f7190d) || !zC) {
                    return new d(this.f7187a, this.f7188b, this.f7189c, this.f7190d, this.f7191e, this.f7192f, this.f7193g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(boolean z4) {
                this.f7191e = z4;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f7189c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f7190d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f7187a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z4, boolean z5, int i5) {
            this.f7180a = charSequence;
            this.f7181b = charSequence2;
            this.f7182c = charSequence3;
            this.f7183d = charSequence4;
            this.f7184e = z4;
            this.f7185f = z5;
            this.f7186g = i5;
        }

        public int a() {
            return this.f7186g;
        }

        public CharSequence b() {
            return this.f7182c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f7183d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f7181b;
        }

        public CharSequence e() {
            return this.f7180a;
        }

        public boolean f() {
            return this.f7184e;
        }

        @Deprecated
        public boolean g() {
            return this.f7185f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(ActivityC0848u activityC0848u, Executor executor, a aVar) {
        if (activityC0848u == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        f(activityC0848u.getSupportFragmentManager(), e(activityC0848u), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        FragmentManager fragmentManager = this.f7172a;
        if (fragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (fragmentManager.W0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f7172a).t(dVar, cVar);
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
        androidx.biometric.d dVarL = androidx.biometric.d.L();
        fragmentManager.r().e(dVarL, "androidx.biometric.BiometricFragment").j();
        fragmentManager.j0();
        return dVarL;
    }

    private static f e(ActivityC0848u activityC0848u) {
        if (activityC0848u != null) {
            return (f) new K(activityC0848u).a(f.class);
        }
        return null;
    }

    private void f(FragmentManager fragmentManager, f fVar, Executor executor, a aVar) {
        this.f7172a = fragmentManager;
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
        private final Signature f7176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f7177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f7178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f7179d;

        public c(Signature signature) {
            this.f7176a = signature;
            this.f7177b = null;
            this.f7178c = null;
            this.f7179d = null;
        }

        public Cipher a() {
            return this.f7177b;
        }

        public IdentityCredential b() {
            return this.f7179d;
        }

        public Mac c() {
            return this.f7178c;
        }

        public Signature d() {
            return this.f7176a;
        }

        public c(Cipher cipher) {
            this.f7176a = null;
            this.f7177b = cipher;
            this.f7178c = null;
            this.f7179d = null;
        }

        public c(Mac mac) {
            this.f7176a = null;
            this.f7177b = null;
            this.f7178c = mac;
            this.f7179d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f7176a = null;
            this.f7177b = null;
            this.f7178c = null;
            this.f7179d = identityCredential;
        }
    }

    public static abstract class a {
        public void b() {
        }

        public void c(b bVar) {
        }

        public void a(int i5, CharSequence charSequence) {
        }
    }
}
