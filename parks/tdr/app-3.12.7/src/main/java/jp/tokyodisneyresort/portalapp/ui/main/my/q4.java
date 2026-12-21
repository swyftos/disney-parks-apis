package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R$raw;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5052r4;

/* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0004R.\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "Landroidx/fragment/app/o;", "LK8/m0;", "<init>", "()V", "Landroid/view/View;", "Q", "()Landroid/view/View;", "Lza/G;", "R", "W", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "Lkotlin/Function1;", "LK8/p0;", "q", "LKa/l;", "T", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "Lt7/r4;", "r", "Lt7/r4;", "binding", "s", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q4 extends DialogInterfaceOnCancelListenerC2316o implements K8.m0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super K8.p0, p337za.G> onClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p4
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return q4.V((K8.p0) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private AbstractC5052r4 binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.q4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/q4$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlightList", "Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "a", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "", "KEY_SHOW_ACTION", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final q4 a(List<? extends Spotlight> spotlightList) {
            Boolean boolValueOf;
            q4 q4Var = new q4();
            if (spotlightList != null) {
                boolean z10 = false;
                if (!spotlightList.isEmpty()) {
                    Iterator<T> it = spotlightList.iterator();
                    while (it.hasNext()) {
                        if (((Spotlight) it.next()).Jn() == K8.p0.PALPALOOZA.getSpotlightIdentifier()) {
                            z10 = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z10);
            } else {
                boolValueOf = null;
            }
            q4Var.setArguments(p106i0.d.a(p337za.w.a("key_show_action", boolValueOf)));
            return q4Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q4.this.T().invoke(K8.p0.PALPALOOZA);
            q4.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q4.this.w();
        }
    }

    /* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/q4$d", "LJ0/A$d;", "Lza/G;", "Z", "()V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements J0.A.d {
        d() {
        }

        @Override // J0.A.d
        public void Z() {
            super.Z();
            q4.this.R();
            AbstractC5052r4 abstractC5052r4 = q4.this.binding;
            if (abstractC5052r4 == null) {
                C4448t.w("binding");
                abstractC5052r4 = null;
            }
            View overlay = abstractC5052r4.f53986E;
            C4448t.e(overlay, "overlay");
            overlay.setVisibility(8);
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            q4.this.R();
            AbstractC5052r4 abstractC5052r4 = q4.this.binding;
            if (abstractC5052r4 == null) {
                C4448t.w("binding");
                abstractC5052r4 = null;
            }
            View overlay = abstractC5052r4.f53986E;
            C4448t.e(overlay, "overlay");
            overlay.setVisibility(8);
        }
    }

    private final View Q() {
        this.binding = AbstractC5052r4.D(getLayoutInflater());
        p230r7.g gVar = p230r7.g.f51057a;
        Set<K8.p0> setX = gVar.X();
        setX.add(K8.p0.PALPALOOZA);
        gVar.B1(setX);
        H(false);
        AbstractC5052r4 abstractC5052r4 = this.binding;
        if (abstractC5052r4 == null) {
            C4448t.w("binding");
            abstractC5052r4 = null;
        }
        View viewO = abstractC5052r4.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R() {
        AbstractC5052r4 abstractC5052r4 = this.binding;
        AbstractC5052r4 abstractC5052r5 = null;
        if (abstractC5052r4 == null) {
            C4448t.w("binding");
            abstractC5052r4 = null;
        }
        TextView title = abstractC5052r4.f53987F;
        C4448t.e(title, "title");
        K8.p0 p0Var = K8.p0.PALPALOOZA;
        p311xa.f1.j(title, getString(p0Var.getTitleTextRes()));
        AbstractC5052r4 abstractC5052r6 = this.binding;
        if (abstractC5052r6 == null) {
            C4448t.w("binding");
            abstractC5052r6 = null;
        }
        TextView description = abstractC5052r6.f53983B;
        C4448t.e(description, "description");
        p311xa.f1.j(description, getString(p0Var.getDescriptionTextRes()));
        AbstractC5052r4 abstractC5052r7 = this.binding;
        if (abstractC5052r7 == null) {
            C4448t.w("binding");
            abstractC5052r7 = null;
        }
        TextView action = abstractC5052r7.f53989w;
        C4448t.e(action, "action");
        p311xa.f1.j(action, getString(p0Var.getActionTextRes()));
        Bundle arguments = getArguments();
        boolean z10 = arguments != null ? arguments.getBoolean("key_show_action") : false;
        AbstractC5052r4 abstractC5052r8 = this.binding;
        if (abstractC5052r8 == null) {
            C4448t.w("binding");
            abstractC5052r8 = null;
        }
        TextView action2 = abstractC5052r8.f53989w;
        C4448t.e(action2, "action");
        action2.setVisibility(z10 ? 0 : 8);
        AbstractC5052r4 abstractC5052r9 = this.binding;
        if (abstractC5052r9 == null) {
            C4448t.w("binding");
            abstractC5052r9 = null;
        }
        TextView action3 = abstractC5052r9.f53989w;
        C4448t.e(action3, "action");
        action3.setOnClickListener(new b());
        AbstractC5052r4 abstractC5052r10 = this.binding;
        if (abstractC5052r10 == null) {
            C4448t.w("binding");
        } else {
            abstractC5052r5 = abstractC5052r10;
        }
        ImageView close = abstractC5052r5.f53991y;
        C4448t.e(close, "close");
        close.setOnClickListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G V(K8.p0 it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    private final void W() {
        p337za.q qVarA;
        int i10 = R$raw.takeover_palpalooza;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Uri uri = Uri.parse(p311xa.R0.d(i10, contextRequireContext));
        C4448t.c(uri);
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        p337za.q<Integer, Integer> qVarL = p311xa.n1.l(uri, contextRequireContext2);
        int iIntValue = qVarL.a().intValue();
        int iIntValue2 = qVarL.b().intValue();
        Context contextRequireContext3 = requireContext();
        C4448t.e(contextRequireContext3, "requireContext(...)");
        p337za.q<Integer, Integer> qVarB = jp.tokyodisneyresort.portalapp.utils.L0.b(contextRequireContext3);
        int iIntValue3 = qVarB.a().intValue();
        int iIntValue4 = qVarB.b().intValue();
        AbstractC5052r4 abstractC5052r4 = null;
        if (iIntValue == 0 || iIntValue2 == 0) {
            qVarA = p337za.w.a(-1, -1);
        } else {
            if (iIntValue * iIntValue4 < iIntValue2 * iIntValue3) {
                AbstractC5052r4 abstractC5052r5 = this.binding;
                if (abstractC5052r5 == null) {
                    C4448t.w("binding");
                    abstractC5052r5 = null;
                }
                CardView cardView = abstractC5052r5.f53990x;
                C4448t.e(cardView, "cardView");
                ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i11 = iIntValue4 - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                AbstractC5052r4 abstractC5052r6 = this.binding;
                if (abstractC5052r6 == null) {
                    C4448t.w("binding");
                    abstractC5052r6 = null;
                }
                CardView cardView2 = abstractC5052r6.f53990x;
                C4448t.e(cardView2, "cardView");
                ViewGroup.LayoutParams layoutParams2 = cardView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                int i12 = i11 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
                qVarA = p337za.w.a(Integer.valueOf((iIntValue * i12) / iIntValue2), Integer.valueOf(i12));
            } else {
                AbstractC5052r4 abstractC5052r7 = this.binding;
                if (abstractC5052r7 == null) {
                    C4448t.w("binding");
                    abstractC5052r7 = null;
                }
                CardView cardView3 = abstractC5052r7.f53990x;
                C4448t.e(cardView3, "cardView");
                ViewGroup.LayoutParams layoutParams3 = cardView3.getLayoutParams();
                int marginStart = iIntValue3 - (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginStart() : 0);
                AbstractC5052r4 abstractC5052r8 = this.binding;
                if (abstractC5052r8 == null) {
                    C4448t.w("binding");
                    abstractC5052r8 = null;
                }
                CardView cardView4 = abstractC5052r8.f53990x;
                C4448t.e(cardView4, "cardView");
                ViewGroup.LayoutParams layoutParams4 = cardView4.getLayoutParams();
                int marginEnd = marginStart - (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).getMarginEnd() : 0);
                qVarA = p337za.w.a(Integer.valueOf(marginEnd), Integer.valueOf((marginEnd * iIntValue2) / iIntValue));
            }
        }
        int iIntValue5 = ((Number) qVarA.a()).intValue();
        int iIntValue6 = ((Number) qVarA.b()).intValue();
        AbstractC5052r4 abstractC5052r9 = this.binding;
        if (abstractC5052r9 == null) {
            C4448t.w("binding");
            abstractC5052r9 = null;
        }
        ViewGroup.LayoutParams layoutParams5 = abstractC5052r9.f53990x.getLayoutParams();
        layoutParams5.width = iIntValue5;
        layoutParams5.height = iIntValue6;
        AbstractC5052r4 abstractC5052r10 = this.binding;
        if (abstractC5052r10 == null) {
            C4448t.w("binding");
            abstractC5052r10 = null;
        }
        abstractC5052r10.f53990x.setLayoutParams(layoutParams5);
        ExoPlayer exoPlayerE = new ExoPlayer.b(requireContext()).e();
        C4448t.e(exoPlayerE, "build(...)");
        AbstractC5052r4 abstractC5052r11 = this.binding;
        if (abstractC5052r11 == null) {
            C4448t.w("binding");
        } else {
            abstractC5052r4 = abstractC5052r11;
        }
        abstractC5052r4.f53988G.setPlayer(exoPlayerE);
        J0.u uVarB = J0.u.b(uri);
        C4448t.e(uVarB, "fromUri(...)");
        exoPlayerE.H0(uVarB);
        exoPlayerE.h0(new d());
        exoPlayerE.t();
        exoPlayerE.y();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Q());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            p159m0.e0.b(window, false);
        }
        W();
        return dialog;
    }

    public Ka.l<K8.p0, p337za.G> T() {
        return this.onClickListener;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        AbstractC5052r4 abstractC5052r4 = this.binding;
        if (abstractC5052r4 == null) {
            C4448t.w("binding");
            abstractC5052r4 = null;
        }
        abstractC5052r4.f53988G.setPlayer(null);
        super.onDestroyView();
    }

    @Override // K8.m0
    public void p(Ka.l<? super K8.p0, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
