package androidx.biometric;

/* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private android.hardware.biometrics.BiometricPrompt.AuthenticationCallback f16546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d0.a.c f16547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f16548c;

    /* JADX INFO: renamed from: androidx.biometric.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    class C0191a extends d0.a.c {
        C0191a() {
        }

        @Override // d0.a.c
        public void a(int i10, CharSequence charSequence) {
            a.this.f16548c.a(i10, charSequence);
        }

        @Override // d0.a.c
        public void b() {
            a.this.f16548c.b();
        }

        @Override // d0.a.c
        public void c(int i10, CharSequence charSequence) {
            a.this.f16548c.c(charSequence);
        }

        @Override // d0.a.c
        public void d(d0.a.d dVar) {
            a.this.f16548c.d(new BiometricPrompt.b(dVar != null ? h.b(dVar.a()) : null, 2));
        }
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    private static class c {
        static int a(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    static class d {
        d() {
        }

        void a(int i10, CharSequence charSequence) {
            throw null;
        }

        void b() {
            throw null;
        }

        void c(CharSequence charSequence) {
            throw null;
        }

        void d(BiometricPrompt.b bVar) {
            throw null;
        }
    }

    a(d dVar) {
        this.f16548c = dVar;
    }

    android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a() {
        if (this.f16546a == null) {
            this.f16546a = b.a(this.f16548c);
        }
        return this.f16546a;
    }

    d0.a.c b() {
        if (this.f16547b == null) {
            this.f16547b = new C0191a();
        }
        return this.f16547b;
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    private static class b {
        static android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a(d dVar) {
            return new C0192a(dVar);
        }

        /* JADX INFO: renamed from: androidx.biometric.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
        class C0192a extends android.hardware.biometrics.BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f16550a;

            C0192a(d dVar) {
                this.f16550a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f16550a.a(i10, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f16550a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
                this.f16550a.d(new BiometricPrompt.b(authenticationResult != null ? h.a(authenticationResult.getCryptoObject()) : null, authenticationResult != null ? c.a(authenticationResult) : -1));
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }
        }
    }
}
