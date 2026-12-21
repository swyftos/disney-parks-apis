package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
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
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessPurchaseAgreementFragment;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p088g8.PremierAccessOffer;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4929d6;
import p283v8.ActionCreate;
import p296w8.O3;
import p311xa.A0;
import p311xa.H;
import p311xa.e1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessPurchaseAgreementFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010*\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0004\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessPurchaseAgreementFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/text/Spanned;", "spannedString", "I", "(Landroid/text/Spanned;)Landroid/text/Spanned;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/d6;", "b", "Lt7/d6;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lv8/d;", "d", "Lv8/d;", "z", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw8/O3;", "e", "Lw8/O3;", "y", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "A", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "g", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessPurchaseAgreementFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4929d6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.E0
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessPurchaseAgreementFragment.E(this.f34145a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC4929d6 abstractC4929d6 = PremierAccessPurchaseAgreementFragment.this.binding;
            AbstractC4929d6 abstractC4929d7 = null;
            if (abstractC4929d6 == null) {
                C4448t.w("binding");
                abstractC4929d6 = null;
            }
            CheckBox checkBox = abstractC4929d6.f53312y;
            AbstractC4929d6 abstractC4929d8 = PremierAccessPurchaseAgreementFragment.this.binding;
            if (abstractC4929d8 == null) {
                C4448t.w("binding");
            } else {
                abstractC4929d7 = abstractC4929d8;
            }
            checkBox.setChecked(!abstractC4929d7.f53312y.isChecked());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessPurchaseAgreementFragment f46168b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46169a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f46170b;

            public a(View view, b bVar) {
                this.f46169a = view;
                this.f46170b = bVar;
            }

            public final void a(Long l10) {
                this.f46169a.setOnClickListener(this.f46170b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
            this.f46167a = view;
            this.f46168b = premierAccessPurchaseAgreementFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46167a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46167a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46167a, this)));
            O1.d.a(this.f46168b).T();
            PremierAccessOffer premierAccessOfferE = this.f46168b.C().F1().e();
            if (premierAccessOfferE != null) {
                p283v8.d.c(this.f46168b.z(), new ActionCreate[]{this.f46168b.y().K(premierAccessOfferE.getStartAt(), premierAccessOfferE.getEndAt())}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: PremierAccessPurchaseAgreementFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessPurchaseAgreementFragment$c", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "Lza/G;", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends ClickableSpan {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ URLSpan f46172b;

        c(URLSpan uRLSpan) {
            this.f46172b = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            C4448t.f(widget, "widget");
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context contextRequireContext = PremierAccessPurchaseAgreementFragment.this.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            String url = this.f46172b.getURL();
            C4448t.e(url, "getURL(...)");
            PremierAccessPurchaseAgreementFragment.this.startActivity(WebViewActivity.Companion.b(companion, contextRequireContext, url, false, null, 12, null));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            C4448t.f(ds, "ds");
            super.updateDrawState(ds);
            ds.setUnderlineText(false);
            ds.setColor(androidx.core.content.a.c(PremierAccessPurchaseAgreementFragment.this.requireContext(), R$color.link_color));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
        premierAccessPurchaseAgreementFragment.D(O1.d.a(premierAccessPurchaseAgreementFragment), premierAccessPurchaseAgreementFragment.y(), premierAccessPurchaseAgreementFragment.C(), premierAccessPurchaseAgreementFragment.z(), R$id.premierAccessPurchaseAgreementFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment) {
        premierAccessPurchaseAgreementFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, CompoundButton compoundButton, boolean z10) {
        C4448t.f(compoundButton, "<unused var>");
        AbstractC4929d6 abstractC4929d6 = premierAccessPurchaseAgreementFragment.binding;
        AbstractC4929d6 abstractC4929d7 = null;
        if (abstractC4929d6 == null) {
            C4448t.w("binding");
            abstractC4929d6 = null;
        }
        TextView textView = abstractC4929d6.f53308B;
        AbstractC4929d6 abstractC4929d8 = premierAccessPurchaseAgreementFragment.binding;
        if (abstractC4929d8 == null) {
            C4448t.w("binding");
        } else {
            abstractC4929d7 = abstractC4929d8;
        }
        textView.setEnabled(abstractC4929d7.f53312y.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessPurchaseAgreementFragment premierAccessPurchaseAgreementFragment, PremierAccessOffer it) {
        C4448t.f(it, "it");
        AbstractC4929d6 abstractC4929d6 = premierAccessPurchaseAgreementFragment.binding;
        AbstractC4929d6 abstractC4929d7 = null;
        if (abstractC4929d6 == null) {
            C4448t.w("binding");
            abstractC4929d6 = null;
        }
        abstractC4929d6.f53310w.setText(premierAccessPurchaseAgreementFragment.I(e1.d(it.getCaution())));
        AbstractC4929d6 abstractC4929d8 = premierAccessPurchaseAgreementFragment.binding;
        if (abstractC4929d8 == null) {
            C4448t.w("binding");
        } else {
            abstractC4929d7 = abstractC4929d8;
        }
        abstractC4929d7.f53310w.setMovementMethod(LinkMovementMethod.getInstance());
        return G.f62060a;
    }

    private final Spanned I(Spanned spannedString) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedString);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        C4448t.c(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new c(uRLSpan), spanStart, spanEnd, 18);
        }
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public final U A() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore C() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void D(m mVar, O3 o10, PremierAccessScreenStore premierAccessScreenStore, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.a(this, mVar, o10, premierAccessScreenStore, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4929d6 abstractC4929d6D = AbstractC4929d6.D(inflater);
        this.binding = abstractC4929d6D;
        if (abstractC4929d6D == null) {
            C4448t.w("binding");
            abstractC4929d6D = null;
        }
        return abstractC4929d6D.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4929d6 abstractC4929d6 = this.binding;
        if (abstractC4929d6 == null) {
            C4448t.w("binding");
            abstractC4929d6 = null;
        }
        OlcToolbar olcToolbar = abstractC4929d6.f53309C;
        C4448t.e(olcToolbar, "olcToolbar");
        olcToolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.F0
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessPurchaseAgreementFragment.F(this.f34147a);
            }
        });
        AbstractC4929d6 abstractC4929d7 = this.binding;
        if (abstractC4929d7 == null) {
            C4448t.w("binding");
            abstractC4929d7 = null;
        }
        LinearLayout confirmCheck = abstractC4929d7.f53311x;
        C4448t.e(confirmCheck, "confirmCheck");
        confirmCheck.setOnClickListener(new a());
        AbstractC4929d6 abstractC4929d8 = this.binding;
        if (abstractC4929d8 == null) {
            C4448t.w("binding");
            abstractC4929d8 = null;
        }
        abstractC4929d8.f53312y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ha.G0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                PremierAccessPurchaseAgreementFragment.G(this.f34150a, compoundButton, z10);
            }
        });
        AbstractC4929d6 abstractC4929d9 = this.binding;
        if (abstractC4929d9 == null) {
            C4448t.w("binding");
            abstractC4929d9 = null;
        }
        TextView nextStep = abstractC4929d9.f53308B;
        C4448t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new b(nextStep, this));
        LiveData<PremierAccessOffer> liveDataF1 = C().F1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataF1, viewLifecycleOwner, new l() { // from class: ha.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessPurchaseAgreementFragment.H(this.f34152a, (PremierAccessOffer) obj);
            }
        });
        U.x1(A(), "DisneyPremierAccess_Agreements", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_TERMS_OF_AGREEMENT);
    }

    public final O3 y() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d z() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }
}
