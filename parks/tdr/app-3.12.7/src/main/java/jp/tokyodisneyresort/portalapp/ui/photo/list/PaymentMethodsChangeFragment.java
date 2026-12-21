package jp.tokyodisneyresort.portalapp.ui.photo.list;

import K8.Z;
import R9.PhotoItem;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.disney.id.android.Guest;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.R5;
import p283v8.ActionCreate;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5735o;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PaymentMethodsChangeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010L\u001a\u0004\u0018\u00010H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PaymentMethodsChangeFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/R5;", "b", "Lt7/R5;", "I", "()Lt7/R5;", "e0", "(Lt7/R5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "J", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "N", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "M", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "K", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "g", "Lza/k;", "H", "()Ljp/tokyodisneyresort/portalapp/ui/photo/list/c;", "args", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "h", "L", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "initialPaymentMethod", "i", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentMethodsChangeFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public R5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final k args = l.a(new Ka.a() { // from class: R9.z
        @Override // Ka.a
        public final Object invoke() {
            return PaymentMethodsChangeFragment.G(this.f10931a);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k initialPaymentMethod = l.a(new Ka.a() { // from class: R9.A
        @Override // Ka.a
        public final Object invoke() {
            return PaymentMethodsChangeFragment.O(this.f10736a);
        }
    });

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(PaymentMethodsChangeFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentMethodsChangeFragment f45826b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45827a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f45828b;

            public a(View view, c cVar) {
                this.f45827a = view;
                this.f45828b = cVar;
            }

            public final void a(Long l10) {
                this.f45827a.setOnClickListener(this.f45828b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
            this.f45825a = view;
            this.f45826b = paymentMethodsChangeFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            PhotoPaymentMethodEnum checkedPaymentMethod;
            this.f45825a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45825a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45825a, this)));
            PhotoOrderRegistResponse photoOrderRegistResponseE = this.f45826b.N().c3().e();
            String strGn = photoOrderRegistResponseE != null ? photoOrderRegistResponseE.Gn() : null;
            L7.U uE = this.f45826b.N().a3().e();
            if (uE == null) {
                return;
            }
            Integer numE = this.f45826b.N().F2().e();
            int iIntValue = numE != null ? numE.intValue() : 0;
            List<PhotoItem> listE = this.f45826b.N().v3().e();
            if (listE == null || (checkedPaymentMethod = this.f45826b.I().f52792x.getCheckedPaymentMethod()) == null) {
                return;
            }
            p283v8.d.c(this.f45826b.J(), new ActionCreate[]{this.f45826b.M().X(strGn, uE, iIntValue, listE, checkedPaymentMethod), this.f45826b.M().h0(checkedPaymentMethod)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentMethodsChangeFragmentArgs G(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        PaymentMethodsChangeFragmentArgs.Companion companion = PaymentMethodsChangeFragmentArgs.INSTANCE;
        Bundle arguments = paymentMethodsChangeFragment.getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final PaymentMethodsChangeFragmentArgs H() {
        return (PaymentMethodsChangeFragmentArgs) this.args.getValue();
    }

    private final PhotoPaymentMethodEnum L() {
        return (PhotoPaymentMethodEnum) this.initialPaymentMethod.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPaymentMethodEnum O(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        Serializable paymentMethod = paymentMethodsChangeFragment.H().getPaymentMethod();
        if (paymentMethod instanceof PhotoPaymentMethodEnum) {
            return (PhotoPaymentMethodEnum) paymentMethod;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(PaymentMethodsChangeFragment paymentMethodsChangeFragment, CreditCardResponse creditInfo) {
        C4448t.f(creditInfo, "creditInfo");
        paymentMethodsChangeFragment.I().f52792x.setCreditCardInfo(creditInfo);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(PaymentMethodsChangeFragment paymentMethodsChangeFragment, PhotoPaymentConvenienceStore it) {
        C4448t.f(it, "it");
        if (paymentMethodsChangeFragment.N().a3().e() == L7.U.CD) {
            paymentMethodsChangeFragment.I().f52792x.setConvenienceStore(it);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(PaymentMethodsChangeFragment paymentMethodsChangeFragment, boolean z10) {
        if (z10) {
            p283v8.d.c(paymentMethodsChangeFragment.J(), new ActionCreate[]{paymentMethodsChangeFragment.M().H(false)}, null, null, 6, null);
            if (!paymentMethodsChangeFragment.H().getFromOrderFixing() || paymentMethodsChangeFragment.L() == paymentMethodsChangeFragment.I().f52792x.getCheckedPaymentMethod()) {
                O1.d.a(paymentMethodsChangeFragment).R();
            } else {
                O1.d.a(paymentMethodsChangeFragment).L(R$id.action_paymentMethodsChangeFragment_to_orderFixingFragment);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(final PaymentMethodsChangeFragment paymentMethodsChangeFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.p0(it.getError())) {
            Z.Companion companion = Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null)).L(paymentMethodsChangeFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: R9.q
                @Override // Ka.a
                public final Object invoke() {
                    return PaymentMethodsChangeFragment.W(this.f10909a, it);
                }
            };
            Context contextRequireContext2 = paymentMethodsChangeFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), new Ka.a() { // from class: R9.r
                @Override // Ka.a
                public final Object invoke() {
                    return PaymentMethodsChangeFragment.Y();
                }
            }, aVar, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(PaymentMethodsChangeFragment paymentMethodsChangeFragment, A8.b bVar) {
        p283v8.d dVarJ = paymentMethodsChangeFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PaymentMethodsChangeFragment paymentMethodsChangeFragment, L7.U it) {
        C4448t.f(it, "it");
        paymentMethodsChangeFragment.I().f52792x.setPhotoCategory(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        paymentMethodsChangeFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PaymentMethodsChangeFragment paymentMethodsChangeFragment) {
        O1.d.a(paymentMethodsChangeFragment).M(R$id.action_paymentMethodsChangeFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, true, false, 5, null).c());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PaymentMethodsChangeFragment paymentMethodsChangeFragment, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum paymentMethod) {
        C4448t.f(paymentMethod, "paymentMethod");
        paymentMethodsChangeFragment.I().f52791w.setEnabled(true);
        CreditCardResponse creditCardResponseE = paymentMethodsChangeFragment.N().K2().e();
        boolean z10 = creditCardResponseE != null && C5735o.a(creditCardResponseE);
        boolean z11 = paymentMethodsChangeFragment.N().s3().e() != null;
        if (paymentMethod == PhotoPaymentMethodEnum.CARD && !z10) {
            paymentOptionsRadioGroupView.h();
            CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
            Context contextRequireContext = paymentMethodsChangeFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            paymentMethodsChangeFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        } else if (paymentMethod == PhotoPaymentMethodEnum.CVS && !z11) {
            paymentOptionsRadioGroupView.h();
            O1.d.a(paymentMethodsChangeFragment).M(R$id.action_paymentMethodsChangeFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, true, false, 5, null).c());
        }
        return G.f62060a;
    }

    public final R5 I() {
        R5 r10 = this.binding;
        if (r10 != null) {
            return r10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d J() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U K() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 M() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore N() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void e0(R5 r10) {
        C4448t.f(r10, "<set-?>");
        this.binding = r10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<L7.U> liveDataA3 = N().a3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA3, viewLifecycleOwner, new Ka.l() { // from class: R9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.Z(this.f10920a, (L7.U) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = N().K2();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataK2, viewLifecycleOwner2, new Ka.l() { // from class: R9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.Q(this.f10922a, (CreditCardResponse) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = N().s3();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataS3, viewLifecycleOwner3, new Ka.l() { // from class: R9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.R(this.f10924a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(N().c3());
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner4, new Ka.l() { // from class: R9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.T(this.f10927a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = N().a();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner5, new Ka.l() { // from class: R9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.V(this.f10929a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                p283v8.d.c(J(), new ActionCreate[]{M().T()}, null, null, 6, null);
                if (C4448t.a(data != null ? Boolean.valueOf(data.getBooleanExtra("key_result_credit_card_info_exists", false)) : null, Boolean.TRUE)) {
                    I().f52792x.f(PhotoPaymentMethodEnum.CARD, false);
                    return;
                }
                if (N().u3().e() != PhotoPaymentMethodEnum.CARD) {
                    I().f52792x.h();
                    I().f52791w.setEnabled(false);
                    return;
                } else {
                    p283v8.d.c(J(), new ActionCreate[]{M().A()}, null, null, 6, null);
                    I().f52792x.h();
                    I().f52791w.setEnabled(false);
                    return;
                }
            }
            CreditCardResponse creditCardResponseE = N().K2().e();
            if (creditCardResponseE == null || !C5735o.a(creditCardResponseE)) {
                I().f52792x.h();
                I().f52791w.setEnabled(false);
                return;
            }
            CreditCardResponse creditCardResponseE2 = N().K2().e();
            if (creditCardResponseE2 == null || !C5735o.a(creditCardResponseE2)) {
                return;
            }
            PaymentOptionsRadioGroupView.g(I().f52792x, PhotoPaymentMethodEnum.CARD, false, 2, null);
            I().f52791w.setEnabled(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        e0((R5) f.e(inflater, R$layout.fragment_payment_methods_change, container, false));
        U.x1(K(), "Onlinephoto_Change_Payment", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_CHANGE_PAYMENT_METHOD);
        return I().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = I().f52794z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        final PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = I().f52792x;
        PaymentOptionsRadioGroupView.g(paymentOptionsRadioGroupView, L(), false, 2, null);
        paymentOptionsRadioGroupView.setOnClickCardChange(new Ka.a() { // from class: R9.p
            @Override // Ka.a
            public final Object invoke() {
                return PaymentMethodsChangeFragment.b0(this.f10908a);
            }
        });
        paymentOptionsRadioGroupView.setOnClickConvenienceStoreChange(new Ka.a() { // from class: R9.s
            @Override // Ka.a
            public final Object invoke() {
                return PaymentMethodsChangeFragment.c0(this.f10913a);
            }
        });
        paymentOptionsRadioGroupView.setOnSelectPaymentMethod(new Ka.l() { // from class: R9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PaymentMethodsChangeFragment.d0(this.f10916a, paymentOptionsRadioGroupView, (PhotoPaymentMethodEnum) obj);
            }
        });
        TextView textView = I().f52791w;
        textView.setEnabled(L() != null);
        C4448t.c(textView);
        textView.setOnClickListener(new c(textView, this));
    }
}
