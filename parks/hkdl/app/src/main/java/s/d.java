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
import androidx.p001lifecycle.s0;
import androidx.p001lifecycle.u1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f21440a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s.g f21441b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f21443b;

        a(int i6, CharSequence charSequence) {
            this.f21442a = i6;
            this.f21443b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21441b.L().onAuthenticationError(this.f21442a, this.f21443b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21441b.L().onAuthenticationFailed();
        }
    }

    class c implements s0<s.f.b> {
        c() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(s.f.b bVar) {
            if (bVar != null) {
                d.this.H2(bVar);
                d.this.f21441b.j0(null);
            }
        }
    }

    /* JADX INFO: renamed from: s.d$d, reason: collision with other inner class name */
    class C0280d implements s0<s.c> {
        C0280d() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(s.c cVar) {
            if (cVar != null) {
                d.this.E2(cVar.b(), cVar.c());
                d.this.f21441b.h0(null);
            }
        }
    }

    class e implements s0<CharSequence> {
        e() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.G2(charSequence);
                d.this.f21441b.h0(null);
            }
        }
    }

    class f implements s0<Boolean> {
        f() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.F2();
                d.this.f21441b.i0(false);
            }
        }
    }

    class g implements s0<Boolean> {
        g() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.A2()) {
                    d.this.J2();
                } else {
                    d.this.I2();
                }
                d.this.f21441b.y0(false);
            }
        }
    }

    class h implements s0<Boolean> {
        h() {
        }

        @Override // androidx.p001lifecycle.s0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.s2(1);
                d.this.dismiss();
                d.this.f21441b.s0(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21441b.t0(false);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f21454b;

        j(int i6, CharSequence charSequence) {
            this.f21453a = i6;
            this.f21454b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.K2(this.f21453a, this.f21454b);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.f.b f21456a;

        k(s.f.b bVar) {
            this.f21456a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f21441b.L().onAuthenticationSucceeded(this.f21456a);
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
        static void a(BiometricPrompt.Builder builder, boolean z6) {
            builder.setConfirmationRequired(z6);
        }

        static void b(BiometricPrompt.Builder builder, boolean z6) {
            builder.setDeviceCredentialAllowed(z6);
        }
    }

    private static class o {
        static void a(BiometricPrompt.Builder builder, int i6) {
            builder.setAllowedAuthenticators(i6);
        }
    }

    private static class p implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21458a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f21458a.post(runnable);
        }
    }

    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<d> f21459a;

        q(d dVar) {
            this.f21459a = new WeakReference<>(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21459a.get() != null) {
                this.f21459a.get().S2();
            }
        }
    }

    private static class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f21460a;

        r(s.g gVar) {
            this.f21460a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21460a.get() != null) {
                this.f21460a.get().r0(false);
            }
        }
    }

    private static class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<s.g> f21461a;

        s(s.g gVar) {
            this.f21461a = new WeakReference<>(gVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21461a.get() != null) {
                this.f21461a.get().x0(false);
            }
        }
    }

    private boolean B2() {
        return y2() || z2();
    }

    private void C2() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        KeyguardManager keyguardManagerA = s.m.a(activity);
        if (keyguardManagerA == null) {
            K2(12, getString(s.s.f21551k));
            return;
        }
        CharSequence charSequenceW = this.f21441b.W();
        CharSequence charSequenceV = this.f21441b.V();
        CharSequence charSequenceO = this.f21441b.O();
        if (charSequenceV == null) {
            charSequenceV = charSequenceO;
        }
        Intent intentA = l.a(keyguardManagerA, charSequenceW, charSequenceV);
        if (intentA == null) {
            K2(14, getString(s.s.f21550j));
            return;
        }
        this.f21441b.p0(true);
        if (B2()) {
            v2();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    static d D2() {
        return new d();
    }

    private void L2(int i6, CharSequence charSequence) {
        if (!this.f21441b.a0() && this.f21441b.Y()) {
            this.f21441b.k0(false);
            this.f21441b.M().execute(new a(i6, charSequence));
        }
    }

    private void M2() {
        if (this.f21441b.Y()) {
            this.f21441b.M().execute(new b());
        }
    }

    private void N2(s.f.b bVar) {
        O2(bVar);
        dismiss();
    }

    private void O2(s.f.b bVar) {
        if (this.f21441b.Y()) {
            this.f21441b.k0(false);
            this.f21441b.M().execute(new k(bVar));
        }
    }

    private void P2() {
        BiometricPrompt.Builder builderD = m.d(requireContext().getApplicationContext());
        CharSequence charSequenceW = this.f21441b.W();
        CharSequence charSequenceV = this.f21441b.V();
        CharSequence charSequenceO = this.f21441b.O();
        if (charSequenceW != null) {
            m.h(builderD, charSequenceW);
        }
        if (charSequenceV != null) {
            m.g(builderD, charSequenceV);
        }
        if (charSequenceO != null) {
            m.e(builderD, charSequenceO);
        }
        CharSequence charSequenceU = this.f21441b.U();
        if (!TextUtils.isEmpty(charSequenceU)) {
            m.f(builderD, charSequenceU, this.f21441b.M(), this.f21441b.T());
        }
        int i6 = Build.VERSION.SDK_INT;
        n.a(builderD, this.f21441b.Z());
        int iE = this.f21441b.E();
        if (i6 >= 30) {
            o.a(builderD, iE);
        } else {
            n.b(builderD, s.b.c(iE));
        }
        q2(m.c(builderD), getContext());
    }

    private void Q2() {
        Context applicationContext = requireContext().getApplicationContext();
        k4.a aVarB = k4.a.b(applicationContext);
        int iT2 = t2(aVarB);
        if (iT2 != 0) {
            K2(iT2, s.k.a(applicationContext, iT2));
            return;
        }
        if (isAdded()) {
            this.f21441b.t0(true);
            if (!s.j.d(applicationContext, Build.MODEL)) {
                this.f21440a.postDelayed(new i(), 500L);
                s.l.s2().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f21441b.l0(0);
            r2(aVarB, applicationContext);
        }
    }

    private void R2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(s.s.f21542b);
        }
        this.f21441b.w0(2);
        this.f21441b.u0(charSequence);
    }

    private static int t2(k4.a aVar) {
        if (aVar.d()) {
            return !aVar.c() ? 11 : 0;
        }
        return 12;
    }

    private void u2() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        s.g gVar = (s.g) new u1(getActivity()).a(s.g.class);
        this.f21441b = gVar;
        gVar.m0(activity);
        this.f21441b.I().observe(this, new c());
        this.f21441b.G().observe(this, new C0280d());
        this.f21441b.H().observe(this, new e());
        this.f21441b.X().observe(this, new f());
        this.f21441b.f0().observe(this, new g());
        this.f21441b.c0().observe(this, new h());
    }

    private void v2() {
        this.f21441b.B0(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            s.l lVar = (s.l) parentFragmentManager.o0("androidx.biometric.FingerprintDialogFragment");
            if (lVar != null) {
                if (lVar.isAdded()) {
                    lVar.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.r().u(lVar).l();
                }
            }
        }
    }

    private int w2() {
        Context context = getContext();
        return (context == null || !s.j.d(context, Build.MODEL)) ? 2000 : 0;
    }

    private void x2(int i6) {
        if (i6 == -1) {
            N2(new s.f.b(null, 1));
        } else {
            K2(10, getString(s.s.f21552l));
        }
    }

    private boolean y2() {
        androidx.fragment.app.r activity = getActivity();
        return (activity == null || this.f21441b.N() == null || !s.j.e(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean z2() {
        return false;
    }

    boolean A2() {
        return false;
    }

    void E2(int i6, CharSequence charSequence) {
        if (!s.k.b(i6)) {
            i6 = 8;
        }
        getContext();
        if (!B2()) {
            if (charSequence == null) {
                charSequence = getString(s.s.f21542b) + " " + i6;
            }
            K2(i6, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = s.k.a(getContext(), i6);
        }
        if (i6 == 5) {
            int iJ = this.f21441b.J();
            if (iJ == 0 || iJ == 3) {
                L2(i6, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f21441b.d0()) {
            K2(i6, charSequence);
        } else {
            R2(charSequence);
            this.f21440a.postDelayed(new j(i6, charSequence), w2());
        }
        this.f21441b.t0(true);
    }

    void F2() {
        if (B2()) {
            R2(getString(s.s.f21549i));
        }
        M2();
    }

    void G2(CharSequence charSequence) {
        if (B2()) {
            R2(charSequence);
        }
    }

    void H2(s.f.b bVar) {
        N2(bVar);
    }

    void I2() {
        CharSequence charSequenceU = this.f21441b.U();
        if (charSequenceU == null) {
            charSequenceU = getString(s.s.f21542b);
        }
        K2(13, charSequenceU);
        s2(2);
    }

    void J2() {
        C2();
    }

    void K2(int i6, CharSequence charSequence) {
        L2(i6, charSequence);
        dismiss();
    }

    void S2() {
        if (this.f21441b.g0() || getContext() == null) {
            return;
        }
        this.f21441b.B0(true);
        this.f21441b.k0(true);
        if (B2()) {
            Q2();
        } else {
            P2();
        }
    }

    void dismiss() {
        this.f21441b.B0(false);
        v2();
        if (!this.f21441b.a0() && isAdded()) {
            getParentFragmentManager().r().u(this).l();
        }
        Context context = getContext();
        if (context == null || !s.j.c(context, Build.MODEL)) {
            return;
        }
        this.f21441b.r0(true);
        this.f21440a.postDelayed(new r(this.f21441b), 600L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            this.f21441b.p0(false);
            x2(i7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && s.b.c(this.f21441b.E())) {
            this.f21441b.x0(true);
            this.f21440a.postDelayed(new s(this.f21441b), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    void p2(s.f.d dVar, s.f.c cVar) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return;
        }
        this.f21441b.A0(dVar);
        int iB = s.b.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && iB == 15 && cVar == null) {
            this.f21441b.q0(s.i.a());
        } else {
            this.f21441b.q0(cVar);
        }
        if (A2()) {
            this.f21441b.z0(getString(s.s.f21541a));
        } else {
            this.f21441b.z0(null);
        }
        if (A2() && s.e.h(activity).b(255) != 0) {
            this.f21441b.k0(true);
            C2();
        } else if (this.f21441b.b0()) {
            this.f21440a.postDelayed(new q(this), 600L);
        } else {
            S2();
        }
    }

    void q2(BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject cryptoObjectC = s.i.c(this.f21441b.N());
        CancellationSignal cancellationSignalB = this.f21441b.K().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback authenticationCallbackA = this.f21441b.F().a();
        try {
            if (cryptoObjectC == null) {
                m.b(biometricPrompt, cancellationSignalB, pVar, authenticationCallbackA);
            } else {
                m.a(biometricPrompt, cryptoObjectC, cancellationSignalB, pVar, authenticationCallbackA);
            }
        } catch (NullPointerException unused) {
            K2(1, context != null ? context.getString(s.s.f21542b) : "");
        }
    }

    void r2(k4.a aVar, Context context) {
        try {
            aVar.a(s.i.d(this.f21441b.N()), 0, this.f21441b.K().c(), this.f21441b.F().b(), null);
        } catch (NullPointerException unused) {
            K2(1, s.k.a(context, 1));
        }
    }

    void s2(int i6) {
        if (i6 == 3 || !this.f21441b.e0()) {
            if (B2()) {
                this.f21441b.l0(i6);
                if (i6 == 1) {
                    L2(10, s.k.a(getContext(), 10));
                }
            }
            this.f21441b.K().a();
        }
    }
}
