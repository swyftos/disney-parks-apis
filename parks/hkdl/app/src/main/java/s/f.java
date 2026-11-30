package s;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.p001lifecycle.u1;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f21466a;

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
        private final c f21467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21468b;

        b(c cVar, int i6) {
            this.f21467a = cVar;
            this.f21468b = i6;
        }

        public int a() {
            return this.f21468b;
        }

        public c b() {
            return this.f21467a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f21473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f21474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f21475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f21476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f21477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f21478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f21479g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f21480a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f21481b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f21482c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f21483d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f21484e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f21485f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f21486g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f21480a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!s.b.e(this.f21486g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + s.b.a(this.f21486g));
                }
                int i6 = this.f21486g;
                boolean zC = i6 != 0 ? s.b.c(i6) : this.f21485f;
                if (TextUtils.isEmpty(this.f21483d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f21483d) || !zC) {
                    return new d(this.f21480a, this.f21481b, this.f21482c, this.f21483d, this.f21484e, this.f21485f, this.f21486g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(boolean z6) {
                this.f21484e = z6;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f21482c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f21483d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f21481b = charSequence;
                return this;
            }

            public a f(CharSequence charSequence) {
                this.f21480a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z6, boolean z7, int i6) {
            this.f21473a = charSequence;
            this.f21474b = charSequence2;
            this.f21475c = charSequence3;
            this.f21476d = charSequence4;
            this.f21477e = z6;
            this.f21478f = z7;
            this.f21479g = i6;
        }

        public int a() {
            return this.f21479g;
        }

        public CharSequence b() {
            return this.f21475c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f21476d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f21474b;
        }

        public CharSequence e() {
            return this.f21473a;
        }

        public boolean f() {
            return this.f21477e;
        }

        @Deprecated
        public boolean g() {
            return this.f21478f;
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
        FragmentManager fragmentManager = this.f21466a;
        if (fragmentManager == null || fragmentManager.Z0()) {
            return;
        }
        e(this.f21466a).p2(dVar, cVar);
    }

    private static s.d d(FragmentManager fragmentManager) {
        return (s.d) fragmentManager.o0("androidx.biometric.BiometricFragment");
    }

    private static s.d e(FragmentManager fragmentManager) {
        s.d dVarD = d(fragmentManager);
        if (dVarD != null) {
            return dVarD;
        }
        s.d dVarD2 = s.d.D2();
        fragmentManager.r().f(dVarD2, "androidx.biometric.BiometricFragment").l();
        fragmentManager.k0();
        return dVarD2;
    }

    private static g f(androidx.fragment.app.r rVar) {
        if (rVar != null) {
            return (g) new u1(rVar).a(g.class);
        }
        return null;
    }

    private void g(FragmentManager fragmentManager, g gVar, Executor executor, a aVar) {
        this.f21466a = fragmentManager;
        if (gVar != null) {
            if (executor != null) {
                gVar.o0(executor);
            }
            gVar.n0(aVar);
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
        private final Signature f21469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f21470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f21471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f21472d;

        public c(Signature signature) {
            this.f21469a = signature;
            this.f21470b = null;
            this.f21471c = null;
            this.f21472d = null;
        }

        public Cipher a() {
            return this.f21470b;
        }

        public IdentityCredential b() {
            return this.f21472d;
        }

        public Mac c() {
            return this.f21471c;
        }

        public Signature d() {
            return this.f21469a;
        }

        public c(Cipher cipher) {
            this.f21469a = null;
            this.f21470b = cipher;
            this.f21471c = null;
            this.f21472d = null;
        }

        public c(Mac mac) {
            this.f21469a = null;
            this.f21470b = null;
            this.f21471c = mac;
            this.f21472d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f21469a = null;
            this.f21470b = null;
            this.f21471c = null;
            this.f21472d = identityCredential;
        }
    }
}
