package jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation;

import K8.Z;
import R9.PhotoItem;
import Ta.j;
import Ta.m;
import X9.C2028c;
import X9.C2029d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.disney.id.android.Guest;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderfixing.OrderFixingFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.n0;
import p062e8.PhotoAddressInfo;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.J5;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5735o;
import p311xa.C5742s;
import p311xa.H;
import p311xa.R0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: OrderConfirmationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u00025fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010\u001eJ)\u0010/\u001a\u00020\u00152\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00152\u0006\u0010.\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001b\u0010a\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006g"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/utils/j0;", "<init>", "()V", "LX9/d;", "m0", "()LX9/d;", "LX9/c;", "h0", "()LX9/c;", "w0", "x0", "LK8/Z;", "t0", "()LK8/Z;", "", "LR9/G;", "errors", "n0", "(Ljava/util/List;)LK8/Z;", "Lza/G;", "f1", "", "isVisible", "g0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/id/android/UpdateProfileCallbackData;", "S", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "Lt7/J5;", "b", "Lt7/J5;", "z0", "()Lt7/J5;", "g1", "(Lt7/J5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "A0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "D0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "C0", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "B0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "g", "Lza/k;", "y0", "()Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "args", "h", "Z", "isJapanese", "i", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrderConfirmationFragment extends p008a7.b implements InterfaceC4379j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public J5 binding;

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
    private final k args = l.a(new Ka.a() { // from class: X9.e
        @Override // Ka.a
        public final Object invoke() {
            return OrderConfirmationFragment.f0(this.f13311a);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean isJapanese = C4369e0.f46862a.c();

    /* JADX INFO: compiled from: OrderConfirmationFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        @Override // com.disney.id.android.Q
        public void a(P state) {
            C4448t.f(state, "state");
            if (state == P.PermanentFailure) {
                OrderConfirmationFragment orderConfirmationFragment = OrderConfirmationFragment.this;
                Context contextRequireContext = orderConfirmationFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                FragmentManager childFragmentManager = OrderConfirmationFragment.this.getChildFragmentManager();
                C4448t.e(childFragmentManager, "getChildFragmentManager(...)");
                orderConfirmationFragment.h1(contextRequireContext, childFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45898a;

        static {
            int[] iArr = new int[L7.U.values().length];
            try {
                iArr[L7.U.DL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.U.CD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45898a = iArr;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Ka.l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f45899a = new d();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof C2028c);
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements Ka.l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f45900a = new e();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof C2029d);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderConfirmationFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationFragment f45903b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45904a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f45905b;

            public a(View view, g gVar) {
                this.f45904a = view;
                this.f45905b = gVar;
            }

            public final void a(Long l10) {
                this.f45904a.setOnClickListener(this.f45905b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, OrderConfirmationFragment orderConfirmationFragment) {
            this.f45902a = view;
            this.f45903b = orderConfirmationFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45902a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45902a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45902a, this)));
            p283v8.d.c(this.f45903b.A0(), new ActionCreate[]{this.f45903b.C0().d0()}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(OrderConfirmationFragment orderConfirmationFragment, L7.U it) {
        C4448t.f(it, "it");
        orderConfirmationFragment.z0().f52267D.removeAllViews();
        if (orderConfirmationFragment.y0().getFromReorder()) {
            orderConfirmationFragment.z0().f52267D.addView(orderConfirmationFragment.h0());
            orderConfirmationFragment.z0().f52268E.setPhotoCategory(L7.U.CD);
            orderConfirmationFragment.z0().f52265B.e();
            orderConfirmationFragment.z0().f52265B.c(false);
        } else {
            orderConfirmationFragment.z0().f52268E.setPhotoCategory(it);
            int i10 = c.f45898a[it.ordinal()];
            if (i10 == 1) {
                orderConfirmationFragment.z0().f52267D.addView(orderConfirmationFragment.m0());
                orderConfirmationFragment.z0().f52265B.d();
                TextView labelOnlinePhotoNotAvailablePurchase = orderConfirmationFragment.z0().f52274x;
                C4448t.e(labelOnlinePhotoNotAvailablePurchase, "labelOnlinePhotoNotAvailablePurchase");
                labelOnlinePhotoNotAvailablePurchase.setVisibility(8);
                TextView labelOnlinePhotoSubtotalAmountNotes = orderConfirmationFragment.z0().f52276z;
                C4448t.e(labelOnlinePhotoSubtotalAmountNotes, "labelOnlinePhotoSubtotalAmountNotes");
                labelOnlinePhotoSubtotalAmountNotes.setVisibility(0);
                if (!orderConfirmationFragment.isJapanese) {
                    TextView labelOnlinePhotoSubtotalAmountNotes2 = orderConfirmationFragment.z0().f52276z;
                    C4448t.e(labelOnlinePhotoSubtotalAmountNotes2, "labelOnlinePhotoSubtotalAmountNotes");
                    int i11 = R$dimen.size_20_dp;
                    Context contextRequireContext = orderConfirmationFragment.requireContext();
                    C4448t.e(contextRequireContext, "requireContext(...)");
                    s1.r(labelOnlinePhotoSubtotalAmountNotes2, 0, R0.c(i11, contextRequireContext), 0, 0, 13, null);
                }
                orderConfirmationFragment.g0(true);
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                orderConfirmationFragment.z0().f52267D.addView(orderConfirmationFragment.h0());
                orderConfirmationFragment.z0().f52265B.e();
                TextView labelOnlinePhotoNotAvailablePurchase2 = orderConfirmationFragment.z0().f52274x;
                C4448t.e(labelOnlinePhotoNotAvailablePurchase2, "labelOnlinePhotoNotAvailablePurchase");
                labelOnlinePhotoNotAvailablePurchase2.setVisibility(orderConfirmationFragment.isJapanese ? 8 : 0);
                TextView labelOnlinePhotoSubtotalAmountNotes3 = orderConfirmationFragment.z0().f52276z;
                C4448t.e(labelOnlinePhotoSubtotalAmountNotes3, "labelOnlinePhotoSubtotalAmountNotes");
                labelOnlinePhotoSubtotalAmountNotes3.setVisibility(8);
                orderConfirmationFragment.g0(orderConfirmationFragment.isJapanese);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(OrderConfirmationFragment orderConfirmationFragment, int i10) {
        C2029d c2029dX0 = orderConfirmationFragment.x0();
        if (c2029dX0 != null) {
            c2029dX0.setSumPrice(i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(OrderConfirmationFragment orderConfirmationFragment, int i10) {
        C2029d c2029dX0 = orderConfirmationFragment.x0();
        if (c2029dX0 != null) {
            c2029dX0.setDownloadableSizeSamePrice(i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(OrderConfirmationFragment orderConfirmationFragment, int i10) {
        C2028c c2028cW0 = orderConfirmationFragment.w0();
        if (c2028cW0 != null) {
            c2028cW0.setProductSetCount(i10);
            c2028cW0.setMinusIsEnabled(i10 > 1);
            c2028cW0.setPlusIsEnabled(i10 < 99);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(OrderConfirmationFragment orderConfirmationFragment, int i10) {
        C2028c c2028cW0 = orderConfirmationFragment.w0();
        if (c2028cW0 != null) {
            c2028cW0.setSumPrice(i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(OrderConfirmationFragment orderConfirmationFragment, Integer num) {
        C2028c c2028cW0 = orderConfirmationFragment.w0();
        if (c2028cW0 != null) {
            c2028cW0.setSamePriceRemainingCount(num != null ? num.intValue() : 0);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(OrderConfirmationFragment orderConfirmationFragment, String str) {
        C2028c c2028cW0 = orderConfirmationFragment.w0();
        if (c2028cW0 != null) {
            if (str == null) {
                str = "";
            }
            c2028cW0.setCdImage(str);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(OrderConfirmationFragment orderConfirmationFragment, CreditCardResponse creditInfo) {
        C4448t.f(creditInfo, "creditInfo");
        orderConfirmationFragment.z0().f52268E.setCreditCardInfo(creditInfo);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(OrderConfirmationFragment orderConfirmationFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        orderConfirmationFragment.z0().f52268E.f(photoPaymentMethodEnum, false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(OrderConfirmationFragment orderConfirmationFragment, PhotoPaymentConvenienceStore it) {
        C4448t.f(it, "it");
        orderConfirmationFragment.z0().f52268E.setConvenienceStore(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    public static final G R0(OrderConfirmationFragment orderConfirmationFragment, p337za.v vVar) {
        boolean z10;
        C4448t.f(vVar, "<destruct>");
        L7.U u10 = (L7.U) vVar.a();
        List list = (List) vVar.b();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = (PhotoPaymentMethodEnum) vVar.c();
        if (u10 == null || list == null) {
            return G.f62060a;
        }
        TextView textView = orderConfirmationFragment.z0().f52264A;
        boolean z11 = true;
        if (u10 == L7.U.DL) {
            boolean z12 = list.size() > 70;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (C4448t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            if (z12 || z10) {
                z11 = false;
            }
        } else if (photoPaymentMethodEnum == null) {
            z11 = false;
        }
        textView.setEnabled(z11);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(OrderConfirmationFragment orderConfirmationFragment, boolean z10) {
        if (z10) {
            O1.d.a(orderConfirmationFragment).M(R$id.action_orderConfirmationFragment_to_orderFixingFragment, new OrderFixingFragmentArgs(orderConfirmationFragment.y0().getFromReorder(), orderConfirmationFragment.y0().getFromOrderCompleteCdBuyButton()).c());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    public static final G T0(OrderConfirmationFragment orderConfirmationFragment, boolean z10) {
        List<R9.G> listD;
        List<R9.G> listC;
        PhotoAddressInfo photoAddressInfoE = orderConfirmationFragment.D0().C2().e();
        L7.U uE = orderConfirmationFragment.D0().a3().e();
        if (uE == null) {
            uE = L7.U.DL;
        }
        if (z10 && photoAddressInfoE != null && photoAddressInfoE.m() && photoAddressInfoE.c().isEmpty()) {
            orderConfirmationFragment.f1();
            return G.f62060a;
        }
        int i10 = c.f45898a[uE.ordinal()];
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (z10 && photoAddressInfoE != null && !photoAddressInfoE.m()) {
                orderConfirmationFragment.t0().L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (z10) {
                if (photoAddressInfoE != null && (listC = photoAddressInfoE.c()) != null) {
                    z11 = !listC.isEmpty();
                }
                if (z11) {
                    orderConfirmationFragment.n0(photoAddressInfoE != null ? photoAddressInfoE.c() : null).L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (z10) {
                    orderConfirmationFragment.t0().L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
            } else if (z10) {
                orderConfirmationFragment.t0().L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        } else if (z10) {
            if ((photoAddressInfoE == null || photoAddressInfoE.m()) ? false : true) {
                orderConfirmationFragment.t0().L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (!z10) {
                if (photoAddressInfoE != null) {
                    z11 = !listD.isEmpty();
                }
                if (z11) {
                    orderConfirmationFragment.n0(photoAddressInfoE != null ? photoAddressInfoE.d() : null).L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (z10) {
                    orderConfirmationFragment.f1();
                }
            } else if (z10) {
                orderConfirmationFragment.f1();
            }
        } else if (!z10) {
            if (photoAddressInfoE != null && (listD = photoAddressInfoE.d()) != null) {
                z11 = !listD.isEmpty();
            }
            if (z11) {
                orderConfirmationFragment.n0(photoAddressInfoE != null ? photoAddressInfoE.d() : null).L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (z10) {
                orderConfirmationFragment.f1();
            }
        } else if (z10) {
            orderConfirmationFragment.f1();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(final OrderConfirmationFragment orderConfirmationFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.p0(it.getError()) || C5742s.n0(it.getError()) || C5742s.m0(it.getError())) {
            Z.Companion companion = Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = orderConfirmationFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null)).L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.i0(it.getError()) || C5742s.j0(it.getError())) {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: X9.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return OrderConfirmationFragment.V0(it, orderConfirmationFragment, (Z.a) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: X9.v
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.W0(this.f13330a, zB);
                }
            });
            zB.L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.s0(it.getError())) {
            Z.Companion companion2 = Z.INSTANCE;
            Throwable error2 = it.getError();
            Context contextRequireContext2 = orderConfirmationFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            companion2.d(C5742s.h(error2, contextRequireContext2, false, null, 6, null)).L(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: X9.w
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.X0(this.f13332a);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: X9.x
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.Y0(this.f13333a, it);
                }
            };
            Context contextRequireContext3 = orderConfirmationFragment.requireContext();
            C4448t.e(contextRequireContext3, "requireContext(...)");
            M.s(contextRequireContext3, it.getError(), aVar, aVar2, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(A8.b bVar, OrderConfirmationFragment orderConfirmationFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = orderConfirmationFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(OrderConfirmationFragment orderConfirmationFragment, Z z10) {
        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().o(), orderConfirmationFragment.C0().x(), orderConfirmationFragment.C0().n(L7.U.DL)}, null, null, 6, null);
        O1.d.a(z10).U(R$id.photoListFragment, false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(OrderConfirmationFragment orderConfirmationFragment) {
        if (orderConfirmationFragment.D0().Z2().e() == null) {
            O1.d.a(orderConfirmationFragment).R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(OrderConfirmationFragment orderConfirmationFragment, A8.b bVar) {
        p283v8.d dVarA0 = orderConfirmationFragment.A0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarA0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(OrderConfirmationFragment orderConfirmationFragment) {
        if (orderConfirmationFragment.D0().a3().e() == L7.U.DL) {
            List<PhotoItem> listE = orderConfirmationFragment.D0().v3().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            if (listE == null || !listE.isEmpty()) {
                Iterator<T> it = listE.iterator();
                while (it.hasNext()) {
                    if (C4448t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().l0()}, null, null, 6, null);
                        break;
                    }
                }
            }
        }
        if (orderConfirmationFragment.y0().getFromReorder() || orderConfirmationFragment.y0().getFromOrderComplete()) {
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().o()}, null, null, 6, null);
        }
        if (orderConfirmationFragment.y0().getFromOrderComplete()) {
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{H3.b0(orderConfirmationFragment.C0(), false, 1, null)}, v.FULL_SCREEN, null, 4, null);
        }
        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().k(1), orderConfirmationFragment.C0().A(), orderConfirmationFragment.C0().u(), orderConfirmationFragment.C0().n(L7.U.DL), orderConfirmationFragment.C0().w(), orderConfirmationFragment.C0().x()}, null, null, 6, null);
        O1.d.a(orderConfirmationFragment).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(OrderConfirmationFragment orderConfirmationFragment) {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = orderConfirmationFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        orderConfirmationFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(OrderConfirmationFragment orderConfirmationFragment) {
        O1.d.a(orderConfirmationFragment).M(R$id.action_orderConfirmationFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, false, true, 3, null).c());
        p283v8.d dVarA0 = orderConfirmationFragment.A0();
        H3 h3C0 = orderConfirmationFragment.C0();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.CVS;
        p283v8.d.c(dVarA0, new ActionCreate[]{h3C0.h0(photoPaymentMethodEnum)}, null, null, 6, null);
        PaymentOptionsRadioGroupView.g(orderConfirmationFragment.z0().f52268E, photoPaymentMethodEnum, false, 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(OrderConfirmationFragment orderConfirmationFragment, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum paymentMethod) {
        C4448t.f(paymentMethod, "paymentMethod");
        if (orderConfirmationFragment.D0().a3().e() == L7.U.CD && paymentMethod == PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING) {
            return G.f62060a;
        }
        CreditCardResponse creditCardResponseE = orderConfirmationFragment.D0().K2().e();
        boolean z10 = creditCardResponseE != null && C5735o.a(creditCardResponseE);
        boolean z11 = orderConfirmationFragment.D0().s3().e() != null;
        if (paymentMethod == PhotoPaymentMethodEnum.CARD && !z10) {
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().A()}, null, null, 6, null);
            paymentOptionsRadioGroupView.h();
            CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
            Context contextRequireContext = orderConfirmationFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            orderConfirmationFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        } else if (paymentMethod != PhotoPaymentMethodEnum.CVS || z11) {
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().h0(paymentMethod)}, null, null, 6, null);
        } else {
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().A()}, null, null, 6, null);
            paymentOptionsRadioGroupView.h();
            O1.d.a(orderConfirmationFragment).M(R$id.action_orderConfirmationFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(true, false, true, 2, null).c());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(OrderConfirmationFragment orderConfirmationFragment) {
        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().h0(PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING), orderConfirmationFragment.C0().n(L7.U.DL)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(OrderConfirmationFragment orderConfirmationFragment) {
        L7.U uE = orderConfirmationFragment.D0().a3().e();
        L7.U u10 = L7.U.CD;
        if (uE != u10) {
            CreditCardResponse creditCardResponseE = orderConfirmationFragment.D0().K2().e();
            p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().h0((creditCardResponseE == null || !C5735o.a(creditCardResponseE)) ? null : PhotoPaymentMethodEnum.CARD), orderConfirmationFragment.C0().n(u10)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderConfirmationFragmentArgs f0(OrderConfirmationFragment orderConfirmationFragment) {
        OrderConfirmationFragmentArgs.Companion companion = OrderConfirmationFragmentArgs.INSTANCE;
        Bundle arguments = orderConfirmationFragment.getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final void f1() {
        PhotoPaymentMethodEnum photoPaymentMethodEnumE;
        PhotoOrderRegistResponse photoOrderRegistResponseE = D0().c3().e();
        String strGn = photoOrderRegistResponseE != null ? photoOrderRegistResponseE.Gn() : null;
        L7.U uE = D0().a3().e();
        if (uE == null) {
            return;
        }
        Integer numE = D0().F2().e();
        int iIntValue = numE != null ? numE.intValue() : 0;
        List<PhotoItem> listE = D0().v3().e();
        if (listE == null || (photoPaymentMethodEnumE = D0().u3().e()) == null) {
            return;
        }
        p283v8.d.c(A0(), new ActionCreate[]{C0().X(strGn, uE, iIntValue, listE, photoPaymentMethodEnumE)}, v.FULL_SCREEN, null, 4, null);
    }

    private final void g0(boolean isVisible) {
        FrameLayout orderDetailLayout = z0().f52267D;
        C4448t.e(orderDetailLayout, "orderDetailLayout");
        orderDetailLayout.setVisibility(isVisible ? 0 : 8);
        TextView textPaymentMethods = z0().f52270G;
        C4448t.e(textPaymentMethods, "textPaymentMethods");
        textPaymentMethods.setVisibility(isVisible ? 0 : 8);
        PaymentOptionsRadioGroupView paymentOptionsRadioGroup = z0().f52268E;
        C4448t.e(paymentOptionsRadioGroup, "paymentOptionsRadioGroup");
        paymentOptionsRadioGroup.setVisibility(isVisible ? 0 : 8);
        TextView nextStep = z0().f52264A;
        C4448t.e(nextStep, "nextStep");
        nextStep.setVisibility(isVisible ? 0 : 8);
    }

    private final C2028c h0() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        C2028c c2028c = new C2028c(contextRequireContext, null, 2, null);
        Integer numE = D0().H2().e();
        c2028c.setSumPrice(numE != null ? numE.intValue() : 0);
        Integer numE2 = D0().G2().e();
        c2028c.setSamePriceRemainingCount(numE2 != null ? numE2.intValue() : 0);
        Integer numE3 = D0().F2().e();
        c2028c.setProductSetCount(numE3 != null ? numE3.intValue() : 1);
        c2028c.setMinusIsEnabled(c2028c.getProductSetCount() > 1);
        c2028c.setPlusIsEnabled(c2028c.getProductSetCount() < 99);
        String strE = D0().E2().e();
        if (strE == null) {
            strE = "";
        }
        c2028c.setCdImage(strE);
        c2028c.setProductNoticeDisplayed(!y0().getFromReorder());
        c2028c.setOnClickMinus(new Ka.a() { // from class: X9.r
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.i0(this.f13325a);
            }
        });
        c2028c.setOnClickPlus(new Ka.a() { // from class: X9.s
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.l0(this.f13326a);
            }
        });
        return c2028c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(OrderConfirmationFragment orderConfirmationFragment) {
        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().n0()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(OrderConfirmationFragment orderConfirmationFragment) {
        p283v8.d.c(orderConfirmationFragment.A0(), new ActionCreate[]{orderConfirmationFragment.C0().g()}, null, null, 6, null);
        return G.f62060a;
    }

    private final C2029d m0() {
        boolean z10;
        String string;
        List<PhotoItem> listE = D0().v3().e();
        int size = listE != null ? listE.size() : 0;
        List<PhotoItem> listE2 = D0().v3().e();
        if (listE2 != null && !listE2.isEmpty()) {
            Iterator<T> it = listE2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (C4448t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        Integer numE = D0().Q2().e();
        int iIntValue = numE != null ? numE.intValue() : 0;
        Integer numE2 = D0().S2().e();
        int iIntValue2 = numE2 != null ? numE2.intValue() : 0;
        if (size > 70) {
            string = requireContext().getString(R$string.label_photo_order_over);
        } else {
            string = z10 ? requireContext().getString(R$string.label_photo_duplicate_error) : null;
        }
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        C2029d c2029d = new C2029d(contextRequireContext, null, 2, null);
        c2029d.setSumPrice(iIntValue);
        c2029d.setDownloadableSizeSamePrice(iIntValue2);
        c2029d.H(size, string);
        return c2029d;
    }

    private final Z n0(List<? extends R9.G> errors) {
        final String strV0;
        if (errors == null || (strV0 = C4423q.v0(errors, "\n", null, null, 0, null, new Ka.l() { // from class: X9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.o0(this.f13335a, (R9.G) obj);
            }
        }, 30, null)) == null) {
            strV0 = "";
        }
        final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: X9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.p0(strV0, this, (Z.a) obj);
            }
        });
        zB.p(new Ka.l() { // from class: X9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.q0(this.f13287a, zB, (String) obj);
            }
        });
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o0(OrderConfirmationFragment orderConfirmationFragment, R9.G error) {
        C4448t.f(error, "error");
        String string = orderConfirmationFragment.getString(error.getMessageRes());
        C4448t.e(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(String str, OrderConfirmationFragment orderConfirmationFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.c(true);
        build.f(str);
        build.h(true);
        String string = orderConfirmationFragment.getString(R$string.label_photo_address_edit);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(final OrderConfirmationFragment orderConfirmationFragment, final Z z10, String it) {
        C4448t.f(it, "it");
        n0.f46936a.b(orderConfirmationFragment.new b(), new Ka.a() { // from class: X9.C
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.s0(this.f13289a, z10);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(OrderConfirmationFragment orderConfirmationFragment, Z z10) {
        Context contextRequireContext = z10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        orderConfirmationFragment.E0(contextRequireContext, orderConfirmationFragment.B0());
        return G.f62060a;
    }

    private final Z t0() {
        return Z.INSTANCE.b(new Ka.l() { // from class: X9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.u0(this.f13327a, (Z.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(OrderConfirmationFragment orderConfirmationFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.c(true);
        build.f(orderConfirmationFragment.getString(R$string.label_photo_require_user_information_to_make_purchase));
        return G.f62060a;
    }

    private final C2028c w0() {
        FrameLayout orderDetailLayout = z0().f52267D;
        C4448t.e(orderDetailLayout, "orderDetailLayout");
        j jVarY = m.y(W.a(orderDetailLayout), d.f45899a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (C2028c) m.C(jVarY);
    }

    private final C2029d x0() {
        FrameLayout orderDetailLayout = z0().f52267D;
        C4448t.e(orderDetailLayout, "orderDetailLayout");
        j jVarY = m.y(W.a(orderDetailLayout), e.f45900a);
        C4448t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (C2029d) m.C(jVarY);
    }

    private final OrderConfirmationFragmentArgs y0() {
        return (OrderConfirmationFragmentArgs) this.args.getValue();
    }

    public final p283v8.d A0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U B0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 C0() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore D0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void E0(Context context, U u10) {
        InterfaceC4379j0.b.b(this, context, u10);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void M0(TokenCallbackData tokenCallbackData) {
        InterfaceC4379j0.b.c(this, tokenCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void S(UpdateProfileCallbackData data) {
        C4448t.f(data, "data");
        List<String> listA = InterfaceC4379j0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C4448t.a(str, error != null ? error.getCode() : null)) {
                    Context contextRequireContext = requireContext();
                    C4448t.e(contextRequireContext, "requireContext(...)");
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    C4448t.e(childFragmentManager, "getChildFragmentManager(...)");
                    h1(contextRequireContext, childFragmentManager);
                    return;
                }
            }
        }
    }

    public final void g1(J5 j10) {
        C4448t.f(j10, "<set-?>");
        this.binding = j10;
    }

    public void h1(Context context, FragmentManager fragmentManager) {
        InterfaceC4379j0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void k(TokenCallbackData tokenCallbackData) {
        InterfaceC4379j0.b.e(this, tokenCallbackData);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<L7.U> liveDataA3 = D0().a3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA3, viewLifecycleOwner, new Ka.l() { // from class: X9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.F0(this.f13323a, (L7.U) obj);
            }
        });
        LiveData<Integer> liveDataQ2 = D0().Q2();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataQ2, viewLifecycleOwner2, new Ka.l() { // from class: X9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.G0(this.f13294a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataS2 = D0().S2();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataS2, viewLifecycleOwner3, new Ka.l() { // from class: X9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.H0(this.f13295a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataF2 = D0().F2();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataF2, viewLifecycleOwner4, new Ka.l() { // from class: X9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.I0(this.f13296a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataH2 = D0().H2();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataH2, viewLifecycleOwner5, new Ka.l() { // from class: X9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.J0(this.f13297a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataG2 = D0().G2();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataG2, viewLifecycleOwner6, new Ka.l() { // from class: X9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.K0(this.f13312a, (Integer) obj);
            }
        });
        LiveData<String> liveDataE2 = D0().E2();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataE2, viewLifecycleOwner7, new Ka.l() { // from class: X9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.L0(this.f13313a, (String) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = D0().K2();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataK2, viewLifecycleOwner8, new Ka.l() { // from class: X9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.N0(this.f13314a, (CreditCardResponse) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = D0().u3();
        InterfaceC2340m viewLifecycleOwner9 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        A0.B(liveDataU3, viewLifecycleOwner9, new Ka.l() { // from class: X9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.P0(this.f13315a, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = D0().s3();
        InterfaceC2340m viewLifecycleOwner10 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        A0.z(liveDataS3, viewLifecycleOwner10, new Ka.l() { // from class: X9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.Q0(this.f13316a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData liveDataK = A0.k(D0().a3(), D0().v3(), D0().u3());
        InterfaceC2340m viewLifecycleOwner11 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        A0.z(liveDataK, viewLifecycleOwner11, new Ka.l() { // from class: X9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.R0(this.f13286a, (p337za.v) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(D0().c3());
        InterfaceC2340m viewLifecycleOwner12 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner12, new Ka.l() { // from class: X9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.S0(this.f13291a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(D0().C2());
        InterfaceC2340m viewLifecycleOwner13 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner13, new Ka.l() { // from class: X9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.T0(this.f13292a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = D0().a();
        InterfaceC2340m viewLifecycleOwner14 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner14, new Ka.l() { // from class: X9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.U0(this.f13293a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode != -1) {
                CreditCardResponse creditCardResponseE = D0().K2().e();
                if (creditCardResponseE != null && C5735o.a(creditCardResponseE)) {
                    p283v8.d.c(A0(), new ActionCreate[]{C0().h0(PhotoPaymentMethodEnum.CARD)}, null, null, 6, null);
                    return;
                } else {
                    z0().f52268E.h();
                    p283v8.d.c(A0(), new ActionCreate[]{C0().A()}, null, null, 6, null);
                    return;
                }
            }
            z0().f52269F.setScrollY(0);
            Boolean boolValueOf = data != null ? Boolean.valueOf(data.getBooleanExtra("key_result_credit_card_info_exists", false)) : null;
            p283v8.d.c(A0(), new ActionCreate[]{C0().T()}, null, null, 6, null);
            if (!C4448t.a(boolValueOf, Boolean.TRUE)) {
                z0().f52268E.h();
                p283v8.d.c(A0(), new ActionCreate[]{C0().A()}, null, null, 6, null);
            } else {
                PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = z0().f52268E;
                PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.CARD;
                paymentOptionsRadioGroupView.f(photoPaymentMethodEnum, false);
                p283v8.d.c(A0(), new ActionCreate[]{C0().h0(photoPaymentMethodEnum)}, null, null, 6, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p283v8.d.c(A0(), new ActionCreate[]{C0().y(), C0().W(), C0().T(), C0().h0((y0().getFromReorder() || y0().getFromOrderComplete() || y0().getFromOrderCompleteCdBuyButton()) ? null : PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING), C0().n(y0().getFromReorder() ? L7.U.CD : L7.U.DL)}, v.FULL_SCREEN, null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        g1((J5) androidx.databinding.f.e(inflater, R$layout.fragment_order_confirmation, container, false));
        U.x1(B0(), "Onlinephoto_Order_Confirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_CONFIRM_ORDER);
        return z0().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getString(R$string.label_photo_recommended_buy_movie);
        C4448t.e(string, "getString(...)");
        TextView labelOnlinePhotoRecommendedBuy = z0().f52275y;
        C4448t.e(labelOnlinePhotoRecommendedBuy, "labelOnlinePhotoRecommendedBuy");
        f1.a(labelOnlinePhotoRecommendedBuy, string);
        TextView labelOnlinePhotoRecommendedBuy2 = z0().f52275y;
        C4448t.e(labelOnlinePhotoRecommendedBuy2, "labelOnlinePhotoRecommendedBuy");
        labelOnlinePhotoRecommendedBuy2.setVisibility(this.isJapanese ? 0 : 8);
        OlcToolbar toolbar = z0().f52272I;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        final PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = z0().f52268E;
        paymentOptionsRadioGroupView.setSaveEnabled(false);
        paymentOptionsRadioGroupView.setPhotoCategory(L7.U.DL);
        paymentOptionsRadioGroupView.setOnClickCardChange(new Ka.a() { // from class: X9.k
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.a1(this.f13317a);
            }
        });
        paymentOptionsRadioGroupView.setOnClickConvenienceStoreChange(new Ka.a() { // from class: X9.l
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.b1(this.f13318a);
            }
        });
        paymentOptionsRadioGroupView.setOnSelectPaymentMethod(new Ka.l() { // from class: X9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.c1(this.f13319a, paymentOptionsRadioGroupView, (PhotoPaymentMethodEnum) obj);
            }
        });
        z0().f52265B.h(new Ka.a() { // from class: X9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.d1(this.f13321a);
            }
        }, new Ka.a() { // from class: X9.o
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.e1(this.f13322a);
            }
        });
        TextView nextStep = z0().f52264A;
        C4448t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new g(nextStep, this));
        H.a(this, new Ka.a() { // from class: X9.q
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.Z0(this.f13324a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC4379j0
    public void v0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC4379j0.b.f(this, updateProfileCallbackData);
    }

    public final J5 z0() {
        J5 j10 = this.binding;
        if (j10 != null) {
            return j10;
        }
        C4448t.w("binding");
        return null;
    }
}
