package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.ActivityC0848u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p005lifecycle.K;
import androidx.p005lifecycle.u;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f7201a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.biometric.f f7202b;

    /* JADX INFO: compiled from: BiometricFragment.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f7204b;

        a(int i5, CharSequence charSequence) {
            this.f7203a = i5;
            this.f7204b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7202b.D().a(this.f7203a, this.f7204b);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7202b.D().b();
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class c implements u<BiometricPrompt.b> {
        c() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(BiometricPrompt.b bVar) {
            if (bVar != null) {
                d.this.P(bVar);
                d.this.f7202b.d0(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BiometricFragment.java */
    class C0077d implements u<androidx.biometric.c> {
        C0077d() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(androidx.biometric.c cVar) {
            if (cVar != null) {
                d.this.M(cVar.b(), cVar.c());
                d.this.f7202b.a0(null);
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class e implements u<CharSequence> {
        e() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.O(charSequence);
                d.this.f7202b.a0(null);
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class f implements u<Boolean> {
        f() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.N();
                d.this.f7202b.b0(false);
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class g implements u<Boolean> {
        g() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.H()) {
                    d.this.R();
                } else {
                    d.this.Q();
                }
                d.this.f7202b.q0(false);
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class h implements u<Boolean> {
        h() {
        }

        @Override // androidx.p005lifecycle.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.w(1);
                d.this.A();
                d.this.f7202b.l0(false);
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7202b.m0(false);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f7215b;

        j(int i5, CharSequence charSequence) {
            this.f7214a = i5;
            this.f7215b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.S(this.f7214a, this.f7215b);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f7217a;

        k(BiometricPrompt.b bVar) {
            this.f7217a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f7202b.D().c(this.f7217a);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class m {
        static void a(android.hardware.biometrics.BiometricPrompt biometricPrompt, android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        static android.hardware.biometrics.BiometricPrompt c(android.hardware.biometrics.BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static android.hardware.biometrics.BiometricPrompt.Builder d(Context context) {
            return new android.hardware.biometrics.BiometricPrompt.Builder(context);
        }

        static void e(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class n {
        static void a(android.hardware.biometrics.BiometricPrompt.Builder builder, boolean z4) {
            builder.setConfirmationRequired(z4);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class o {
        static void a(android.hardware.biometrics.BiometricPrompt.Builder builder, int i5) {
            builder.setAllowedAuthenticators(i5);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class p implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f7219a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f7219a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<d> f7220a;

        q(d dVar) {
            this.f7220a = new WeakReference<>(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7220a.get() != null) {
                this.f7220a.get().d0();
            }
        }
    }

    /* JADX INFO: compiled from: BiometricFragment.java */
    private static class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<androidx.biometric.f> f7221a;

        r(androidx.biometric.f fVar) {
            this.f7221a = new WeakReference<>(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7221a.get() != null) {
                this.f7221a.get().k0(false);
            }
        }
    }

    private void B() {
        this.f7202b.t0(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            androidx.biometric.k kVar = (androidx.biometric.k) parentFragmentManager.n0("androidx.biometric.FingerprintDialogFragment");
            if (kVar != null) {
                if (kVar.isAdded()) {
                    kVar.x();
                } else {
                    parentFragmentManager.r().o(kVar).j();
                }
            }
        }
    }

    private int C() {
        Context context = getContext();
        return (context == null || !androidx.biometric.i.b(context, Build.MODEL)) ? 2000 : 0;
    }

    private void D(int i5) {
        if (i5 == -1) {
            Y(new BiometricPrompt.b(null, 1));
        } else {
            S(10, getString(R$string.generic_error_user_canceled));
        }
    }

    private boolean F() {
        ActivityC0848u activity = getActivity();
        return (activity == null || this.f7202b.F() == null || !androidx.biometric.i.c(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean G() {
        return false;
    }

    private boolean J() {
        return F() || G();
    }

    private void K() {
        ActivityC0848u activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerA = androidx.biometric.l.a(activity);
        if (keyguardManagerA == null) {
            S(12, getString(R$string.generic_error_no_keyguard));
            return;
        }
        CharSequence charSequenceO = this.f7202b.O();
        CharSequence charSequenceN = this.f7202b.N();
        CharSequence charSequenceG = this.f7202b.G();
        if (charSequenceN == null) {
            charSequenceN = charSequenceG;
        }
        Intent intentA = l.a(keyguardManagerA, charSequenceO, charSequenceN);
        if (intentA == null) {
            S(14, getString(R$string.generic_error_no_device_credential));
            return;
        }
        this.f7202b.i0(true);
        if (J()) {
            B();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    static d L() {
        return new d();
    }

    private void V(int i5, CharSequence charSequence) {
        if (this.f7202b.S()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f7202b.Q()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f7202b.e0(false);
            this.f7202b.E().execute(new a(i5, charSequence));
        }
    }

    private void X() {
        if (this.f7202b.Q()) {
            this.f7202b.E().execute(new b());
        } else {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        }
    }

    private void Y(BiometricPrompt.b bVar) {
        Z(bVar);
        A();
    }

    private void Z(BiometricPrompt.b bVar) {
        if (!this.f7202b.Q()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            this.f7202b.e0(false);
            this.f7202b.E().execute(new k(bVar));
        }
    }

    private void a0() {
        android.hardware.biometrics.BiometricPrompt.Builder builderD = m.d(requireContext().getApplicationContext());
        CharSequence charSequenceO = this.f7202b.O();
        CharSequence charSequenceN = this.f7202b.N();
        CharSequence charSequenceG = this.f7202b.G();
        if (charSequenceO != null) {
            m.h(builderD, charSequenceO);
        }
        if (charSequenceN != null) {
            m.g(builderD, charSequenceN);
        }
        if (charSequenceG != null) {
            m.e(builderD, charSequenceG);
        }
        CharSequence charSequenceM = this.f7202b.M();
        if (!TextUtils.isEmpty(charSequenceM)) {
            m.f(builderD, charSequenceM, this.f7202b.E(), this.f7202b.L());
        }
        n.a(builderD, this.f7202b.R());
        o.a(builderD, this.f7202b.w());
        u(m.c(builderD), getContext());
    }

    private void b0() {
        Context applicationContext = requireContext().getApplicationContext();
        p022e0.a aVarC = p022e0.a.c(applicationContext);
        int iX = x(aVarC);
        if (iX != 0) {
            S(iX, androidx.biometric.j.a(applicationContext, iX));
            return;
        }
        if (isAdded()) {
            this.f7202b.m0(true);
            if (!androidx.biometric.i.b(applicationContext, Build.MODEL)) {
                this.f7201a.postDelayed(new i(), 500L);
                androidx.biometric.k.R().N(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f7202b.f0(0);
            v(aVarC, applicationContext);
        }
    }

    private void c0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R$string.default_error_msg);
        }
        this.f7202b.p0(2);
        this.f7202b.n0(charSequence);
    }

    private static int x(p022e0.a aVar) {
        if (aVar.f()) {
            return !aVar.e() ? 11 : 0;
        }
        return 12;
    }

    private void y() {
        if (getActivity() == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new K(getActivity()).a(androidx.biometric.f.class);
        this.f7202b = fVar;
        fVar.A().i(this, new c());
        this.f7202b.y().i(this, new C0077d());
        this.f7202b.z().i(this, new e());
        this.f7202b.P().i(this, new f());
        this.f7202b.X().i(this, new g());
        this.f7202b.U().i(this, new h());
    }

    void A() {
        this.f7202b.t0(false);
        B();
        if (!this.f7202b.S() && isAdded()) {
            getParentFragmentManager().r().o(this).j();
        }
        Context context = getContext();
        if (context == null || !androidx.biometric.i.a(context, Build.MODEL)) {
            return;
        }
        this.f7202b.k0(true);
        this.f7201a.postDelayed(new r(this.f7202b), 600L);
    }

    boolean H() {
        return false;
    }

    void M(int i5, CharSequence charSequence) {
        if (!androidx.biometric.j.b(i5)) {
            i5 = 8;
        }
        getContext();
        if (!J()) {
            if (charSequence == null) {
                charSequence = getString(R$string.default_error_msg) + " " + i5;
            }
            S(i5, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = androidx.biometric.j.a(getContext(), i5);
        }
        if (i5 == 5) {
            int iB = this.f7202b.B();
            if (iB == 0 || iB == 3) {
                V(i5, charSequence);
            }
            A();
            return;
        }
        if (this.f7202b.V()) {
            S(i5, charSequence);
        } else {
            c0(charSequence);
            this.f7201a.postDelayed(new j(i5, charSequence), C());
        }
        this.f7202b.m0(true);
    }

    void N() {
        if (J()) {
            c0(getString(R$string.fingerprint_not_recognized));
        }
        X();
    }

    void O(CharSequence charSequence) {
        if (J()) {
            c0(charSequence);
        }
    }

    void P(BiometricPrompt.b bVar) {
        Y(bVar);
    }

    void Q() {
        CharSequence charSequenceM = this.f7202b.M();
        if (charSequenceM == null) {
            charSequenceM = getString(R$string.default_error_msg);
        }
        S(13, charSequenceM);
        w(2);
    }

    void R() {
        K();
    }

    void S(int i5, CharSequence charSequence) {
        V(i5, charSequence);
        A();
    }

    void d0() {
        if (this.f7202b.Y()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f7202b.t0(true);
        this.f7202b.e0(true);
        if (J()) {
            b0();
        } else {
            a0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i5 == 1) {
            this.f7202b.i0(false);
            D(i6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    void t(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        ActivityC0848u activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f7202b.s0(dVar);
        androidx.biometric.b.b(dVar, cVar);
        this.f7202b.j0(cVar);
        if (H()) {
            this.f7202b.r0(getString(R$string.confirm_device_credential_password));
        } else {
            this.f7202b.r0(null);
        }
        if (H() && androidx.biometric.e.c(activity).b(255) != 0) {
            this.f7202b.e0(true);
            K();
        } else if (this.f7202b.T()) {
            this.f7201a.postDelayed(new q(this), 600L);
        } else {
            d0();
        }
    }

    void u(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectC = androidx.biometric.h.c(this.f7202b.F());
        CancellationSignal cancellationSignalB = this.f7202b.C().b();
        p pVar = new p();
        android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallbackA = this.f7202b.x().a();
        try {
            if (cryptoObjectC == null) {
                m.b(biometricPrompt, cancellationSignalB, pVar, authenticationCallbackA);
            } else {
                m.a(biometricPrompt, cryptoObjectC, cancellationSignalB, pVar, authenticationCallbackA);
            }
        } catch (NullPointerException e5) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e5);
            S(1, context != null ? context.getString(R$string.default_error_msg) : "");
        }
    }

    void v(p022e0.a aVar, Context context) {
        try {
            aVar.b(androidx.biometric.h.d(this.f7202b.F()), 0, this.f7202b.C().c(), this.f7202b.x().b(), null);
        } catch (NullPointerException e5) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e5);
            S(1, androidx.biometric.j.a(context, 1));
        }
    }

    void w(int i5) {
        if (i5 == 3 || !this.f7202b.W()) {
            if (J()) {
                this.f7202b.f0(i5);
                if (i5 == 1) {
                    V(10, androidx.biometric.j.a(getContext(), 10));
                }
            }
            this.f7202b.C().a();
        }
    }
}
