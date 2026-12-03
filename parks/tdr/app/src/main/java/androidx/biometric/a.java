package androidx.biometric;

/* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private android.hardware.biometrics.BiometricPrompt.AuthenticationCallback f7194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e0.a.c f7195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f7196c;

    /* JADX INFO: renamed from: androidx.biometric.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    class C0075a extends e0.a.c {
        C0075a() {
        }

        @Override // e0.a.c
        public void a(int i5, CharSequence charSequence) {
            a.this.f7196c.a(i5, charSequence);
        }

        @Override // e0.a.c
        public void b() {
            a.this.f7196c.b();
        }

        @Override // e0.a.c
        public void c(int i5, CharSequence charSequence) {
            a.this.f7196c.c(charSequence);
        }

        @Override // e0.a.c
        public void d(e0.a.d dVar) {
            a.this.f7196c.d(new BiometricPrompt.b(dVar != null ? h.b(dVar.a()) : null, 2));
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

        void a(int i5, CharSequence charSequence) {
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
        this.f7196c = dVar;
    }

    android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a() {
        if (this.f7194a == null) {
            this.f7194a = b.a(this.f7196c);
        }
        return this.f7194a;
    }

    e0.a.c b() {
        if (this.f7195b == null) {
            this.f7195b = new C0075a();
        }
        return this.f7195b;
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    private static class b {
        static android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a(d dVar) {
            return new C0076a(dVar);
        }

        /* JADX INFO: renamed from: androidx.biometric.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
        class C0076a extends android.hardware.biometrics.BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f7198a;

            C0076a(d dVar) {
                this.f7198a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i5, CharSequence charSequence) {
                this.f7198a.a(i5, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f7198a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
                this.f7198a.d(new BiometricPrompt.b(authenticationResult != null ? h.a(authenticationResult.getCryptoObject()) : null, authenticationResult != null ? c.a(authenticationResult) : -1));
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i5, CharSequence charSequence) {
            }
        }
    }
}
