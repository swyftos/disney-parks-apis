package s;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f20843a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s.g f20844b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f20846b;

        a(int i6, CharSequence charSequence) {
            this.f20845a = i6;
            this.f20846b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f20844b.y().onAuthenticationError(this.f20845a, this.f20846b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f20844b.y().onAuthenticationFailed();
        }
    }

    class c implements s0<s.f.b> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(s.f.b bVar) {
            if (bVar != null) {
                d.this.B0(bVar);
                d.this.f20844b.W(null);
            }
        }
    }

    /* JADX INFO: renamed from: s.d$d, reason: collision with other inner class name */
    class C0263d implements s0<s.c> {
        C0263d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(s.c cVar) {
            if (cVar != null) {
                d.this.y0(cVar.b(), cVar.c());
                d.this.f20844b.U(null);
            }
        }
    }

    class e implements s0<CharSequence> {
        e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.A0(charSequence);
                d.this.f20844b.U(null);
            }
        }
    }

    class f implements s0<Boolean> {
        f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.z0();
                d.this.f20844b.V(false);
            }
        }
    }

    class g implements s0<Boolean> {
        g() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.u0()) {
                    d.this.D0();
                } else {
                    d.this.C0();
                }
                d.this.f20844b.l0(false);
            }
        }
    }

    class h implements s0<Boolean> {
        h() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.l0(1);
                d.this.dismiss();
                d.this.f20844b.f0(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f20844b.g0(false);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f20857b;

        j(int i6, CharSequence charSequence) {
            this.f20856a = i6;
            this.f20857b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.E0(this.f20856a, this.f20857b);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.f.b f20859a;

        k(s.f.b bVar) {
            this.f20859a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f20844b.y().onAuthenticationSucceeded(this.f20859a);
        }
    }

    private static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    private static class m {
        static void a(BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        static BiometricPrompt c(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static BiometricPrompt.Builder d(Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class n {
        static void a(BiometricPrompt.Builder builder, boolean z5) {
            builder.setConfirmationRequired(z5);
        }

        static void b(BiometricPrompt.Builder builder, boolean z5) {
            builder.setDeviceCredentialAllowed(z5);
        }
    }

    private static class o {
        static void a(BiometricPrompt.Builder builder, int i6) {
            builder.setAllowedAuthenticators(i6);
        }
    }

    private static class p implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f20861a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f20861a.post(runnable);
        }
    }

    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<d> f20862a;

        q(d dVar) {
            this.f20862a = new WeakReference<>(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f20862a.get() != null) {
                this.f20862a.get().Q0();
            }
        }
    }

    private static class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f20863a;

        r(s.g gVar) {
            this.f20863a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f20863a.get() != null) {
                this.f20863a.get().e0(false);
            }
        }
    }

    private static class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f20864a;

        s(s.g gVar) {
            this.f20864a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f20864a.get() != null) {
                this.f20864a.get().k0(false);
            }
        }
    }

    private void F0(int i6, CharSequence charSequence) {
        if (!this.f20844b.N() && this.f20844b.L()) {
            this.f20844b.X(false);
            this.f20844b.z().execute(new a(i6, charSequence));
        }
    }

    private void G0() {
        if (this.f20844b.L()) {
            this.f20844b.z().execute(new b());
        }
    }

    private void K0(s.f.b bVar) {
        L0(bVar);
        dismiss();
    }

    private void L0(s.f.b bVar) {
        if (this.f20844b.L()) {
            this.f20844b.X(false);
            this.f20844b.z().execute(new k(bVar));
        }
    }

    private void M0() {
        BiometricPrompt.Builder builderD = m.d(requireContext().getApplicationContext());
        CharSequence charSequenceJ = this.f20844b.J();
        CharSequence charSequenceI = this.f20844b.I();
        CharSequence charSequenceB = this.f20844b.B();
        if (charSequenceJ != null) {
            m.h(builderD, charSequenceJ);
        }
        if (charSequenceI != null) {
            m.g(builderD, charSequenceI);
        }
        if (charSequenceB != null) {
            m.e(builderD, charSequenceB);
        }
        CharSequence charSequenceH = this.f20844b.H();
        if (!TextUtils.isEmpty(charSequenceH)) {
            m.f(builderD, charSequenceH, this.f20844b.z(), this.f20844b.G());
        }
        int i6 = Build.VERSION.SDK_INT;
        n.a(builderD, this.f20844b.M());
        int iR = this.f20844b.r();
        if (i6 >= 30) {
            o.a(builderD, iR);
        } else {
            n.b(builderD, s.b.c(iR));
        }
        j0(m.c(builderD), getContext());
    }

    private void O0() {
        Context applicationContext = requireContext().getApplicationContext();
        o4.a aVarB = o4.a.b(applicationContext);
        int iM0 = m0(aVarB);
        if (iM0 != 0) {
            E0(iM0, s.k.a(applicationContext, iM0));
            return;
        }
        if (isAdded()) {
            this.f20844b.g0(true);
            if (!s.j.d(applicationContext, Build.MODEL)) {
                this.f20843a.postDelayed(new i(), 500L);
                s.l.l0().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f20844b.Y(0);
            k0(aVarB, applicationContext);
        }
    }

    private void P0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(s.s.default_error_msg);
        }
        this.f20844b.j0(2);
        this.f20844b.h0(charSequence);
    }

    private static int m0(o4.a aVar) {
        if (aVar.d()) {
            return !aVar.c() ? 11 : 0;
        }
        return 12;
    }

    private void o0() {
        if (getActivity() == null) {
            return;
        }
        s.g gVar = (s.g) new u1(getActivity()).a(s.g.class);
        this.f20844b = gVar;
        gVar.v().observe(this, new c());
        this.f20844b.t().observe(this, new C0263d());
        this.f20844b.u().observe(this, new e());
        this.f20844b.K().observe(this, new f());
        this.f20844b.S().observe(this, new g());
        this.f20844b.P().observe(this, new h());
    }

    private void p0() {
        FragmentManager parentFragmentManager;
        s.l lVarP0;
        this.f20844b.o0(false);
        if (!isAdded() || (lVarP0 = (parentFragmentManager = getParentFragmentManager()).p0("androidx.biometric.FingerprintDialogFragment")) == null) {
            return;
        }
        if (lVarP0.isAdded()) {
            lVarP0.dismissAllowingStateLoss();
        } else {
            parentFragmentManager.r().u(lVarP0).l();
        }
    }

    private int q0() {
        Context context = getContext();
        return (context == null || !s.j.d(context, Build.MODEL)) ? 2000 : 0;
    }

    private void r0(int i6) {
        if (i6 == -1) {
            K0(new s.f.b(null, 1));
        } else {
            E0(10, getString(s.s.generic_error_user_canceled));
        }
    }

    private boolean s0() {
        androidx.fragment.app.r activity = getActivity();
        return (activity == null || this.f20844b.A() == null || !s.j.e(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean t0() {
        return false;
    }

    private boolean v0() {
        return s0() || t0();
    }

    private void w0() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        KeyguardManager keyguardManagerA = s.m.a(activity);
        if (keyguardManagerA == null) {
            E0(12, getString(s.s.generic_error_no_keyguard));
            return;
        }
        CharSequence charSequenceJ = this.f20844b.J();
        CharSequence charSequenceI = this.f20844b.I();
        CharSequence charSequenceB = this.f20844b.B();
        if (charSequenceI == null) {
            charSequenceI = charSequenceB;
        }
        Intent intentA = l.a(keyguardManagerA, charSequenceJ, charSequenceI);
        if (intentA == null) {
            E0(14, getString(s.s.generic_error_no_device_credential));
            return;
        }
        this.f20844b.c0(true);
        if (v0()) {
            p0();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    static d x0() {
        return new d();
    }

    void A0(CharSequence charSequence) {
        if (v0()) {
            P0(charSequence);
        }
    }

    void B0(s.f.b bVar) {
        K0(bVar);
    }

    void C0() {
        CharSequence charSequenceH = this.f20844b.H();
        if (charSequenceH == null) {
            charSequenceH = getString(s.s.default_error_msg);
        }
        E0(13, charSequenceH);
        l0(2);
    }

    void D0() {
        w0();
    }

    void E0(int i6, CharSequence charSequence) {
        F0(i6, charSequence);
        dismiss();
    }

    void Q0() {
        if (this.f20844b.T() || getContext() == null) {
            return;
        }
        this.f20844b.o0(true);
        this.f20844b.X(true);
        if (v0()) {
            O0();
        } else {
            M0();
        }
    }

    void dismiss() {
        this.f20844b.o0(false);
        p0();
        if (!this.f20844b.N() && isAdded()) {
            getParentFragmentManager().r().u(this).l();
        }
        Context context = getContext();
        if (context == null || !s.j.c(context, Build.MODEL)) {
            return;
        }
        this.f20844b.e0(true);
        this.f20843a.postDelayed(new r(this.f20844b), 600L);
    }

    void h0(s.f.d dVar, s.f.c cVar) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        this.f20844b.n0(dVar);
        int iB = s.b.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && iB == 15 && cVar == null) {
            this.f20844b.d0(s.i.a());
        } else {
            this.f20844b.d0(cVar);
        }
        if (u0()) {
            this.f20844b.m0(getString(s.s.confirm_device_credential_password));
        } else {
            this.f20844b.m0(null);
        }
        if (u0() && s.e.h(activity).b(255) != 0) {
            this.f20844b.X(true);
            w0();
        } else if (this.f20844b.O()) {
            this.f20843a.postDelayed(new q(this), 600L);
        } else {
            Q0();
        }
    }

    void j0(BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject cryptoObjectC = s.i.c(this.f20844b.A());
        CancellationSignal cancellationSignalB = this.f20844b.x().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback authenticationCallbackA = this.f20844b.s().a();
        try {
            if (cryptoObjectC == null) {
                m.b(biometricPrompt, cancellationSignalB, pVar, authenticationCallbackA);
            } else {
                m.a(biometricPrompt, cryptoObjectC, cancellationSignalB, pVar, authenticationCallbackA);
            }
        } catch (NullPointerException unused) {
            E0(1, context != null ? context.getString(s.s.default_error_msg) : "");
        }
    }

    void k0(o4.a aVar, Context context) {
        try {
            aVar.a(s.i.d(this.f20844b.A()), 0, this.f20844b.x().c(), this.f20844b.s().b(), null);
        } catch (NullPointerException unused) {
            E0(1, s.k.a(context, 1));
        }
    }

    void l0(int i6) {
        if (i6 == 3 || !this.f20844b.R()) {
            if (v0()) {
                this.f20844b.Y(i6);
                if (i6 == 1) {
                    F0(10, s.k.a(getContext(), 10));
                }
            }
            this.f20844b.x().a();
        }
    }

    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            this.f20844b.c0(false);
            r0(i7);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o0();
    }

    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && s.b.c(this.f20844b.r())) {
            this.f20844b.k0(true);
            this.f20843a.postDelayed(new s(this.f20844b), 250L);
        }
    }

    public void onStop() {
        super.onStop();
    }

    boolean u0() {
        return false;
    }

    void y0(int i6, CharSequence charSequence) {
        if (!s.k.b(i6)) {
            i6 = 8;
        }
        getContext();
        if (!v0()) {
            if (charSequence == null) {
                charSequence = getString(s.s.default_error_msg) + " " + i6;
            }
            E0(i6, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = s.k.a(getContext(), i6);
        }
        if (i6 == 5) {
            int iW = this.f20844b.w();
            if (iW == 0 || iW == 3) {
                F0(i6, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f20844b.Q()) {
            E0(i6, charSequence);
        } else {
            P0(charSequence);
            this.f20843a.postDelayed(new j(i6, charSequence), q0());
        }
        this.f20844b.g0(true);
    }

    void z0() {
        if (v0()) {
            P0(getString(s.s.fingerprint_not_recognized));
        }
        G0();
    }
}
