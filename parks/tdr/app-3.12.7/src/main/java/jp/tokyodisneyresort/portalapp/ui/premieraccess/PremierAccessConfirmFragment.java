package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import A8.b;
import D7.GetCreditCardEmailResponse;
import D7.PremierAccessAuthorizeResponseV4;
import D7.PremierAccessEntertainmentOfferResponse;
import K8.Z;
import Ka.l;
import Ka.p;
import L7.PremierAccessCardParamV2;
import Tb.h;
import X8.ShowDialogEvent;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.disney.id.android.Guest;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import p088g8.PremierAccessEntertainment;
import p088g8.PremierAccessOffer;
import p088g8.PremierAccessTicket;
import p088g8.d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4911b6;
import p283v8.ActionCreate;
import p283v8.v;
import p285va.C5357c;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5735o;
import p311xa.C5742s;
import p311xa.H;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.w;

/* JADX INFO: compiled from: PremierAccessConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J'\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\tJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020#2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\tR\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R(\u0010A\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u0010\u0004\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00070f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006l"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessConfirmFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "o0", "(Landroid/os/Bundle;)V", "V0", "Z0", "m0", "Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "h0", "()Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "", "mail", "K0", "(Ljava/lang/String;)V", "a1", "Q0", "Y0", "httpAccept", "httpUserAgent", "emailAddress", "J0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "I0", "T0", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "outState", "onSaveInstanceState", "Lt7/b6;", "b", "Lt7/b6;", "binding", "Lv8/d;", "c", "Lv8/d;", "g0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "l0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "e", "Lw8/O3;", "f0", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "i0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "LTb/h;", "g", "LTb/h;", "timerSubscription", "", "h", "J", "startTimeMillis", "", "i", "Z", "isTimedOut", "Lkotlin/Function0;", "j", "LKa/a;", "onBackHandler", "k", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessConfirmFragment extends p008a7.b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4911b6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isTimedOut;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.o
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessConfirmFragment.p0(this.f34240a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessConfirmFragment f46116b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46117a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f46118b;

            public a(View view, b bVar) {
                this.f46117a = view;
                this.f46118b = bVar;
            }

            public final void a(Long l10) {
                this.f46117a.setOnClickListener(this.f46118b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.f46115a = view;
            this.f46116b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46115a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46115a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46115a, this)));
            CreditCardResponse creditCardResponseE = this.f46116b.l0().v1().e();
            if (!(creditCardResponseE != null ? C5735o.b(creditCardResponseE) : false)) {
                this.f46116b.Q0();
                return;
            }
            if ((this.f46116b.h0().getText().length() == 0) || this.f46116b.h0().getText().length() >= 255) {
                this.f46116b.T0();
                return;
            }
            this.f46116b.Z0();
            PremierAccessCardParamV2 premierAccessCardParamV2E = this.f46116b.l0().C1().e();
            if (premierAccessCardParamV2E != null) {
                this.f46116b.J0(premierAccessCardParamV2E.getHttpAccept(), premierAccessCardParamV2E.getHttpUserAgent(), this.f46116b.h0().getText());
                return;
            }
            Context contextRequireContext = this.f46116b.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            new C5357c(contextRequireContext).c(this.f46116b.new e());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessConfirmFragment f46120b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46121a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46122b;

            public a(View view, c cVar) {
                this.f46121a = view;
                this.f46122b = cVar;
            }

            public final void a(Long l10) {
                this.f46121a.setOnClickListener(this.f46122b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.f46119a = view;
            this.f46120b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46119a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46119a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46119a, this)));
            this.f46120b.Y0();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessConfirmFragment f46124b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46125a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46126b;

            public a(View view, d dVar) {
                this.f46125a = view;
                this.f46126b = dVar;
            }

            public final void a(Long l10) {
                this.f46125a.setOnClickListener(this.f46126b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, PremierAccessConfirmFragment premierAccessConfirmFragment) {
            this.f46123a = view;
            this.f46124b = premierAccessConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46123a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46123a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46123a, this)));
            this.f46124b.Y0();
        }
    }

    /* JADX INFO: compiled from: PremierAccessConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements p<String, String, G> {
        e() {
        }

        public final void a(String userAgent, String accept) {
            C4448t.f(userAgent, "userAgent");
            C4448t.f(accept, "accept");
            p283v8.d.c(PremierAccessConfirmFragment.this.g0(), new ActionCreate[]{PremierAccessConfirmFragment.this.f0().u0(userAgent, accept)}, null, null, 6, null);
            PremierAccessConfirmFragment premierAccessConfirmFragment = PremierAccessConfirmFragment.this;
            premierAccessConfirmFragment.J0(accept, userAgent, premierAccessConfirmFragment.h0().getText());
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ G invoke(String str, String str2) {
            a(str, str2);
            return G.f62060a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(final PremierAccessConfirmFragment premierAccessConfirmFragment, final A8.b actionError) {
        C4448t.f(actionError, "actionError");
        if (C4448t.a(actionError.getErrorTag(), "error_tag_credit_card_email")) {
            Context contextRequireContext = premierAccessConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            Throwable error = actionError.getError();
            Context contextRequireContext2 = premierAccessConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.A(contextRequireContext, C5742s.h(error, contextRequireContext2, false, null, 6, null), null, new Ka.a() { // from class: ha.t
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.B0(this.f34255a);
                }
            }, 4, null);
        } else if (C5742s.v0(actionError.getError())) {
            Context contextRequireContext3 = premierAccessConfirmFragment.requireContext();
            C4448t.e(contextRequireContext3, "requireContext(...)");
            Throwable error2 = actionError.getError();
            Context contextRequireContext4 = premierAccessConfirmFragment.requireContext();
            C4448t.e(contextRequireContext4, "requireContext(...)");
            M.H(contextRequireContext3, null, C5742s.h(error2, contextRequireContext4, false, null, 6, null), null, 8, null);
        } else if (C5742s.B0(actionError.getError())) {
            W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: ha.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.C0(actionError, premierAccessConfirmFragment, (Z.a) obj);
                }
            }), "OlcBlurDialogFragment"));
        } else if (C5742s.w0(actionError.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: ha.v
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.D0(actionError, premierAccessConfirmFragment, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.w
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessConfirmFragment.E0(zB, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        } else {
            Ka.a aVar = new Ka.a() { // from class: ha.x
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.F0(this.f34269a, actionError);
                }
            };
            String string = premierAccessConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            Context contextRequireContext5 = premierAccessConfirmFragment.requireContext();
            C4448t.e(contextRequireContext5, "requireContext(...)");
            M.s(contextRequireContext5, actionError.getError(), new Ka.a() { // from class: ha.y
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessConfirmFragment.G0();
                }
            }, aVar, N.DIALOG, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(PremierAccessConfirmFragment premierAccessConfirmFragment) {
        premierAccessConfirmFragment.I0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(A8.b bVar, PremierAccessConfirmFragment premierAccessConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.e(false);
        build.d(false);
        String string = premierAccessConfirmFragment.getString(R$string.label_close);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(A8.b bVar, PremierAccessConfirmFragment premierAccessConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessConfirmFragment.getString(R$string.label_premier_access_reselect_begin);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).L(R$id.action_premierAccessConfirmFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(PremierAccessConfirmFragment premierAccessConfirmFragment, A8.b bVar) {
        p283v8.d dVarG0 = premierAccessConfirmFragment.g0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarG0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PremierAccessConfirmFragment premierAccessConfirmFragment, p088g8.d it) {
        C4448t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = premierAccessConfirmFragment.l0().c().e();
        if (bVarE == null) {
            return G.f62060a;
        }
        AbstractC4911b6 abstractC4911b6 = premierAccessConfirmFragment.binding;
        AbstractC4911b6 abstractC4911b7 = null;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        abstractC4911b6.f53201w.K(it.getFacility().Hh(), it.getFacility().getParkType(), bVarE.getSelectedIconRes());
        AbstractC4911b6 abstractC4911b8 = premierAccessConfirmFragment.binding;
        if (abstractC4911b8 == null) {
            C4448t.w("binding");
            abstractC4911b8 = null;
        }
        abstractC4911b8.f53202x.setText(it.getFacility().getName());
        AbstractC4911b6 abstractC4911b9 = premierAccessConfirmFragment.binding;
        if (abstractC4911b9 == null) {
            C4448t.w("binding");
            abstractC4911b9 = null;
        }
        abstractC4911b9.f53196I.scrollTo(0, 0);
        Date dateE = premierAccessConfirmFragment.l0().K1().e();
        PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponseE = premierAccessConfirmFragment.l0().D1().e();
        String premierAccessAreaName = premierAccessEntertainmentOfferResponseE != null ? premierAccessEntertainmentOfferResponseE.getPremierAccessAreaName() : null;
        PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponseE2 = premierAccessConfirmFragment.l0().D1().e();
        String premierAccessAreaAllImageUrl = premierAccessEntertainmentOfferResponseE2 != null ? premierAccessEntertainmentOfferResponseE2.getPremierAccessAreaAllImageUrl() : null;
        PremierAccessConfirmUseTimeAndTicketView.ShowArea showArea = ((premierAccessAreaName != null || (premierAccessAreaAllImageUrl != null && premierAccessAreaAllImageUrl.length() > 0)) ? premierAccessConfirmFragment : null) != null ? new PremierAccessConfirmUseTimeAndTicketView.ShowArea(premierAccessAreaName, premierAccessAreaAllImageUrl) : null;
        AbstractC4911b6 abstractC4911b10 = premierAccessConfirmFragment.binding;
        if (abstractC4911b10 == null) {
            C4448t.w("binding");
        } else {
            abstractC4911b7 = abstractC4911b10;
        }
        abstractC4911b7.f53200M.setShowData(new PremierAccessConfirmUseTimeAndTicketView.ShowData(it.E4(), it.B4(), showArea, dateE, bVarE));
        return G.f62060a;
    }

    private final void I0() {
        g0().b(new ActionCreate[]{f0().a0()}, v.FULL_SCREEN, "error_tag_credit_card_email");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(String httpAccept, String httpUserAgent, String emailAddress) {
        PremierAccessOffer premierAccessOfferE = l0().F1().e();
        String offerId = premierAccessOfferE != null ? premierAccessOfferE.getOfferId() : null;
        if (offerId != null) {
            p283v8.d.c(g0(), new ActionCreate[]{f0().b0(offerId, httpAccept, httpUserAgent, emailAddress)}, v.FULL_SCREEN, null, 4, null);
        }
    }

    private final void K0(String mail) {
        final ClearEditTextView clearEditTextViewH0 = h0();
        clearEditTextViewH0.setText(mail);
        clearEditTextViewH0.setFocusChange(new l() { // from class: ha.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.L0(this.f34140a, clearEditTextViewH0, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextViewH0.setEditTextStateChanged(new l() { // from class: ha.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.N0(this.f34144a, (EditText) obj);
            }
        });
        clearEditTextViewH0.setEditorAction(new l() { // from class: ha.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.P0(clearEditTextViewH0, ((Integer) obj).intValue());
            }
        });
        AbstractC4911b6 abstractC4911b6 = this.binding;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        View viewFindViewById = abstractC4911b6.f53203y.findViewById(R$id.email_address_title);
        C4448t.e(viewFindViewById, "findViewById(...)");
        f1.d((TextView) viewFindViewById, mail.length() > 0 ? R$color.f37726b4 : R$color.f37729g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(PremierAccessConfirmFragment premierAccessConfirmFragment, ClearEditTextView clearEditTextView, boolean z10) {
        AbstractC4911b6 abstractC4911b6 = premierAccessConfirmFragment.binding;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        View viewFindViewById = abstractC4911b6.f53203y.findViewById(R$id.email_address_title);
        C4448t.e(viewFindViewById, "findViewById(...)");
        f1.d((TextView) viewFindViewById, (z10 || clearEditTextView.getText().length() > 0) ? R$color.f37726b4 : R$color.f37729g3);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(PremierAccessConfirmFragment premierAccessConfirmFragment, EditText it) {
        C4448t.f(it, "it");
        premierAccessConfirmFragment.a1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(ClearEditTextView clearEditTextView, int i10) {
        if (i10 == 6) {
            clearEditTextView.clearFocus();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        Z zB = Z.INSTANCE.b(new l() { // from class: ha.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.R0(this.f34133a, (Z.a) obj);
            }
        });
        zB.p(new l() { // from class: ha.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.S0(this.f34137a, (String) obj);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(PremierAccessConfirmFragment premierAccessConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(premierAccessConfirmFragment.getString(R$string.label_no_card_holder_dialog_message));
        build.c(true);
        build.d(true);
        String string = premierAccessConfirmFragment.getString(R$string.label_no_card_holder_dialog_button_message);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(PremierAccessConfirmFragment premierAccessConfirmFragment, String it) {
        C4448t.f(it, "it");
        premierAccessConfirmFragment.Y0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0() {
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: ha.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.U0(this.f34131a, (Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(PremierAccessConfirmFragment premierAccessConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(premierAccessConfirmFragment.getString(R$string.label_mail_entry_error));
        build.e(false);
        build.d(false);
        String string = premierAccessConfirmFragment.getString(R$string.label_close);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    private final void V0() {
        Z0();
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(15L)) - System.currentTimeMillis();
        if (millis <= 0) {
            m0();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final l lVar = new l() { // from class: ha.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.W0(this.f34276a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: ha.G
            @Override // Xb.b
            public final void a(Object obj) {
                PremierAccessConfirmFragment.X0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(PremierAccessConfirmFragment premierAccessConfirmFragment, Long l10) {
        premierAccessConfirmFragment.m0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0() {
        h hVar = this.timerSubscription;
        if (hVar != null) {
            hVar.d();
        }
        this.timerSubscription = null;
        p283v8.d.c(g0(), new ActionCreate[]{f0().U()}, null, null, 6, null);
    }

    private final void a1() {
        AbstractC4911b6 abstractC4911b6 = this.binding;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        TextView textView = abstractC4911b6.f53190C;
        CreditCardResponse creditCardResponseE = l0().v1().e();
        boolean z10 = false;
        if (creditCardResponseE != null ? C5735o.a(creditCardResponseE) : false) {
            Integer numE = l0().H1().e();
            int i10 = R$id.premierAccessConfirmFragment;
            if (numE == null || numE.intValue() != i10) {
                if (h0().getText().length() > 0) {
                    z10 = true;
                }
            }
        }
        textView.setEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClearEditTextView h0() {
        AbstractC4911b6 abstractC4911b6 = this.binding;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        View viewFindViewById = abstractC4911b6.f53203y.findViewById(R$id.email_address_edit);
        C4448t.e(viewFindViewById, "findViewById(...)");
        return (ClearEditTextView) viewFindViewById;
    }

    private final void m0() {
        if (this.isTimedOut) {
            return;
        }
        this.isTimedOut = true;
        p283v8.d.c(g0(), new ActionCreate[]{f0().j0(R$id.premierAccessConfirmFragment)}, null, null, 6, null);
        String string = getString(R$string.label_snack_bar_title_error);
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_premier_access_confirm_timeout_error);
        C4448t.e(string2, "getString(...)");
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, string2, new Ka.a() { // from class: ha.s
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConfirmFragment.n0();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.f62060a;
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
        O1.d.a(premierAccessConfirmFragment).U(premierAccessConfirmFragment.l0().e().e() instanceof PremierAccessEntertainment ? R$id.premierAccessSelectAreaFragment : R$id.premierAccessTimeSelectFragment, false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PremierAccessConfirmFragment premierAccessConfirmFragment) {
        premierAccessConfirmFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PremierAccessConfirmFragment premierAccessConfirmFragment, List list) {
        AbstractC4911b6 abstractC4911b6 = null;
        if (premierAccessConfirmFragment.l0().e().e() instanceof PremierAccessEntertainment) {
            PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponseE = premierAccessConfirmFragment.l0().D1().e();
            if (premierAccessEntertainmentOfferResponseE != null) {
                AbstractC4911b6 abstractC4911b7 = premierAccessConfirmFragment.binding;
                if (abstractC4911b7 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4911b6 = abstractC4911b7;
                }
                abstractC4911b6.f53200M.K(list, premierAccessEntertainmentOfferResponseE);
            }
        } else {
            AbstractC4911b6 abstractC4911b8 = premierAccessConfirmFragment.binding;
            if (abstractC4911b8 == null) {
                C4448t.w("binding");
            } else {
                abstractC4911b6 = abstractC4911b8;
            }
            abstractC4911b6.f53200M.setSelectedTickets(list);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(PremierAccessConfirmFragment premierAccessConfirmFragment, CreditCardResponse it) {
        C4448t.f(it, "it");
        AbstractC4911b6 abstractC4911b6 = premierAccessConfirmFragment.binding;
        AbstractC4911b6 abstractC4911b7 = null;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        View viewFindViewById = abstractC4911b6.f53203y.findViewById(R$id.credit_info_group);
        C4448t.e(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(C5735o.a(it) ? 0 : 8);
        AbstractC4911b6 abstractC4911b8 = premierAccessConfirmFragment.binding;
        if (abstractC4911b8 == null) {
            C4448t.w("binding");
            abstractC4911b8 = null;
        }
        View viewFindViewById2 = abstractC4911b8.f53203y.findViewById(R$id.credit_add);
        C4448t.e(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setVisibility(C5735o.a(it) ? 8 : 0);
        if (C5735o.a(it)) {
            AbstractC4911b6 abstractC4911b9 = premierAccessConfirmFragment.binding;
            if (abstractC4911b9 == null) {
                C4448t.w("binding");
            } else {
                abstractC4911b7 = abstractC4911b9;
            }
            ((TextView) abstractC4911b7.f53203y.findViewById(R$id.credit_number)).setText(it.Gn());
            premierAccessConfirmFragment.I0();
        }
        premierAccessConfirmFragment.a1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(PremierAccessConfirmFragment premierAccessConfirmFragment, GetCreditCardEmailResponse it) {
        C4448t.f(it, "it");
        String emailAddress = it.getEmailAddress();
        if (emailAddress == null) {
            emailAddress = "";
        }
        premierAccessConfirmFragment.K0(emailAddress);
        premierAccessConfirmFragment.a1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(PremierAccessConfirmFragment premierAccessConfirmFragment, Integer num) {
        premierAccessConfirmFragment.a1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(PremierAccessConfirmFragment premierAccessConfirmFragment, PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4) {
        if (premierAccessAuthorizeResponseV4.getActive3dSecure()) {
            O1.d.a(premierAccessConfirmFragment).L(R$id.action_premierAccessConfirmFragment_to_premierAccessAuthorizeFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(PremierAccessConfirmFragment premierAccessConfirmFragment, String str) {
        String offerId;
        PremierAccessOffer premierAccessOfferE = premierAccessConfirmFragment.l0().F1().e();
        if (premierAccessOfferE == null || (offerId = premierAccessOfferE.getOfferId()) == null) {
            return G.f62060a;
        }
        p283v8.d dVarG0 = premierAccessConfirmFragment.g0();
        ActionCreate actionCreateO = premierAccessConfirmFragment.f0().O();
        O3 o3F0 = premierAccessConfirmFragment.f0();
        C4448t.c(str);
        p283v8.d.c(dVarG0, new ActionCreate[]{actionCreateO, o3F0.e0(offerId, str)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(PremierAccessConfirmFragment premierAccessConfirmFragment, String str) {
        p283v8.d.c(premierAccessConfirmFragment.g0(), new ActionCreate[]{premierAccessConfirmFragment.f0().N()}, null, null, 6, null);
        Context contextRequireContext = premierAccessConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        C4448t.c(str);
        M.H(contextRequireContext, null, str, null, 8, null);
        return G.f62060a;
    }

    public final O3 f0() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d g0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U i0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore l0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            p283v8.d.c(g0(), new ActionCreate[]{f0().Z()}, null, null, 6, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p283v8.d.c(g0(), new ActionCreate[]{f0().Z()}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4911b6 abstractC4911b6D = AbstractC4911b6.D(LayoutInflater.from(getContext()));
        this.binding = abstractC4911b6D;
        if (abstractC4911b6D == null) {
            C4448t.w("binding");
            abstractC4911b6D = null;
        }
        return abstractC4911b6D.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Z0();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Z0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isTimedOut) {
            return;
        }
        V0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        C4448t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putLong("key_premier_access_start_time", this.startTimeMillis);
        outState.putBoolean("key_is_timed_out", this.isTimedOut);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o0(savedInstanceState);
        AbstractC4911b6 abstractC4911b6 = this.binding;
        if (abstractC4911b6 == null) {
            C4448t.w("binding");
            abstractC4911b6 = null;
        }
        OlcToolbar toolbar = abstractC4911b6.f53199L;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.H
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessConfirmFragment.q0(this.f34151a);
            }
        });
        AbstractC4911b6 abstractC4911b7 = this.binding;
        if (abstractC4911b7 == null) {
            C4448t.w("binding");
            abstractC4911b7 = null;
        }
        TextView nextStepText = abstractC4911b7.f53190C;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b(nextStepText, this));
        AbstractC4911b6 abstractC4911b8 = this.binding;
        if (abstractC4911b8 == null) {
            C4448t.w("binding");
            abstractC4911b8 = null;
        }
        View viewFindViewById = abstractC4911b8.f53203y.findViewById(R$id.credit_add);
        C4448t.e(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new c(viewFindViewById, this));
        AbstractC4911b6 abstractC4911b9 = this.binding;
        if (abstractC4911b9 == null) {
            C4448t.w("binding");
            abstractC4911b9 = null;
        }
        View viewFindViewById2 = abstractC4911b9.f53203y.findViewById(R$id.credit_edit);
        C4448t.e(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new d(viewFindViewById2, this));
        PremierAccessOffer premierAccessOfferE = l0().F1().e();
        if (premierAccessOfferE != null) {
            AbstractC4911b6 abstractC4911b10 = this.binding;
            if (abstractC4911b10 == null) {
                C4448t.w("binding");
                abstractC4911b10 = null;
            }
            View viewFindViewById3 = abstractC4911b10.f53194G.findViewById(R$id.price_value);
            C4448t.e(viewFindViewById3, "findViewById(...)");
            f1.j((TextView) viewFindViewById3, getString(R$string.label_premier_access_unit_yen, Integer.valueOf(premierAccessOfferE.getTotalPrice())));
        }
        PremierAccessOffer premierAccessOfferE2 = l0().F1().e();
        if (premierAccessOfferE2 != null) {
            AbstractC4911b6 abstractC4911b11 = this.binding;
            if (abstractC4911b11 == null) {
                C4448t.w("binding");
                abstractC4911b11 = null;
            }
            abstractC4911b11.f53200M.setPremierAccessConfirmData(w.a(premierAccessOfferE2, l0().c().e()));
        }
        LiveData<p088g8.d> liveDataE = l0().e();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner, new l() { // from class: ha.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.H0(this.f34154a, (d) obj);
            }
        });
        LiveData<List<PremierAccessTicket>> liveDataX1 = l0().x1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataX1, viewLifecycleOwner2, new l() { // from class: ha.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.s0(this.f34156a, (List) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataV1 = l0().v1();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataV1, viewLifecycleOwner3, new l() { // from class: ha.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.t0(this.f34158a, (CreditCardResponse) obj);
            }
        });
        LiveData<GetCreditCardEmailResponse> liveDataW1 = l0().w1();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataW1, viewLifecycleOwner4, new l() { // from class: ha.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.u0(this.f34161a, (GetCreditCardEmailResponse) obj);
            }
        });
        I0<Integer> i0H1 = l0().H1();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.B(i0H1, viewLifecycleOwner5, new l() { // from class: ha.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.w0(this.f34166a, (Integer) obj);
            }
        });
        I0<PremierAccessAuthorizeResponseV4> i0Z1 = l0().z1();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(i0Z1, viewLifecycleOwner6, new l() { // from class: ha.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.x0(this.f34169a, (PremierAccessAuthorizeResponseV4) obj);
            }
        });
        I0<String> i0S1 = l0().s1();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(i0S1, viewLifecycleOwner7, new l() { // from class: ha.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.y0(this.f34243a, (String) obj);
            }
        });
        I0<String> i0R1 = l0().r1();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(i0R1, viewLifecycleOwner8, new l() { // from class: ha.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.z0(this.f34246a, (String) obj);
            }
        });
        LiveData<A8.b> liveDataA = l0().a();
        InterfaceC2340m viewLifecycleOwner9 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner9, new l() { // from class: ha.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessConfirmFragment.A0(this.f34249a, (b) obj);
            }
        });
        U.x1(i0(), "DisneyPremierAccess_Confirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_PRE_CONFIRM);
    }
}
