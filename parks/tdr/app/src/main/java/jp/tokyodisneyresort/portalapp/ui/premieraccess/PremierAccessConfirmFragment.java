package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import B8.b;
import G7.C;
import G7.c;
import G7.y;
import Ka.l;
import Ka.p;
import L8.Y;
import O7.e0;
import Tb.h;
import U7.C1938o;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import h8.d;
import h8.m;
import h8.n;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.G0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p068wa.C1640c;
import p070x8.C1802o3;
import p079za.G;
import p079za.w;
import w7.U;
import x7.d6;

/* JADX INFO: compiled from: PremierAccessConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J'\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\tJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020#2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\tR\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R(\u0010A\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u0010\u0004\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00070f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006l"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "o0", "(Landroid/os/Bundle;)V", "V0", "Z0", "m0", "Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "h0", "()Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "", "mail", "L0", "(Ljava/lang/String;)V", "a1", "Q0", "Y0", "httpAccept", "httpUserAgent", "emailAddress", "K0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "J0", "T0", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "outState", "onSaveInstanceState", "Lx7/d6;", "b", "Lx7/d6;", "binding", "Lw8/d;", "c", "Lw8/d;", "g0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "j0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "e", "Lx8/o3;", "f0", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "i0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "LTb/h;", "g", "LTb/h;", "timerSubscription", "", "h", "J", "startTimeMillis", "", "i", "Z", "isTimedOut", "Lkotlin/Function0;", "j", "LKa/a;", "onBackHandler", "k", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessConfirmFragment extends e7.b implements a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private d6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isTimedOut;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.n
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessConfirmFragment.p0(this.a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessConfirmFragment b;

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

        public b(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.a = view;
            this.b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            CreditCardResponse creditCardResponse = (CreditCardResponse) this.b.j0().v1().e();
            if (!(creditCardResponse != null ? C1938o.b(creditCardResponse) : false)) {
                this.b.Q0();
                return;
            }
            if ((this.b.h0().getText().length() == 0) || this.b.h0().getText().length() >= 255) {
                this.b.T0();
                return;
            }
            this.b.Z0();
            e0 e0Var = (e0) this.b.j0().C1().e();
            if (e0Var != null) {
                this.b.K0(e0Var.a(), e0Var.b(), this.b.h0().getText());
                return;
            }
            Context contextRequireContext = this.b.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            new C1640c(contextRequireContext).c(this.b.new e());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessConfirmFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.a = view;
            this.b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.Y0();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessConfirmFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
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

        public d(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.a = view;
            this.b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.Y0();
        }
    }

    /* JADX INFO: compiled from: PremierAccessConfirmFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class e implements p<String, String, G> {
        e() {
        }

        public final void a(String userAgent, String accept) {
            C1346t.f(userAgent, "userAgent");
            C1346t.f(accept, "accept");
            p066w8.d.c(PremierAccessConfirmFragment.this.g0(), new ActionCreate[]{PremierAccessConfirmFragment.this.f0().v0(userAgent, accept)}, null, null, 6, null);
            PremierAccessConfirmFragment premierAccessConfirmFragment = PremierAccessConfirmFragment.this;
            premierAccessConfirmFragment.K0(accept, userAgent, premierAccessConfirmFragment.h0().getText());
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ G invoke(String str, String str2) {
            a(str, str2);
            return G.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(PremierAccessConfirmFragment premierAccessConfirmFragment, String str) {
        p066w8.d.c(premierAccessConfirmFragment.g0(), new ActionCreate[]{premierAccessConfirmFragment.f0().O()}, null, null, 6, null);
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        C1346t.c(str);
        K.H(contextRequireContext, null, str, null, 8, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(final PremierAccessConfirmFragment premierAccessConfirmFragment, final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        if (C1346t.a(actionError.getErrorTag(), "error_tag_credit_card_email")) {
            Context contextRequireContext = premierAccessConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Throwable error = actionError.getError();
            Context contextRequireContext2 = premierAccessConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.A(contextRequireContext, C1946s.h(error, contextRequireContext2, false, null, 6, null), null, new Ka.a() { // from class: ia.s
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.C0(this.a);
                }
            }, 4, null);
        } else if (C1946s.w0(actionError.getError())) {
            Context contextRequireContext3 = premierAccessConfirmFragment.requireContext();
            C1346t.e(contextRequireContext3, "requireContext(...)");
            Throwable error2 = actionError.getError();
            Context contextRequireContext4 = premierAccessConfirmFragment.requireContext();
            C1346t.e(contextRequireContext4, "requireContext(...)");
            K.H(contextRequireContext3, null, C1946s.h(error2, contextRequireContext4, false, null, 6, null), null, 8, null);
        } else if (C1946s.C0(actionError.getError())) {
            X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new l() { // from class: ia.t
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.D0(actionError, premierAccessConfirmFragment, (Y.a) obj);
                }
            }), "OlcBlurDialogFragment"));
        } else if (C1946s.x0(actionError.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ia.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.E0(actionError, premierAccessConfirmFragment, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.v
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.F0(yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ia.w
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.G0(this.a, actionError);
                }
            };
            String string = premierAccessConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            Context contextRequireContext5 = premierAccessConfirmFragment.requireContext();
            C1346t.e(contextRequireContext5, "requireContext(...)");
            K.s(contextRequireContext5, actionError.getError(), new Ka.a() { // from class: ia.x
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.H0();
                }
            }, aVar, L.DIALOG, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(PremierAccessConfirmFragment premierAccessConfirmFragment) {
        premierAccessConfirmFragment.J0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(B8.b bVar, PremierAccessConfirmFragment premierAccessConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.e(false);
        build.d(false);
        String string = premierAccessConfirmFragment.getString(R.string.label_close);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(B8.b bVar, PremierAccessConfirmFragment premierAccessConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessConfirmFragment.getString(R.string.label_premier_access_reselect_begin);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).L(R.id.action_premierAccessConfirmFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PremierAccessConfirmFragment premierAccessConfirmFragment, B8.b bVar) {
        p066w8.d dVarG0 = premierAccessConfirmFragment.g0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarG0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(PremierAccessConfirmFragment premierAccessConfirmFragment, h8.d it) {
        C1346t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) premierAccessConfirmFragment.j0().c().e();
        if (bVar == null) {
            return G.a;
        }
        d6 d6Var = premierAccessConfirmFragment.binding;
        d6 d6Var2 = null;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        d6Var.w.J(it.L4().mh(), it.L4().K6(), bVar.getSelectedIconRes());
        d6 d6Var3 = premierAccessConfirmFragment.binding;
        if (d6Var3 == null) {
            C1346t.w("binding");
            d6Var3 = null;
        }
        d6Var3.x.setText(it.L4().getName());
        d6 d6Var4 = premierAccessConfirmFragment.binding;
        if (d6Var4 == null) {
            C1346t.w("binding");
            d6Var4 = null;
        }
        d6Var4.I.scrollTo(0, 0);
        Date date = (Date) premierAccessConfirmFragment.j0().K1().e();
        C c2 = (C) premierAccessConfirmFragment.j0().D1().e();
        String strF = c2 != null ? c2.f() : null;
        C c3 = (C) premierAccessConfirmFragment.j0().D1().e();
        String strE = c3 != null ? c3.e() : null;
        PremierAccessConfirmUseTimeAndTicketView.ShowArea showArea = ((strF != null || (strE != null && strE.length() > 0)) ? premierAccessConfirmFragment : null) != null ? new PremierAccessConfirmUseTimeAndTicketView.ShowArea(strF, strE) : null;
        d6 d6Var5 = premierAccessConfirmFragment.binding;
        if (d6Var5 == null) {
            C1346t.w("binding");
        } else {
            d6Var2 = d6Var5;
        }
        d6Var2.M.setShowData(new PremierAccessConfirmUseTimeAndTicketView.ShowData(it.E4(), it.B4(), showArea, date, bVar));
        return G.a;
    }

    private final void J0() {
        g0().b(new ActionCreate[]{f0().b0()}, u.FULL_SCREEN, "error_tag_credit_card_email");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(String httpAccept, String httpUserAgent, String emailAddress) {
        m mVar = (m) j0().F1().e();
        String strC = mVar != null ? mVar.c() : null;
        if (strC != null) {
            p066w8.d.c(g0(), new ActionCreate[]{f0().c0(strC, httpAccept, httpUserAgent, emailAddress)}, u.FULL_SCREEN, null, 4, null);
        }
    }

    private final void L0(String mail) {
        final ClearEditTextView clearEditTextViewH0 = h0();
        clearEditTextViewH0.setText(mail);
        clearEditTextViewH0.setFocusChange(new l() { // from class: ia.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.M0(this.a, clearEditTextViewH0, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextViewH0.setEditTextStateChanged(new l() { // from class: ia.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.O0(this.a, (EditText) obj);
            }
        });
        clearEditTextViewH0.setEditorAction(new l() { // from class: ia.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.P0(clearEditTextViewH0, ((Integer) obj).intValue());
            }
        });
        d6 d6Var = this.binding;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        View viewFindViewById = d6Var.y.findViewById(R.id.email_address_title);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.d((TextView) viewFindViewById, mail.length() > 0 ? R.color.b4 : R.color.g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(PremierAccessConfirmFragment premierAccessConfirmFragment, ClearEditTextView clearEditTextView, boolean z) {
        d6 d6Var = premierAccessConfirmFragment.binding;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        View viewFindViewById = d6Var.y.findViewById(R.id.email_address_title);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.d((TextView) viewFindViewById, (z || clearEditTextView.getText().length() > 0) ? R.color.b4 : R.color.g3);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(PremierAccessConfirmFragment premierAccessConfirmFragment, EditText it) {
        C1346t.f(it, "it");
        premierAccessConfirmFragment.a1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P0(ClearEditTextView clearEditTextView, int i) {
        if (i == 6) {
            clearEditTextView.clearFocus();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        Y yB = Y.INSTANCE.b(new l() { // from class: ia.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.R0(this.a, (Y.a) obj);
            }
        });
        yB.o(new l() { // from class: ia.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.S0(this.a, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(PremierAccessConfirmFragment premierAccessConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(premierAccessConfirmFragment.getString(R.string.label_no_card_holder_dialog_message));
        build.c(true);
        build.d(true);
        String string = premierAccessConfirmFragment.getString(R.string.label_no_card_holder_dialog_button_message);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(PremierAccessConfirmFragment premierAccessConfirmFragment, String it) {
        C1346t.f(it, "it");
        premierAccessConfirmFragment.Y0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0() {
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new l() { // from class: ia.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.U0(this.a, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(PremierAccessConfirmFragment premierAccessConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(premierAccessConfirmFragment.getString(R.string.label_mail_entry_error));
        build.e(false);
        build.d(false);
        String string = premierAccessConfirmFragment.getString(R.string.label_close);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    private final void V0() {
        Z0();
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(15L)) - System.currentTimeMillis();
        if (millis <= 0) {
            m0();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final l lVar = new l() { // from class: ia.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.W0(this.a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: ia.F
            @Override // Xb.b
            public final void a(Object obj) {
                PremierAccessConfirmFragment.X0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(PremierAccessConfirmFragment premierAccessConfirmFragment, Long l) {
        premierAccessConfirmFragment.m0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0() {
        h hVar = this.timerSubscription;
        if (hVar != null) {
            hVar.d();
        }
        this.timerSubscription = null;
        p066w8.d.c(g0(), new ActionCreate[]{f0().V()}, null, null, 6, null);
    }

    private final void a1() {
        d6 d6Var = this.binding;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        TextView textView = d6Var.C;
        CreditCardResponse creditCardResponse = (CreditCardResponse) j0().v1().e();
        boolean z = false;
        if (creditCardResponse != null ? C1938o.a(creditCardResponse) : false) {
            Integer num = (Integer) j0().H1().e();
            int i = R.id.premierAccessConfirmFragment;
            if (num == null || num.intValue() != i) {
                if (h0().getText().length() > 0) {
                    z = true;
                }
            }
        }
        textView.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClearEditTextView h0() {
        d6 d6Var = this.binding;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        Object objFindViewById = d6Var.y.findViewById(R.id.email_address_edit);
        C1346t.e(objFindViewById, "findViewById(...)");
        return (ClearEditTextView) objFindViewById;
    }

    private final void m0() {
        if (this.isTimedOut) {
            return;
        }
        this.isTimedOut = true;
        p066w8.d.c(g0(), new ActionCreate[]{f0().k0(R.id.premierAccessConfirmFragment)}, null, null, 6, null);
        String string = getString(R.string.label_snack_bar_title_error);
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_premier_access_confirm_timeout_error);
        C1346t.e(string2, "getString(...)");
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, string2, new Ka.a() { // from class: ia.r
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConfirmFragment.n0();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.a;
    }

    private final void o0(Bundle savedInstanceState) {
        if (savedInstanceState != null && savedInstanceState.containsKey("key_premier_access_start_time")) {
            this.startTimeMillis = savedInstanceState.getLong("key_premier_access_start_time");
        }
        if (savedInstanceState != null && savedInstanceState.containsKey("key_is_timed_out")) {
            this.isTimedOut = savedInstanceState.getBoolean("key_is_timed_out");
        }
        if (this.startTimeMillis == 0) {
            this.startTimeMillis = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(PremierAccessConfirmFragment premierAccessConfirmFragment) {
        P1.d.a(premierAccessConfirmFragment).U(((h8.d) premierAccessConfirmFragment.j0().e().e()) instanceof h8.b ? R.id.premierAccessSelectAreaFragment : R.id.premierAccessTimeSelectFragment, false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PremierAccessConfirmFragment premierAccessConfirmFragment) {
        premierAccessConfirmFragment.onBackHandler.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(PremierAccessConfirmFragment premierAccessConfirmFragment, List list) {
        d6 d6Var = null;
        if (((h8.d) premierAccessConfirmFragment.j0().e().e()) instanceof h8.b) {
            C c2 = (C) premierAccessConfirmFragment.j0().D1().e();
            if (c2 != null) {
                d6 d6Var2 = premierAccessConfirmFragment.binding;
                if (d6Var2 == null) {
                    C1346t.w("binding");
                } else {
                    d6Var = d6Var2;
                }
                d6Var.M.J(list, c2);
            }
        } else {
            d6 d6Var3 = premierAccessConfirmFragment.binding;
            if (d6Var3 == null) {
                C1346t.w("binding");
            } else {
                d6Var = d6Var3;
            }
            d6Var.M.setSelectedTickets(list);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PremierAccessConfirmFragment premierAccessConfirmFragment, CreditCardResponse it) {
        C1346t.f(it, "it");
        d6 d6Var = premierAccessConfirmFragment.binding;
        d6 d6Var2 = null;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        View viewFindViewById = d6Var.y.findViewById(R.id.credit_info_group);
        C1346t.e(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(C1938o.a(it) ? 0 : 8);
        d6 d6Var3 = premierAccessConfirmFragment.binding;
        if (d6Var3 == null) {
            C1346t.w("binding");
            d6Var3 = null;
        }
        View viewFindViewById2 = d6Var3.y.findViewById(R.id.credit_add);
        C1346t.e(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setVisibility(C1938o.a(it) ? 8 : 0);
        if (C1938o.a(it)) {
            d6 d6Var4 = premierAccessConfirmFragment.binding;
            if (d6Var4 == null) {
                C1346t.w("binding");
            } else {
                d6Var2 = d6Var4;
            }
            ((TextView) d6Var2.y.findViewById(R.id.credit_number)).setText(it.an());
            premierAccessConfirmFragment.J0();
        }
        premierAccessConfirmFragment.a1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(PremierAccessConfirmFragment premierAccessConfirmFragment, G7.c it) {
        C1346t.f(it, "it");
        String strA = it.a();
        if (strA == null) {
            strA = "";
        }
        premierAccessConfirmFragment.L0(strA);
        premierAccessConfirmFragment.a1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(PremierAccessConfirmFragment premierAccessConfirmFragment, Integer num) {
        premierAccessConfirmFragment.a1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(PremierAccessConfirmFragment premierAccessConfirmFragment, y yVar) {
        if (yVar.a()) {
            P1.d.a(premierAccessConfirmFragment).L(R.id.action_premierAccessConfirmFragment_to_premierAccessAuthorizeFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(PremierAccessConfirmFragment premierAccessConfirmFragment, String str) {
        String strC;
        m mVar = (m) premierAccessConfirmFragment.j0().F1().e();
        if (mVar == null || (strC = mVar.c()) == null) {
            return G.a;
        }
        p066w8.d dVarG0 = premierAccessConfirmFragment.g0();
        ActionCreate actionCreateP = premierAccessConfirmFragment.f0().P();
        C1802o3 c1802o3F0 = premierAccessConfirmFragment.f0();
        C1346t.c(str);
        p066w8.d.c(dVarG0, new ActionCreate[]{actionCreateP, c1802o3F0.f0(strC, str)}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    public final C1802o3 f0() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d g0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U i0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore j0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            p066w8.d.c(g0(), new ActionCreate[]{f0().a0()}, null, null, 6, null);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        p066w8.d.c(g0(), new ActionCreate[]{f0().a0()}, null, null, 6, null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = d6.D(LayoutInflater.from(getContext()));
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        return viewDataBindingD.o();
    }

    public void onDestroy() {
        Z0();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        Z0();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (this.isTimedOut) {
            return;
        }
        V0();
    }

    public void onSaveInstanceState(Bundle outState) {
        C1346t.f(outState, "outState");
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(outState);
        outState.putLong("key_premier_access_start_time", this.startTimeMillis);
        outState.putBoolean("key_is_timed_out", this.isTimedOut);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        o0(savedInstanceState);
        d6 d6Var = this.binding;
        d6 d6Var2 = null;
        if (d6Var == null) {
            C1346t.w("binding");
            d6Var = null;
        }
        OlcToolbar toolbar = d6Var.L;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new jp.tokyodisneyresort.portalapp.utils.Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.G
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConfirmFragment.q0(this.a);
            }
        });
        d6 d6Var3 = this.binding;
        if (d6Var3 == null) {
            C1346t.w("binding");
            d6Var3 = null;
        }
        TextView nextStepText = d6Var3.C;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b(nextStepText, this));
        d6 d6Var4 = this.binding;
        if (d6Var4 == null) {
            C1346t.w("binding");
            d6Var4 = null;
        }
        View viewFindViewById = d6Var4.y.findViewById(R.id.credit_add);
        C1346t.e(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new c(viewFindViewById, this));
        d6 d6Var5 = this.binding;
        if (d6Var5 == null) {
            C1346t.w("binding");
            d6Var5 = null;
        }
        View viewFindViewById2 = d6Var5.y.findViewById(R.id.credit_edit);
        C1346t.e(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new d(viewFindViewById2, this));
        m mVar = (m) j0().F1().e();
        if (mVar != null) {
            d6 d6Var6 = this.binding;
            if (d6Var6 == null) {
                C1346t.w("binding");
                d6Var6 = null;
            }
            View viewFindViewById3 = d6Var6.G.findViewById(R.id.price_value);
            C1346t.e(viewFindViewById3, "findViewById(...)");
            d1.j((TextView) viewFindViewById3, getString(R.string.label_premier_access_unit_yen, new Object[]{Integer.valueOf(mVar.e())}));
        }
        m mVar2 = (m) j0().F1().e();
        if (mVar2 != null) {
            d6 d6Var7 = this.binding;
            if (d6Var7 == null) {
                C1346t.w("binding");
            } else {
                d6Var2 = d6Var7;
            }
            d6Var2.M.setPremierAccessConfirmData(w.a(mVar2, j0().c().e()));
        }
        LiveData<h8.d> liveDataE = j0().e();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ia.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.I0(this.a, (d) obj);
            }
        });
        LiveData<List<n>> liveDataX1 = j0().x1();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX1, viewLifecycleOwner2, new l() { // from class: ia.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.r0(this.a, (List) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataV1 = j0().v1();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataV1, viewLifecycleOwner3, new l() { // from class: ia.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.s0(this.a, (CreditCardResponse) obj);
            }
        });
        LiveData<G7.c> liveDataW1 = j0().w1();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW1, viewLifecycleOwner4, new l() { // from class: ia.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.u0(this.a, (c) obj);
            }
        });
        G0<Integer> g0H1 = j0().H1();
        androidx.lifecycle.m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.B(g0H1, viewLifecycleOwner5, new l() { // from class: ia.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.v0(this.a, (Integer) obj);
            }
        });
        G0<y> g0Z1 = j0().z1();
        androidx.lifecycle.m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(g0Z1, viewLifecycleOwner6, new l() { // from class: ia.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.x0(this.a, (y) obj);
            }
        });
        G0<String> g0S1 = j0().s1();
        androidx.lifecycle.m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(g0S1, viewLifecycleOwner7, new l() { // from class: ia.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.y0(this.a, (String) obj);
            }
        });
        G0<String> g0R1 = j0().r1();
        androidx.lifecycle.m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(g0R1, viewLifecycleOwner8, new l() { // from class: ia.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.A0(this.a, (String) obj);
            }
        });
        LiveData<B8.b> liveDataA = j0().a();
        androidx.lifecycle.m viewLifecycleOwner9 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner9, new l() { // from class: ia.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.B0(this.a, (b) obj);
            }
        });
        i0().w1("DisneyPremierAccess_Confirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.S1);
    }
}
