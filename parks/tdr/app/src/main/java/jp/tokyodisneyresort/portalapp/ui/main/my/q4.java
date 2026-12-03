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
import androidx.databinding.ViewDataBinding;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0004R.\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "Landroidx/fragment/app/o;", "LL8/l0;", "<init>", "()V", "Landroid/view/View;", "R", "()Landroid/view/View;", "Lza/G;", "S", "Y", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "Lkotlin/Function1;", "LL8/o0;", "q", "LKa/l;", "V", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "Lx7/t4;", "r", "Lx7/t4;", "binding", "s", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q4 extends androidx.fragment.app.o implements L8.l0 {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.l<? super L8.o0, p079za.G> onClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.p4
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return q4.X((L8.o0) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private x7.t4 binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.q4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/q4$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlightList", "Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "a", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/ui/main/my/q4;", "", "KEY_SHOW_ACTION", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final q4 a(List<? extends Spotlight> spotlightList) {
            Boolean boolValueOf;
            q4 q4Var = new q4();
            if (spotlightList != null) {
                boolean z = false;
                if (!spotlightList.isEmpty()) {
                    Iterator<T> it = spotlightList.iterator();
                    while (it.hasNext()) {
                        if (((Spotlight) it.next()).dn() == L8.o0.PALPALOOZA.getSpotlightIdentifier()) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            q4Var.setArguments(j0.d.a(new p079za.q[]{p079za.w.a("key_show_action", boolValueOf)}));
            return q4Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q4.this.V().invoke(L8.o0.PALPALOOZA);
            q4.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q4.this.w();
        }
    }

    /* JADX INFO: compiled from: TakeOverPalpaloozaDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/q4$d", "LK0/A$d;", "Lza/G;", "Y", "()V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements K0.A.d {
        d() {
        }

        public void Y() {
            super.Y();
            q4.this.S();
            x7.t4 t4Var = q4.this.binding;
            if (t4Var == null) {
                C1346t.w("binding");
                t4Var = null;
            }
            View overlay = t4Var.E;
            C1346t.e(overlay, "overlay");
            overlay.setVisibility(8);
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            q4.this.S();
            x7.t4 t4Var = q4.this.binding;
            if (t4Var == null) {
                C1346t.w("binding");
                t4Var = null;
            }
            View overlay = t4Var.E;
            C1346t.e(overlay, "overlay");
            overlay.setVisibility(8);
        }
    }

    private final View R() {
        this.binding = x7.t4.D(getLayoutInflater());
        v7.f fVar = v7.f.a;
        Set setX = fVar.X();
        setX.add(L8.o0.PALPALOOZA);
        fVar.B1(setX);
        J(false);
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S() {
        x7.t4 t4Var = this.binding;
        x7.t4 t4Var2 = null;
        if (t4Var == null) {
            C1346t.w("binding");
            t4Var = null;
        }
        TextView title = t4Var.F;
        C1346t.e(title, "title");
        L8.o0 o0Var = L8.o0.PALPALOOZA;
        U7.d1.j(title, getString(o0Var.getTitleTextRes()));
        x7.t4 t4Var3 = this.binding;
        if (t4Var3 == null) {
            C1346t.w("binding");
            t4Var3 = null;
        }
        TextView description = t4Var3.B;
        C1346t.e(description, "description");
        U7.d1.j(description, getString(o0Var.getDescriptionTextRes()));
        x7.t4 t4Var4 = this.binding;
        if (t4Var4 == null) {
            C1346t.w("binding");
            t4Var4 = null;
        }
        TextView action = t4Var4.w;
        C1346t.e(action, "action");
        U7.d1.j(action, getString(o0Var.getActionTextRes()));
        Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean("key_show_action") : false;
        x7.t4 t4Var5 = this.binding;
        if (t4Var5 == null) {
            C1346t.w("binding");
            t4Var5 = null;
        }
        TextView action2 = t4Var5.w;
        C1346t.e(action2, "action");
        action2.setVisibility(z ? 0 : 8);
        x7.t4 t4Var6 = this.binding;
        if (t4Var6 == null) {
            C1346t.w("binding");
            t4Var6 = null;
        }
        TextView action3 = t4Var6.w;
        C1346t.e(action3, "action");
        action3.setOnClickListener(new b());
        x7.t4 t4Var7 = this.binding;
        if (t4Var7 == null) {
            C1346t.w("binding");
        } else {
            t4Var2 = t4Var7;
        }
        ImageView close = t4Var2.y;
        C1346t.e(close, "close");
        close.setOnClickListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X(L8.o0 it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    private final void Y() {
        p079za.q qVarA;
        int i = R.raw.takeover_palpalooza;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Uri uri = Uri.parse(U7.P0.d(i, contextRequireContext));
        C1346t.c(uri);
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        p079za.q<Integer, Integer> qVarL = U7.l1.l(uri, contextRequireContext2);
        int iIntValue = qVarL.a().intValue();
        int iIntValue2 = qVarL.b().intValue();
        Context contextRequireContext3 = requireContext();
        C1346t.e(contextRequireContext3, "requireContext(...)");
        p079za.q<Integer, Integer> qVarB = jp.tokyodisneyresort.portalapp.utils.J0.b(contextRequireContext3);
        int iIntValue3 = qVarB.a().intValue();
        int iIntValue4 = qVarB.b().intValue();
        x7.t4 t4Var = null;
        if (iIntValue == 0 || iIntValue2 == 0) {
            qVarA = p079za.w.a(-1, -1);
        } else {
            if (iIntValue * iIntValue4 < iIntValue2 * iIntValue3) {
                x7.t4 t4Var2 = this.binding;
                if (t4Var2 == null) {
                    C1346t.w("binding");
                    t4Var2 = null;
                }
                CardView cardView = t4Var2.x;
                C1346t.e(cardView, "cardView");
                ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i2 = iIntValue4 - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
                x7.t4 t4Var3 = this.binding;
                if (t4Var3 == null) {
                    C1346t.w("binding");
                    t4Var3 = null;
                }
                CardView cardView2 = t4Var3.x;
                C1346t.e(cardView2, "cardView");
                ViewGroup.LayoutParams layoutParams2 = cardView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                int i3 = i2 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
                qVarA = p079za.w.a(Integer.valueOf((iIntValue * i3) / iIntValue2), Integer.valueOf(i3));
            } else {
                x7.t4 t4Var4 = this.binding;
                if (t4Var4 == null) {
                    C1346t.w("binding");
                    t4Var4 = null;
                }
                CardView cardView3 = t4Var4.x;
                C1346t.e(cardView3, "cardView");
                ViewGroup.LayoutParams layoutParams3 = cardView3.getLayoutParams();
                int marginStart = iIntValue3 - (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginStart() : 0);
                x7.t4 t4Var5 = this.binding;
                if (t4Var5 == null) {
                    C1346t.w("binding");
                    t4Var5 = null;
                }
                CardView cardView4 = t4Var5.x;
                C1346t.e(cardView4, "cardView");
                ViewGroup.LayoutParams layoutParams4 = cardView4.getLayoutParams();
                int marginEnd = marginStart - (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).getMarginEnd() : 0);
                qVarA = p079za.w.a(Integer.valueOf(marginEnd), Integer.valueOf((marginEnd * iIntValue2) / iIntValue));
            }
        }
        int iIntValue5 = ((Number) qVarA.a()).intValue();
        int iIntValue6 = ((Number) qVarA.b()).intValue();
        x7.t4 t4Var6 = this.binding;
        if (t4Var6 == null) {
            C1346t.w("binding");
            t4Var6 = null;
        }
        ViewGroup.LayoutParams layoutParams5 = t4Var6.x.getLayoutParams();
        layoutParams5.width = iIntValue5;
        layoutParams5.height = iIntValue6;
        x7.t4 t4Var7 = this.binding;
        if (t4Var7 == null) {
            C1346t.w("binding");
            t4Var7 = null;
        }
        t4Var7.x.setLayoutParams(layoutParams5);
        ExoPlayer exoPlayerE = new ExoPlayer.b(requireContext()).e();
        C1346t.e(exoPlayerE, "build(...)");
        x7.t4 t4Var8 = this.binding;
        if (t4Var8 == null) {
            C1346t.w("binding");
        } else {
            t4Var = t4Var8;
        }
        t4Var.G.setPlayer(exoPlayerE);
        K0.u uVarB = K0.u.b(uri);
        C1346t.e(uVarB, "fromUri(...)");
        exoPlayerE.I0(uVarB);
        exoPlayerE.a0(new d());
        exoPlayerE.t();
        exoPlayerE.y();
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(R());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            n0.e0.b(window, false);
        }
        Y();
        return dialog;
    }

    public Ka.l<L8.o0, p079za.G> V() {
        return this.onClickListener;
    }

    @Override // L8.l0
    public void o(Ka.l<? super L8.o0, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }

    public void onDestroyView() {
        x7.t4 t4Var = this.binding;
        if (t4Var == null) {
            C1346t.w("binding");
            t4Var = null;
        }
        t4Var.G.setPlayer((K0.A) null);
        super.onDestroyView();
    }
}
