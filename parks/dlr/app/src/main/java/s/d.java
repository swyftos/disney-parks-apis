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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f21514a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s.g f21515b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f21517b;

        a(int i6, CharSequence charSequence) {
            this.f21516a = i6;
            this.f21517b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21515b.y().onAuthenticationError(this.f21516a, this.f21517b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21515b.y().onAuthenticationFailed();
        }
    }

    class c implements s0<s.f.b> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(s.f.b bVar) {
            if (bVar != null) {
                d.this.m0(bVar);
                d.this.f21515b.X(null);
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
                d.this.j0(cVar.b(), cVar.c());
                d.this.f21515b.V(null);
            }
        }
    }

    class e implements s0<CharSequence> {
        e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.l0(charSequence);
                d.this.f21515b.V(null);
            }
        }
    }

    class f implements s0<Boolean> {
        f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.k0();
                d.this.f21515b.W(false);
            }
        }
    }

    class g implements s0<Boolean> {
        g() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.f0()) {
                    d.this.o0();
                } else {
                    d.this.n0();
                }
                d.this.f21515b.l0(false);
            }
        }
    }

    class h implements s0<Boolean> {
        h() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.U(1);
                d.this.dismiss();
                d.this.f21515b.f0(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21515b.g0(false);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f21528b;

        j(int i6, CharSequence charSequence) {
            this.f21527a = i6;
            this.f21528b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.p0(this.f21527a, this.f21528b);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.f.b f21530a;

        k(s.f.b bVar) {
            this.f21530a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21515b.y().onAuthenticationSucceeded(this.f21530a);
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
        private final Handler f21532a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f21532a.post(runnable);
        }
    }

    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<d> f21533a;

        q(d dVar) {
            this.f21533a = new WeakReference<>(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21533a.get() != null) {
                this.f21533a.get().x0();
            }
        }
    }

    private static class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f21534a;

        r(s.g gVar) {
            this.f21534a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21534a.get() != null) {
                this.f21534a.get().e0(false);
            }
        }
    }

    private static class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f21535a;

        s(s.g gVar) {
            this.f21535a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21535a.get() != null) {
                this.f21535a.get().k0(false);
            }
        }
    }

    private static int V(o4.a aVar) {
        if (aVar.d()) {
            return !aVar.c() ? 11 : 0;
        }
        return 12;
    }

    private void X() {
        if (getActivity() == null) {
            return;
        }
        s.g gVar = (s.g) new u1(getActivity()).a(s.g.class);
        this.f21515b = gVar;
        gVar.v().observe(this, new c());
        this.f21515b.t().observe(this, new C0263d());
        this.f21515b.u().observe(this, new e());
        this.f21515b.K().observe(this, new f());
        this.f21515b.T().observe(this, new g());
        this.f21515b.Q().observe(this, new h());
    }

    private void Z() {
        FragmentManager parentFragmentManager;
        s.l lVarO0;
        this.f21515b.o0(false);
        if (!isAdded() || (lVarO0 = (parentFragmentManager = getParentFragmentManager()).o0("androidx.biometric.FingerprintDialogFragment")) == null) {
            return;
        }
        if (lVarO0.isAdded()) {
            lVarO0.dismissAllowingStateLoss();
        } else {
            parentFragmentManager.r().u(lVarO0).l();
        }
    }

    private int a0() {
        Context context = getContext();
        return (context == null || !s.j.d(context, Build.MODEL)) ? 2000 : 0;
    }

    private void b0(int i6) {
        if (i6 == -1) {
            s0(new s.f.b(null, 1));
        } else {
            p0(10, getString(s.s.f21625l));
        }
    }

    private boolean c0() {
        androidx.fragment.app.r activity = getActivity();
        return (activity == null || this.f21515b.A() == null || !s.j.e(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean e0() {
        return false;
    }

    private boolean g0() {
        return c0() || e0();
    }

    private void h0() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        KeyguardManager keyguardManagerA = s.m.a(activity);
        if (keyguardManagerA == null) {
            p0(12, getString(s.s.f21624k));
            return;
        }
        CharSequence charSequenceJ = this.f21515b.J();
        CharSequence charSequenceI = this.f21515b.I();
        CharSequence charSequenceB = this.f21515b.B();
        if (charSequenceI == null) {
            charSequenceI = charSequenceB;
        }
        Intent intentA = l.a(keyguardManagerA, charSequenceJ, charSequenceI);
        if (intentA == null) {
            p0(14, getString(s.s.f21623j));
            return;
        }
        this.f21515b.c0(true);
        if (g0()) {
            Z();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    static d i0() {
        return new d();
    }

    private void q0(int i6, CharSequence charSequence) {
        if (!this.f21515b.N() && this.f21515b.L()) {
            this.f21515b.Y(false);
            this.f21515b.z().execute(new a(i6, charSequence));
        }
    }

    private void r0() {
        if (this.f21515b.L()) {
            this.f21515b.z().execute(new b());
        }
    }

    private void s0(s.f.b bVar) {
        t0(bVar);
        dismiss();
    }

    private void t0(s.f.b bVar) {
        if (this.f21515b.L()) {
            this.f21515b.Y(false);
            this.f21515b.z().execute(new k(bVar));
        }
    }

    private void u0() {
        BiometricPrompt.Builder builderD = m.d(requireContext().getApplicationContext());
        CharSequence charSequenceJ = this.f21515b.J();
        CharSequence charSequenceI = this.f21515b.I();
        CharSequence charSequenceB = this.f21515b.B();
        if (charSequenceJ != null) {
            m.h(builderD, charSequenceJ);
        }
        if (charSequenceI != null) {
            m.g(builderD, charSequenceI);
        }
        if (charSequenceB != null) {
            m.e(builderD, charSequenceB);
        }
        CharSequence charSequenceH = this.f21515b.H();
        if (!TextUtils.isEmpty(charSequenceH)) {
            m.f(builderD, charSequenceH, this.f21515b.z(), this.f21515b.G());
        }
        int i6 = Build.VERSION.SDK_INT;
        n.a(builderD, this.f21515b.M());
        int iR = this.f21515b.r();
        if (i6 >= 30) {
            o.a(builderD, iR);
        } else {
            n.b(builderD, s.b.c(iR));
        }
        S(m.c(builderD), getContext());
    }

    private void v0() {
        Context applicationContext = requireContext().getApplicationContext();
        o4.a aVarB = o4.a.b(applicationContext);
        int iV = V(aVarB);
        if (iV != 0) {
            p0(iV, s.k.a(applicationContext, iV));
            return;
        }
        if (isAdded()) {
            this.f21515b.g0(true);
            if (!s.j.d(applicationContext, Build.MODEL)) {
                this.f21514a.postDelayed(new i(), 500L);
                s.l.U().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f21515b.Z(0);
            T(aVarB, applicationContext);
        }
    }

    private void w0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(s.s.f21615b);
        }
        this.f21515b.j0(2);
        this.f21515b.h0(charSequence);
    }

    void R(s.f.d dVar, s.f.c cVar) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        this.f21515b.n0(dVar);
        int iB = s.b.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && iB == 15 && cVar == null) {
            this.f21515b.d0(s.i.a());
        } else {
            this.f21515b.d0(cVar);
        }
        if (f0()) {
            this.f21515b.m0(getString(s.s.f21614a));
        } else {
            this.f21515b.m0(null);
        }
        if (f0() && s.e.h(activity).b(255) != 0) {
            this.f21515b.Y(true);
            h0();
        } else if (this.f21515b.P()) {
            this.f21514a.postDelayed(new q(this), 600L);
        } else {
            x0();
        }
    }

    void S(BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject cryptoObjectC = s.i.c(this.f21515b.A());
        CancellationSignal cancellationSignalB = this.f21515b.x().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback authenticationCallbackA = this.f21515b.s().a();
        try {
            if (cryptoObjectC == null) {
                m.b(biometricPrompt, cancellationSignalB, pVar, authenticationCallbackA);
            } else {
                m.a(biometricPrompt, cryptoObjectC, cancellationSignalB, pVar, authenticationCallbackA);
            }
        } catch (NullPointerException unused) {
            p0(1, context != null ? context.getString(s.s.f21615b) : "");
        }
    }

    void T(o4.a aVar, Context context) {
        try {
            aVar.a(s.i.d(this.f21515b.A()), 0, this.f21515b.x().c(), this.f21515b.s().b(), null);
        } catch (NullPointerException unused) {
            p0(1, s.k.a(context, 1));
        }
    }

    void U(int i6) {
        if (i6 == 3 || !this.f21515b.S()) {
            if (g0()) {
                this.f21515b.Z(i6);
                if (i6 == 1) {
                    q0(10, s.k.a(getContext(), 10));
                }
            }
            this.f21515b.x().a();
        }
    }

    void dismiss() {
        this.f21515b.o0(false);
        Z();
        if (!this.f21515b.N() && isAdded()) {
            getParentFragmentManager().r().u(this).l();
        }
        Context context = getContext();
        if (context == null || !s.j.c(context, Build.MODEL)) {
            return;
        }
        this.f21515b.e0(true);
        this.f21514a.postDelayed(new r(this.f21515b), 600L);
    }

    boolean f0() {
        return false;
    }

    void j0(int i6, CharSequence charSequence) {
        if (!s.k.b(i6)) {
            i6 = 8;
        }
        getContext();
        if (!g0()) {
            if (charSequence == null) {
                charSequence = getString(s.s.f21615b) + " " + i6;
            }
            p0(i6, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = s.k.a(getContext(), i6);
        }
        if (i6 == 5) {
            int iW = this.f21515b.w();
            if (iW == 0 || iW == 3) {
                q0(i6, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f21515b.R()) {
            p0(i6, charSequence);
        } else {
            w0(charSequence);
            this.f21514a.postDelayed(new j(i6, charSequence), a0());
        }
        this.f21515b.g0(true);
    }

    void k0() {
        if (g0()) {
            w0(getString(s.s.f21622i));
        }
        r0();
    }

    void l0(CharSequence charSequence) {
        if (g0()) {
            w0(charSequence);
        }
    }

    void m0(s.f.b bVar) {
        s0(bVar);
    }

    void n0() {
        CharSequence charSequenceH = this.f21515b.H();
        if (charSequenceH == null) {
            charSequenceH = getString(s.s.f21615b);
        }
        p0(13, charSequenceH);
        U(2);
    }

    void o0() {
        h0();
    }

    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            this.f21515b.c0(false);
            b0(i7);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        X();
    }

    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && s.b.c(this.f21515b.r())) {
            this.f21515b.k0(true);
            this.f21514a.postDelayed(new s(this.f21515b), 250L);
        }
    }

    public void onStop() {
        super.onStop();
    }

    void p0(int i6, CharSequence charSequence) {
        q0(i6, charSequence);
        dismiss();
    }

    void x0() {
        if (this.f21515b.U() || getContext() == null) {
            return;
        }
        this.f21515b.o0(true);
        this.f21515b.Y(true);
        if (g0()) {
            v0();
        } else {
            u0();
        }
    }
}
