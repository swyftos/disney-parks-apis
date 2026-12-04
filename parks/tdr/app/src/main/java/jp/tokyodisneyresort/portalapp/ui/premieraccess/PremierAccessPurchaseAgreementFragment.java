package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import U7.C1960z0;
import U7.c1;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import h8.m;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessPurchaseAgreementFragment;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.Y;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1802o3;
import p079za.G;
import w7.U;
import x7.f6;

/* JADX INFO: compiled from: PremierAccessPurchaseAgreementFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010*\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0004\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessPurchaseAgreementFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/text/Spanned;", "spannedString", "K", "(Landroid/text/Spanned;)Landroid/text/Spanned;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/f6;", "b", "Lx7/f6;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/d;", "d", "Lw8/d;", "A", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lx8/o3;", "e", "Lx8/o3;", "y", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "B", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessPurchaseAgreementFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private f6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.D0
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessPurchaseAgreementFragment.F(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f6 f6Var = PremierAccessPurchaseAgreementFragment.this.binding;
            f6 f6Var2 = null;
            if (f6Var == null) {
                C1346t.w("binding");
                f6Var = null;
            }
            CheckBox checkBox = f6Var.y;
            f6 f6Var3 = PremierAccessPurchaseAgreementFragment.this.binding;
            if (f6Var3 == null) {
                C1346t.w("binding");
            } else {
                f6Var2 = f6Var3;
            }
            checkBox.setChecked(!f6Var2.y.isChecked());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessPurchaseAgreementFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            this.a = view;
            this.b = premierAccessPurchaseAgreementFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).T();
            m mVar = (m) this.b.C().F1().e();
            if (mVar != null) {
                p066w8.d.c(this.b.A(), new ActionCreate[]{this.b.y().L(mVar.d(), mVar.b())}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: PremierAccessPurchaseAgreementFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessPurchaseAgreementFragment$c", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "Lza/G;", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends ClickableSpan {
        final /* synthetic */ URLSpan b;

        c(URLSpan uRLSpan) {
            this.b = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            C1346t.f(widget, "widget");
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context contextRequireContext = PremierAccessPurchaseAgreementFragment.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            String url = this.b.getURL();
            C1346t.e(url, "getURL(...)");
            PremierAccessPurchaseAgreementFragment.this.startActivity(WebViewActivity.Companion.b(companion, contextRequireContext, url, false, null, 12, null));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            C1346t.f(ds, "ds");
            super.updateDrawState(ds);
            ds.setUnderlineText(false);
            ds.setColor(androidx.core.content.a.c(PremierAccessPurchaseAgreementFragment.this.requireContext(), R.color.link_color));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
        premierAccessPurchaseAgreementFragment.D(P1.d.a(premierAccessPurchaseAgreementFragment), premierAccessPurchaseAgreementFragment.y(), premierAccessPurchaseAgreementFragment.C(), premierAccessPurchaseAgreementFragment.A(), R.id.premierAccessPurchaseAgreementFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
        premierAccessPurchaseAgreementFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, CompoundButton compoundButton, boolean z) {
        C1346t.f(compoundButton, "<unused var>");
        f6 f6Var = premierAccessPurchaseAgreementFragment.binding;
        f6 f6Var2 = null;
        if (f6Var == null) {
            C1346t.w("binding");
            f6Var = null;
        }
        TextView textView = f6Var.B;
        f6 f6Var3 = premierAccessPurchaseAgreementFragment.binding;
        if (f6Var3 == null) {
            C1346t.w("binding");
        } else {
            f6Var2 = f6Var3;
        }
        textView.setEnabled(f6Var2.y.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, m it) {
        C1346t.f(it, "it");
        f6 f6Var = premierAccessPurchaseAgreementFragment.binding;
        f6 f6Var2 = null;
        if (f6Var == null) {
            C1346t.w("binding");
            f6Var = null;
        }
        f6Var.w.setText(premierAccessPurchaseAgreementFragment.K(c1.d(it.a())));
        f6 f6Var3 = premierAccessPurchaseAgreementFragment.binding;
        if (f6Var3 == null) {
            C1346t.w("binding");
        } else {
            f6Var2 = f6Var3;
        }
        f6Var2.w.setMovementMethod(LinkMovementMethod.getInstance());
        return G.a;
    }

    private final Spanned K(Spanned spannedString) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedString);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        C1346t.c(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new c(uRLSpan), spanStart, spanEnd, 18);
        }
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public final p066w8.d A() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U B() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore C() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void D(O1.m mVar, C1802o3 c1802o3, PremierAccessScreenStore premierAccessScreenStore, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.a(this, mVar, c1802o3, premierAccessScreenStore, dVar, i);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = f6.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        return viewDataBindingD.o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        f6 f6Var = this.binding;
        f6 f6Var2 = null;
        if (f6Var == null) {
            C1346t.w("binding");
            f6Var = null;
        }
        OlcToolbar olcToolbar = f6Var.C;
        C1346t.e(olcToolbar, "olcToolbar");
        olcToolbar.setNavigationOnClickListener(new Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.E0
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessPurchaseAgreementFragment.G(this.a);
            }
        });
        f6 f6Var3 = this.binding;
        if (f6Var3 == null) {
            C1346t.w("binding");
            f6Var3 = null;
        }
        LinearLayout confirmCheck = f6Var3.x;
        C1346t.e(confirmCheck, "confirmCheck");
        confirmCheck.setOnClickListener(new a());
        f6 f6Var4 = this.binding;
        if (f6Var4 == null) {
            C1346t.w("binding");
            f6Var4 = null;
        }
        f6Var4.y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ia.F0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PremierAccessPurchaseAgreementFragment.H(this.a, compoundButton, z);
            }
        });
        f6 f6Var5 = this.binding;
        if (f6Var5 == null) {
            C1346t.w("binding");
        } else {
            f6Var2 = f6Var5;
        }
        TextView nextStep = f6Var2.B;
        C1346t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new b(nextStep, this));
        LiveData<m> liveDataF1 = C().F1();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF1, viewLifecycleOwner, new l() { // from class: ia.G0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessPurchaseAgreementFragment.J(this.a, (m) obj);
            }
        });
        B().w1("DisneyPremierAccess_Agreements");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.R1);
    }

    public final C1802o3 y() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }
}
