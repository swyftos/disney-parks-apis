package jp.tokyodisneyresort.portalapp.ui.photo.list;

import L8.Y;
import S9.PhotoItem;
import U7.C1938o;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1741h3;
import p079za.G;
import p079za.k;
import p079za.l;
import w7.U;
import x7.T5;

/* JADX INFO: compiled from: PaymentMethodsChangeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010L\u001a\u0004\u0018\u00010H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PaymentMethodsChangeFragment;", "Le7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/T5;", "b", "Lx7/T5;", "K", "()Lx7/T5;", "e0", "(Lx7/T5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "L", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "P", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "O", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "M", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "g", "Lza/k;", "J", "()Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "args", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "h", "N", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "initialPaymentMethod", "i", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PaymentMethodsChangeFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k args = l.a(new Ka.a() { // from class: S9.z
        @Override // Ka.a
        public final Object invoke() {
            return PaymentMethodsChangeFragment.H(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final k initialPaymentMethod = l.a(new Ka.a() { // from class: S9.A
        @Override // Ka.a
        public final Object invoke() {
            return PaymentMethodsChangeFragment.Q(this.a);
        }
    });

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(PaymentMethodsChangeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PaymentMethodsChangeFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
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

        public c(View view, PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            this.a = view;
            this.b = paymentMethodsChangeFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PhotoPaymentMethodEnum checkedPaymentMethod;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) this.b.P().c3().e();
            String strAn = photoOrderRegistResponse != null ? photoOrderRegistResponse.an() : null;
            O7.U u = (O7.U) this.b.P().a3().e();
            if (u == null) {
                return;
            }
            Integer num = (Integer) this.b.P().F2().e();
            int iIntValue = num != null ? num.intValue() : 0;
            List<PhotoItem> list = (List) this.b.P().v3().e();
            if (list == null || (checkedPaymentMethod = this.b.K().x.getCheckedPaymentMethod()) == null) {
                return;
            }
            p066w8.d.c(this.b.L(), new ActionCreate[]{this.b.O().W(strAn, u, iIntValue, list, checkedPaymentMethod), this.b.O().g0(checkedPaymentMethod)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentMethodsChangeFragmentArgs H(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        PaymentMethodsChangeFragmentArgs.Companion companion = PaymentMethodsChangeFragmentArgs.INSTANCE;
        Bundle arguments = paymentMethodsChangeFragment.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final PaymentMethodsChangeFragmentArgs J() {
        return (PaymentMethodsChangeFragmentArgs) this.args.getValue();
    }

    private final PhotoPaymentMethodEnum N() {
        return (PhotoPaymentMethodEnum) this.initialPaymentMethod.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPaymentMethodEnum Q(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        PhotoPaymentMethodEnum paymentMethod = paymentMethodsChangeFragment.J().getPaymentMethod();
        if (paymentMethod instanceof PhotoPaymentMethodEnum) {
            return paymentMethod;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(PaymentMethodsChangeFragment paymentMethodsChangeFragment, CreditCardResponse creditInfo) {
        C1346t.f(creditInfo, "creditInfo");
        paymentMethodsChangeFragment.K().x.setCreditCardInfo(creditInfo);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(PaymentMethodsChangeFragment paymentMethodsChangeFragment, PhotoPaymentConvenienceStore it) {
        C1346t.f(it, "it");
        if (paymentMethodsChangeFragment.P().a3().e() == O7.U.b) {
            paymentMethodsChangeFragment.K().x.setConvenienceStore(it);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PaymentMethodsChangeFragment paymentMethodsChangeFragment, boolean z) {
        if (z) {
            p066w8.d.c(paymentMethodsChangeFragment.L(), new ActionCreate[]{paymentMethodsChangeFragment.O().I(false)}, null, null, 6, null);
            if (!paymentMethodsChangeFragment.J().getFromOrderFixing() || paymentMethodsChangeFragment.N() == paymentMethodsChangeFragment.K().x.getCheckedPaymentMethod()) {
                P1.d.a(paymentMethodsChangeFragment).R();
            } else {
                P1.d.a(paymentMethodsChangeFragment).L(R.id.action_paymentMethodsChangeFragment_to_orderFixingFragment);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(final PaymentMethodsChangeFragment paymentMethodsChangeFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.q0(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null)).N(paymentMethodsChangeFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: S9.q
                @Override // Ka.a
                public final Object invoke() {
                    return PaymentMethodsChangeFragment.Y(this.a, it);
                }
            };
            Context contextRequireContext2 = paymentMethodsChangeFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: S9.r
                @Override // Ka.a
                public final Object invoke() {
                    return PaymentMethodsChangeFragment.Z();
                }
            }, aVar, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(PaymentMethodsChangeFragment paymentMethodsChangeFragment, B8.b bVar) {
        p066w8.d dVarL = paymentMethodsChangeFragment.L();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarL, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(PaymentMethodsChangeFragment paymentMethodsChangeFragment, O7.U it) {
        C1346t.f(it, "it");
        paymentMethodsChangeFragment.K().x.setPhotoCategory(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        paymentMethodsChangeFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        P1.d.a(paymentMethodsChangeFragment).M(R.id.action_paymentMethodsChangeFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, true, false, 5, null).c());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PaymentMethodsChangeFragment paymentMethodsChangeFragment, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum paymentMethod) {
        C1346t.f(paymentMethod, "paymentMethod");
        paymentMethodsChangeFragment.K().w.setEnabled(true);
        CreditCardResponse creditCardResponse = (CreditCardResponse) paymentMethodsChangeFragment.P().K2().e();
        boolean z = creditCardResponse != null && C1938o.a(creditCardResponse);
        boolean z2 = paymentMethodsChangeFragment.P().s3().e() != null;
        if (paymentMethod == PhotoPaymentMethodEnum.c && !z) {
            paymentOptionsRadioGroupView.h();
            CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
            Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            paymentMethodsChangeFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        } else if (paymentMethod == PhotoPaymentMethodEnum.g && !z2) {
            paymentOptionsRadioGroupView.h();
            P1.d.a(paymentMethodsChangeFragment).M(R.id.action_paymentMethodsChangeFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, true, false, 5, null).c());
        }
        return G.a;
    }

    public final T5 K() {
        T5 t5 = this.binding;
        if (t5 != null) {
            return t5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d L() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U M() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 O() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore P() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void e0(T5 t5) {
        C1346t.f(t5, "<set-?>");
        this.binding = t5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<O7.U> liveDataA3 = P().a3();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA3, viewLifecycleOwner, new Ka.l() { // from class: S9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.a0(this.a, (O7.U) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = P().K2();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK2, viewLifecycleOwner2, new Ka.l() { // from class: S9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.R(this.a, (CreditCardResponse) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = P().s3();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS3, viewLifecycleOwner3, new Ka.l() { // from class: S9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.S(this.a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(P().c3());
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner4, new Ka.l() { // from class: S9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.V(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = P().a();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner5, new Ka.l() { // from class: S9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.X(this.a, (B8.b) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                p066w8.d.c(L(), new ActionCreate[]{O().S()}, null, null, 6, null);
                if (C1346t.a(data != null ? Boolean.valueOf(data.getBooleanExtra("key_result_credit_card_info_exists", false)) : null, Boolean.TRUE)) {
                    K().x.f(PhotoPaymentMethodEnum.c, false);
                    return;
                }
                if (P().u3().e() != PhotoPaymentMethodEnum.c) {
                    K().x.h();
                    K().w.setEnabled(false);
                    return;
                } else {
                    p066w8.d.c(L(), new ActionCreate[]{O().B()}, null, null, 6, null);
                    K().x.h();
                    K().w.setEnabled(false);
                    return;
                }
            }
            CreditCardResponse creditCardResponse = (CreditCardResponse) P().K2().e();
            if (creditCardResponse == null || !C1938o.a(creditCardResponse)) {
                K().x.h();
                K().w.setEnabled(false);
                return;
            }
            CreditCardResponse creditCardResponse2 = (CreditCardResponse) P().K2().e();
            if (creditCardResponse2 == null || !C1938o.a(creditCardResponse2)) {
                return;
            }
            PaymentOptionsRadioGroupView.g(K().x, PhotoPaymentMethodEnum.c, false, 2, null);
            K().w.setEnabled(true);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        e0((T5) f.e(inflater, R.layout.fragment_payment_methods_change, container, false));
        M().w1("Onlinephoto_Change_Payment");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.s1);
        return K().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = K().z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        final PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = K().x;
        PaymentOptionsRadioGroupView.g(paymentOptionsRadioGroupView, N(), false, 2, null);
        paymentOptionsRadioGroupView.setOnClickCardChange(new Ka.a() { // from class: S9.p
            @Override // Ka.a
            public final Object invoke() {
                return PaymentMethodsChangeFragment.b0(this.a);
            }
        });
        paymentOptionsRadioGroupView.setOnClickConvenienceStoreChange(new Ka.a() { // from class: S9.s
            @Override // Ka.a
            public final Object invoke() {
                return PaymentMethodsChangeFragment.c0(this.a);
            }
        });
        paymentOptionsRadioGroupView.setOnSelectPaymentMethod(new Ka.l() { // from class: S9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.d0(this.a, paymentOptionsRadioGroupView, (PhotoPaymentMethodEnum) obj);
            }
        });
        TextView textView = K().w;
        textView.setEnabled(N() != null);
        C1346t.c(textView);
        textView.setOnClickListener(new c(textView, this));
    }
}
