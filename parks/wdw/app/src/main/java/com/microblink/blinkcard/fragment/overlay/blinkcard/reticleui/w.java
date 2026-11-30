package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import com.microblink.blinkcard.fragment.overlay.reticle.InnerReticleView;
import com.microblink.blinkcard.fragment.overlay.reticle.ProgressView;
import com.microblink.blinkcard.fragment.overlay.reticle.ReticleView;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes3.dex */
public class w implements hg0.q {
    private final int b;
    private k c;
    protected BlinkCardReticleOverlayStrings d;
    private final boolean e;
    private final boolean f;
    private final boolean j;
    private final boolean k;
    private Activity l;
    private final j m;
    private og0.b n;
    private ReticleView p;
    private ImageView q;
    private ProgressView r;
    private ImageView s;
    private InnerReticleView t;
    private ng0.d u;
    private TextView v;
    private final Handler a = new Handler(Looper.getMainLooper());
    protected x g = x.SENSING;
    private long h = 0;
    private boolean i = false;
    private y o = y.a;
    private boolean w = false;
    private View.OnClickListener x = null;

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[pg0.k.values().length];
            b = iArr;
            try {
                iArr[pg0.k.IMMEDIATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[pg0.k.DELAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[qh0.a.values().length];
            a = iArr2;
            try {
                iArr2[qh0.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[qh0.a.FALLBACK_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[qh0.a.CAMERA_TOO_FAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[qh0.a.CAMERA_TOO_CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[qh0.a.DOCUMENT_PARTIALLY_VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[qh0.a.DOCUMENT_TOO_CLOSE_TO_CAMERA_EDGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public w(boolean z, boolean z2, boolean z3, boolean z4, BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings, int i) {
        this.e = z;
        this.f = z2;
        this.k = z3;
        this.j = z4;
        this.d = blinkCardReticleOverlayStrings;
        this.b = i;
        if (z3 || z4) {
            this.m = new j(z3, z4);
        } else {
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l1 A(View view, l1 l1Var) {
        m4.e eVarG = l1Var.g(l1.r.c() | l1.r.i());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = eVarG.b;
        marginLayoutParams.leftMargin = eVarG.a;
        marginLayoutParams.rightMargin = eVarG.c;
        view.setLayoutParams(marginLayoutParams);
        return l1.b;
    }

    private static void B(ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(wg0.g.poweredByMicroblinkView);
        if (RightsManager.c() && RightsManager.d(Right.ALLOW_REMOVE_PRODUCTION_OVERLAY)) {
            return;
        }
        imageView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(TextView textView) {
        textView.setLineSpacing(4.0f, 1.0f);
        textView.setTextAppearance(textView.getContext(), this.c.l);
    }

    private static void D(ViewGroup viewGroup) {
        if (viewGroup.findViewById(wg0.g.topBarFull) != null) {
            r0.A0(viewGroup.findViewById(wg0.g.topBarFull), new d0() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.o
                public final l1 a(View view, l1 l1Var) {
                    return w.A(view, l1Var);
                }
            });
        }
    }

    private void E(ViewGroup viewGroup) {
        this.u = new ng0.d((ViewSwitcher) viewGroup.findViewById(wg0.g.snackbarViewSwitcher), this.d.j, this.c.m, new og0.c() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.u
            @Override // og0.c
            public final void a(TextView textView) {
                this.a.S(textView);
            }
        });
    }

    private void I(ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(wg0.g.defaultTorchButton);
        this.q = imageView;
        if (this.e) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            this.q = null;
        }
    }

    private void J(ViewGroup viewGroup) {
        TextSwitcher textSwitcher = (TextSwitcher) viewGroup.findViewById(wg0.g.instructionsView);
        textSwitcher.setBackground(this.c.k);
        og0.b bVar = new og0.b(textSwitcher, new og0.c() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.q
            @Override // og0.c
            public final void a(TextView textView) {
                this.a.C(textView);
            }
        });
        this.n = bVar;
        bVar.d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l1 K(View view, View view2, l1 l1Var) {
        m4.e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        marginLayoutParams.rightMargin = eVarG.c + ((int) view.getContext().getResources().getDimension(wg0.e.mb_reticle_overlay_onboarding_tooltip_margin_end));
        marginLayoutParams.leftMargin = eVarG.a + ((int) view.getContext().getResources().getDimension(wg0.e.mb_reticle_overlay_onboarding_tooltip_margin_end));
        view2.setLayoutParams(marginLayoutParams);
        return l1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l1 L(View view, l1 l1Var) {
        m4.e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.bottomMargin = eVarG.d;
        marginLayoutParams.rightMargin = eVarG.c;
        marginLayoutParams.leftMargin = eVarG.a;
        view.setLayoutParams(marginLayoutParams);
        return l1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        if (this.w) {
            this.v.setOnClickListener(this.x);
            F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(View.OnClickListener onClickListener, View view) {
        if (this.u.h()) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        this.m.x();
    }

    private void Q(final ViewGroup viewGroup) {
        if (!this.j || this.m == null) {
            return;
        }
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(wg0.g.blinkcardHelpButton);
        imageButton.setImageDrawable(this.c.z);
        imageButton.setVisibility(0);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.P(view);
            }
        });
        r0.A0(imageButton, new d0() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.s
            public final l1 a(View view, l1 l1Var) {
                return w.L(view, l1Var);
            }
        });
        if (viewGroup.findViewById(wg0.g.onboardingTooltip) != null) {
            r0.A0(viewGroup.findViewById(wg0.g.onboardingTooltip), new d0() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.t
                public final l1 a(View view, l1 l1Var) {
                    return w.K(viewGroup, view, l1Var);
                }
            });
        }
    }

    private void R(ViewGroup viewGroup, final Activity activity) {
        ImageView imageView = (ImageView) viewGroup.findViewById(wg0.g.defaultBackButton);
        if (!this.e) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setImageDrawable(this.c.h);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                activity.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(TextView textView) {
        textView.setLineSpacing(4.0f, 1.0f);
        textView.setTextAppearance(textView.getContext(), this.c.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(x xVar, x xVar2, String str) {
        this.o.cancel();
        if (this.g.shouldShowProgress) {
            this.r.setVisibility(0);
        } else {
            this.r.setVisibility(8);
        }
        if (this.g.shouldShowInnerReticle) {
            this.t.setVisibility(0);
        } else {
            this.t.setVisibility(8);
        }
        this.p.setType(xVar2.reticleType);
        if (xVar.isDetectionError) {
            int i = a.b[this.g.llIIlIlIIl.hurried().ordinal()];
            if (i == 1) {
                this.n.f(str);
            } else if (i == 2) {
                this.n.e(str);
            }
        } else {
            int i2 = a.b[this.g.llIIlIlIIl.ordinal()];
            if (i2 == 1) {
                this.n.f(str);
            } else if (i2 == 2) {
                this.n.e(str);
            }
        }
        y yVar = this.g.cardAnimator;
        this.o = yVar;
        yVar.a(this.s, this.c);
        this.t.setAnimationEnabled(this.g.shouldShowInnerReticle);
        this.r.setAnimationEnabled(this.g.shouldShowProgress);
    }

    private void V(final x xVar, final String str, long j) {
        this.a.postDelayed(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.v
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U(xVar, str);
            }
        }, j);
    }

    public void F() {
        this.v.setTranslationY((int) this.l.getResources().getDimension(wg0.e.mb_margin_bottom_manual_entry_btn));
        this.v.animate().setInterpolator(new OvershootInterpolator()).translationY(0.0f).setDuration(500L);
        this.v.setVisibility(0);
    }

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void U(final x xVar, final String str) {
        this.h = System.currentTimeMillis();
        final x xVar2 = this.g;
        this.g = xVar;
        this.a.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.T(xVar2, xVar, str);
            }
        });
    }

    public void H(x xVar, String str) {
        x xVar2;
        x xVar3 = this.g;
        if (xVar3 == xVar) {
            this.h = System.currentTimeMillis();
            return;
        }
        if (xVar != x.ERROR_DIALOG) {
            x xVar4 = x.SUCCESS;
            if (xVar3 == xVar4) {
                return;
            }
            if (xVar != xVar4 && ((!xVar3.isDetectionError || xVar3 == x.DOCUMENT_NOT_IN_HAND || xVar != x.PROCESSING) && ((xVar3 != (xVar2 = x.PROCESSING) || xVar != x.DOCUMENT_NOT_IN_HAND) && ((xVar3 != xVar2 || !xVar.isProcessingError) && System.currentTimeMillis() - this.h < this.g.minDurationMs)))) {
                return;
            }
        }
        U(xVar, str);
    }

    @Override // hg0.q
    public void a() {
        this.i = false;
        U(x.SENSING, this.d.u);
    }

    @Override // hg0.q
    public void b() {
        this.p.clearAnimation();
        this.t.setAnimationEnabled(false);
        this.r.setAnimationEnabled(false);
        this.a.removeCallbacksAndMessages(null);
    }

    @Override // hg0.q
    public void c(boolean z) {
        if (this.f) {
            if (z) {
                this.u.k();
            } else {
                this.u.g();
            }
        }
    }

    @Override // hg0.q
    public void d(qh0.a aVar) {
        x xVar = x.SENSING;
        String str = this.i ? this.d.d : this.d.u;
        switch (a.a[aVar.ordinal()]) {
            case 1:
            case 2:
                xVar = x.PROCESSING;
                break;
            case 3:
                xVar = x.CAMERA_TOO_HIGH;
                str = this.d.e;
                break;
            case 4:
            case 5:
                xVar = x.CAMERA_TOO_CLOSE;
                str = this.d.f;
                break;
            case 6:
                xVar = x.DOCUMENT_TOO_CLOSE_TO_EDGE;
                str = this.d.g;
                break;
        }
        Pair pair = new Pair(xVar, str);
        H((x) pair.first, (String) pair.second);
    }

    @Override // hg0.q
    public lg0.d e() {
        return this.m;
    }

    @Override // hg0.q
    public void f() {
        x xVar = this.g;
        x xVar2 = x.ERROR_DIALOG;
        if (xVar != xVar2) {
            U(xVar2, "");
        }
    }

    @Override // hg0.q
    public void g() {
        this.v.setVisibility(8);
        this.w = false;
    }

    @Override // hg0.q
    public void h(final View.OnClickListener onClickListener) {
        if (this.v.getVisibility() == 0) {
            return;
        }
        this.w = true;
        F();
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.O(onClickListener, view);
            }
        };
        this.v.setOnClickListener(onClickListener2);
        this.x = onClickListener2;
    }

    @Override // hg0.q
    public long i() {
        x xVar = this.g;
        x xVar2 = x.SUCCESS;
        if (xVar == xVar2) {
            return 0L;
        }
        U(xVar2, "");
        return xVar2.minDurationMs;
    }

    @Override // hg0.q
    public ViewGroup j(Activity activity, RecognizerRunnerView recognizerRunnerView) {
        j jVar;
        this.l = activity;
        if (this.d == null) {
            this.d = BlinkCardReticleOverlayStrings.a(activity);
        }
        this.c = new k(activity, this.b);
        ViewGroup viewGroup = (ViewGroup) activity.getLayoutInflater().inflate(ih0.a.d, (ViewGroup) recognizerRunnerView, false);
        ReticleView reticleView = (ReticleView) viewGroup.findViewById(wg0.g.reticleView);
        this.p = reticleView;
        k kVar = this.c;
        reticleView.d(kVar.c, kVar.d, kVar.e);
        ProgressView progressView = (ProgressView) viewGroup.findViewById(wg0.g.progressView);
        this.r = progressView;
        progressView.setup(this.c.q);
        this.s = (ImageView) viewGroup.findViewById(wg0.g.cardAnimationView);
        InnerReticleView innerReticleView = (InnerReticleView) viewGroup.findViewById(wg0.g.innerReticleView);
        this.t = innerReticleView;
        innerReticleView.setup(this.c.q);
        B(viewGroup);
        J(viewGroup);
        R(viewGroup, activity);
        I(viewGroup);
        Q(viewGroup);
        E(viewGroup);
        D(viewGroup);
        if ((this.j || this.k) && (jVar = this.m) != null) {
            jVar.w(viewGroup, (androidx.appcompat.app.d) activity, this.c, this.d);
        }
        TextView textView = (TextView) viewGroup.findViewById(wg0.g.manual_entry);
        this.v = textView;
        textView.setText(this.d.x);
        this.a.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M();
            }
        });
        recognizerRunnerView.J(viewGroup, false);
        return viewGroup;
    }

    @Override // hg0.q
    public pg0.j k() {
        BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings = this.d;
        return new pg0.j(blinkCardReticleOverlayStrings.a, blinkCardReticleOverlayStrings.b, blinkCardReticleOverlayStrings.c);
    }

    @Override // hg0.q
    public void l() {
        this.i = true;
        x xVar = this.g;
        x xVar2 = x.FLIP_CARD;
        if (xVar == xVar2) {
            return;
        }
        x xVar3 = x.SUCCESS;
        U(xVar3, "");
        V(xVar2, this.d.v, xVar3.minDurationMs);
        x xVar4 = x.AFTER_CARD_FLIP;
        V(xVar4, "", xVar2.minDurationMs + xVar3.minDurationMs);
        V(xVar4, this.d.d, xVar2.minDurationMs + xVar3.minDurationMs + 350);
    }

    @Override // hg0.q
    public void m(com.microblink.blinkcard.entities.recognizers.blinkcard.a aVar) {
        if (aVar == com.microblink.blinkcard.entities.recognizers.blinkcard.a.FieldIdentificationFailed) {
            U(x.DOCUMENT_NOT_FULLY_VISIBLE, this.d.h);
        } else if (aVar == com.microblink.blinkcard.entities.recognizers.blinkcard.a.ScanningWrongSide) {
            U(x.SCANNING_WRONG_SIDE, this.d.i);
        }
    }

    @Override // hg0.q
    public void n(int i) {
        this.t.g();
        this.r.g();
        j jVar = this.m;
        if (jVar != null) {
            jVar.v();
        }
    }

    @Override // hg0.q
    public ig0.e o(RecognizerRunnerView recognizerRunnerView) {
        ig0.e eVar = new ig0.e();
        ImageView imageView = this.q;
        k kVar = this.c;
        eVar.j(imageView, recognizerRunnerView, kVar.g, kVar.f);
        return eVar;
    }
}
