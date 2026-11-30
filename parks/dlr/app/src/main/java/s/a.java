package s;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BiometricPrompt.AuthenticationCallback f21507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o4.a.AbstractC0240a f21508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f21509c;

    /* JADX INFO: renamed from: s.a$a, reason: collision with other inner class name */
    class C0261a extends o4.a.AbstractC0240a {
        C0261a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: s.a$b$a, reason: collision with other inner class name */
        class C0262a extends BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f21511a;

            C0262a(d dVar) {
                this.f21511a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i6, CharSequence charSequence) {
                this.f21511a.a(i6, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f21511a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i6, CharSequence charSequence) {
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                f.c cVarB = authenticationResult != null ? i.b(authenticationResult.getCryptoObject()) : null;
                int i6 = Build.VERSION.SDK_INT;
                int iA = -1;
                if (i6 >= 30) {
                    if (authenticationResult != null) {
                        iA = c.a(authenticationResult);
                    }
                } else if (i6 != 29) {
                    iA = 2;
                }
                this.f21511a.c(new f.b(cVarB, iA));
            }
        }

        static BiometricPrompt.AuthenticationCallback a(d dVar) {
            return new C0262a(dVar);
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
        this.f21509c = dVar;
    }

    BiometricPrompt.AuthenticationCallback a() {
        if (this.f21507a == null) {
            this.f21507a = b.a(this.f21509c);
        }
        return this.f21507a;
    }

    o4.a.AbstractC0240a b() {
        if (this.f21508b == null) {
            this.f21508b = new C0261a();
        }
        return this.f21508b;
    }
}
