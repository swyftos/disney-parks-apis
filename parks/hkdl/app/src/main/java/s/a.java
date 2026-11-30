package s;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BiometricPrompt.AuthenticationCallback f21433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k4.a.AbstractC0238a f21434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f21435c;

    /* JADX INFO: renamed from: s.a$a, reason: collision with other inner class name */
    class C0278a extends k4.a.AbstractC0238a {
        C0278a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: s.a$b$a, reason: collision with other inner class name */
        class C0279a extends BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f21437a;

            C0279a(d dVar) {
                this.f21437a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i6, CharSequence charSequence) {
                this.f21437a.a(i6, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f21437a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i6, CharSequence charSequence) {
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                f.c cVarB = authenticationResult != null ? i.b(b.b(authenticationResult)) : null;
                int i6 = Build.VERSION.SDK_INT;
                int iA = -1;
                if (i6 >= 30) {
                    if (authenticationResult != null) {
                        iA = c.a(authenticationResult);
                    }
                } else if (i6 != 29) {
                    iA = 2;
                }
                this.f21437a.c(new f.b(cVarB, iA));
            }
        }

        static BiometricPrompt.AuthenticationCallback a(d dVar) {
            return new C0279a(dVar);
        }

        static BiometricPrompt.CryptoObject b(BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getCryptoObject();
        }
    }

    private static class c {
        static int a(BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    static class d {
        d() {
        }

        void a(int i6, CharSequence charSequence) {
            throw null;
        }

        void b() {
            throw null;
        }

        void c(f.b bVar) {
            throw null;
        }
    }

    a(d dVar) {
        this.f21435c = dVar;
    }

    BiometricPrompt.AuthenticationCallback a() {
        if (this.f21433a == null) {
            this.f21433a = b.a(this.f21435c);
        }
        return this.f21433a;
    }

    k4.a.AbstractC0238a b() {
        if (this.f21434b == null) {
            this.f21434b = new C0278a();
        }
        return this.f21434b;
    }
}
