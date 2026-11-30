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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f21540a;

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
        private final c f21541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21542b;

        b(c cVar, int i6) {
            this.f21541a = cVar;
            this.f21542b = i6;
        }

        public int a() {
            return this.f21542b;
        }

        public c b() {
            return this.f21541a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f21547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f21548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f21549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f21550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f21551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f21552f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f21553g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f21554a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f21555b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f21556c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f21557d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f21558e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f21559f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f21560g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f21554a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!s.b.e(this.f21560g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + s.b.a(this.f21560g));
                }
                int i6 = this.f21560g;
                boolean zC = i6 != 0 ? s.b.c(i6) : this.f21559f;
                if (TextUtils.isEmpty(this.f21557d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f21557d) || !zC) {
                    return new d(this.f21554a, this.f21555b, this.f21556c, this.f21557d, this.f21558e, this.f21559f, this.f21560g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(boolean z5) {
                this.f21558e = z5;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f21556c = charSequence;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f21557d = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f21554a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z5, boolean z6, int i6) {
            this.f21547a = charSequence;
            this.f21548b = charSequence2;
            this.f21549c = charSequence3;
            this.f21550d = charSequence4;
            this.f21551e = z5;
            this.f21552f = z6;
            this.f21553g = i6;
        }

        public int a() {
            return this.f21553g;
        }

        public CharSequence b() {
            return this.f21549c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f21550d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f21548b;
        }

        public CharSequence e() {
            return this.f21547a;
        }

        public boolean f() {
            return this.f21551e;
        }

        @Deprecated
        public boolean g() {
            return this.f21552f;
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
        FragmentManager fragmentManager = this.f21540a;
        if (fragmentManager == null || fragmentManager.Z0()) {
            return;
        }
        e(this.f21540a).R(dVar, cVar);
    }

    private static s.d d(FragmentManager fragmentManager) {
        return (s.d) fragmentManager.o0("androidx.biometric.BiometricFragment");
    }

    private static s.d e(FragmentManager fragmentManager) {
        s.d dVarD = d(fragmentManager);
        if (dVarD != null) {
            return dVarD;
        }
        s.d dVarI0 = s.d.i0();
        fragmentManager.r().f(dVarI0, "androidx.biometric.BiometricFragment").l();
        fragmentManager.j0();
        return dVarI0;
    }

    private static g f(androidx.fragment.app.r rVar) {
        if (rVar != null) {
            return (g) new u1(rVar).a(g.class);
        }
        return null;
    }

    private void g(FragmentManager fragmentManager, g gVar, Executor executor, a aVar) {
        this.f21540a = fragmentManager;
        if (gVar != null) {
            if (executor != null) {
                gVar.b0(executor);
            }
            gVar.a0(aVar);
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
        private final Signature f21543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f21544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f21545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f21546d;

        public c(Signature signature) {
            this.f21543a = signature;
            this.f21544b = null;
            this.f21545c = null;
            this.f21546d = null;
        }

        public Cipher a() {
            return this.f21544b;
        }

        public IdentityCredential b() {
            return this.f21546d;
        }

        public Mac c() {
            return this.f21545c;
        }

        public Signature d() {
            return this.f21543a;
        }

        public c(Cipher cipher) {
            this.f21543a = null;
            this.f21544b = cipher;
            this.f21545c = null;
            this.f21546d = null;
        }

        public c(Mac mac) {
            this.f21543a = null;
            this.f21544b = null;
            this.f21545c = mac;
            this.f21546d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f21543a = null;
            this.f21544b = null;
            this.f21545c = null;
            this.f21546d = identityCredential;
        }
    }
}
