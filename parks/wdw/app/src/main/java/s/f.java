package s;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f20869a;

    public static abstract class a {
        public void onAuthenticationError(int i6, CharSequence charSequence) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(b bVar) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f20870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20871b;

        b(c cVar, int i6) {
            this.f20870a = cVar;
            this.f20871b = i6;
        }

        public int a() {
            return this.f20871b;
        }

        public c b() {
            return this.f20870a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f20876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f20877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f20878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f20879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f20880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f20881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f20882g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f20883a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f20884b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f20885c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f20886d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f20887e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f20888f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f20889g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f20883a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!s.b.e(this.f20889g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + s.b.a(this.f20889g));
                }
                int i6 = this.f20889g;
                boolean zC = i6 != 0 ? s.b.c(i6) : this.f20888f;
                if (TextUtils.isEmpty(this.f20886d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f20886d) || !zC) {
                    return new d(this.f20883a, this.f20884b, this.f20885c, this.f20886d, this.f20887e, this.f20888f, this.f20889g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(boolean z5) {
                this.f20887e = z5;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f20885c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f20886d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f20883a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z5, boolean z6, int i6) {
            this.f20876a = charSequence;
            this.f20877b = charSequence2;
            this.f20878c = charSequence3;
            this.f20879d = charSequence4;
            this.f20880e = z5;
            this.f20881f = z6;
            this.f20882g = i6;
        }

        public int a() {
            return this.f20882g;
        }

        public CharSequence b() {
            return this.f20878c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f20879d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f20877b;
        }

        public CharSequence e() {
            return this.f20876a;
        }

        public boolean f() {
            return this.f20880e;
        }

        @Deprecated
        public boolean g() {
            return this.f20881f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public f(androidx.fragment.app.r rVar, Executor executor, a aVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        g(rVar.getSupportFragmentManager(), f(rVar), executor, aVar);
    }

    private void c(d dVar, c cVar) {
        FragmentManager fragmentManager = this.f20869a;
        if (fragmentManager == null || fragmentManager.a1()) {
            return;
        }
        e(this.f20869a).h0(dVar, cVar);
    }

    private static s.d d(FragmentManager fragmentManager) {
        return (s.d) fragmentManager.p0("androidx.biometric.BiometricFragment");
    }

    private static s.d e(FragmentManager fragmentManager) {
        s.d dVarD = d(fragmentManager);
        if (dVarD != null) {
            return dVarD;
        }
        s.d dVarX0 = s.d.x0();
        fragmentManager.r().f(dVarX0, "androidx.biometric.BiometricFragment").l();
        fragmentManager.k0();
        return dVarX0;
    }

    private static g f(androidx.fragment.app.r rVar) {
        if (rVar != null) {
            return (g) new u1(rVar).a(g.class);
        }
        return null;
    }

    private void g(FragmentManager fragmentManager, g gVar, Executor executor, a aVar) {
        this.f20869a = fragmentManager;
        if (gVar != null) {
            if (executor != null) {
                gVar.b0(executor);
            }
            gVar.Z(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        c(dVar, null);
    }

    public void b(d dVar, c cVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
        int iB = s.b.b(dVar, cVar);
        if (s.b.f(iB)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && s.b.c(iB)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        c(dVar, cVar);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f20872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f20873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f20874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f20875d;

        public c(Signature signature) {
            this.f20872a = signature;
            this.f20873b = null;
            this.f20874c = null;
            this.f20875d = null;
        }

        public Cipher a() {
            return this.f20873b;
        }

        public IdentityCredential b() {
            return this.f20875d;
        }

        public Mac c() {
            return this.f20874c;
        }

        public Signature d() {
            return this.f20872a;
        }

        public c(Cipher cipher) {
            this.f20872a = null;
            this.f20873b = cipher;
            this.f20874c = null;
            this.f20875d = null;
        }

        public c(Mac mac) {
            this.f20872a = null;
            this.f20873b = null;
            this.f20874c = mac;
            this.f20875d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f20872a = null;
            this.f20873b = null;
            this.f20874c = null;
            this.f20875d = identityCredential;
        }
    }
}
