package jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation;

import L8.Y;
import S9.PhotoItem;
import Ta.j;
import Ta.m;
import U7.C1938o;
import U7.C1946s;
import U7.C1960z0;
import U7.P0;
import U7.d1;
import U7.q1;
import Y9.C0587c;
import Y9.C0588d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.disney.id.android.OneIDError;
import com.disney.id.android.P;
import com.disney.id.android.Q;
import com.disney.id.android.TokenCallbackData;
import com.disney.id.android.UpdateProfileCallbackData;
import f8.i;
import java.util.Arrays;
import java.util.Iterator;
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
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragment;
import jp.tokyodisneyresort.portalapp.ui.photo.orderfixing.OrderFixingFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragmentArgs;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.l0;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1741h3;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.v;
import w7.U;
import x7.L5;

/* JADX INFO: compiled from: OrderConfirmationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u00025fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010\u001eJ)\u0010/\u001a\u00020\u00152\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00152\u0006\u0010.\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001b\u0010a\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006g"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/utils/h0;", "<init>", "()V", "LY9/d;", "m0", "()LY9/d;", "LY9/c;", "h0", "()LY9/c;", "v0", "x0", "LL8/Y;", "s0", "()LL8/Y;", "", "LS9/G;", "errors", "n0", "(Ljava/util/List;)LL8/Y;", "Lza/G;", "f1", "", "isVisible", "g0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/id/android/UpdateProfileCallbackData;", "W", "(Lcom/disney/id/android/UpdateProfileCallbackData;)V", "Lx7/L5;", "b", "Lx7/L5;", "A0", "()Lx7/L5;", "g1", "(Lx7/L5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "B0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "E0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "D0", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "C0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "g", "Lza/k;", "y0", "()Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/a;", "args", "h", "Z", "isJapanese", "i", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OrderConfirmationFragment extends e7.b implements InterfaceC1284h0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public L5 binding;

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
    private final k args = l.a(new Ka.a() { // from class: Y9.e
        @Override // Ka.a
        public final Object invoke() {
            return OrderConfirmationFragment.f0(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean isJapanese = C1274c0.a.c();

    /* JADX INFO: compiled from: OrderConfirmationFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment$b;", "Lcom/disney/id/android/Q;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/photo/orderconfirmation/OrderConfirmationFragment;)V", "Lcom/disney/id/android/P;", "state", "Lza/G;", "a", "(Lcom/disney/id/android/P;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class b implements Q {
        public b() {
        }

        public void a(P state) {
            C1346t.f(state, "state");
            if (state == P.d) {
                OrderConfirmationFragment orderConfirmationFragment = OrderConfirmationFragment.this;
                Context contextRequireContext = orderConfirmationFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                FragmentManager childFragmentManager = OrderConfirmationFragment.this.getChildFragmentManager();
                C1346t.e(childFragmentManager, "getChildFragmentManager(...)");
                orderConfirmationFragment.h1(contextRequireContext, childFragmentManager);
            }
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.U.values().length];
            try {
                iArr[O7.U.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.U.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements Ka.l<Object, Boolean> {
        public static final d a = new d();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof C0587c);
        }
    }

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements Ka.l<Object, Boolean> {
        public static final e a = new e();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof C0588d);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderConfirmationFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ OrderConfirmationFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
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

        public g(View view, OrderConfirmationFragment orderConfirmationFragment) {
            this.a = view;
            this.b = orderConfirmationFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            p066w8.d.c(this.b.B0(), new ActionCreate[]{this.b.D0().c0()}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(OrderConfirmationFragment orderConfirmationFragment, O7.U it) {
        C1346t.f(it, "it");
        orderConfirmationFragment.A0().D.removeAllViews();
        if (orderConfirmationFragment.y0().getFromReorder()) {
            orderConfirmationFragment.A0().D.addView(orderConfirmationFragment.h0());
            orderConfirmationFragment.A0().E.setPhotoCategory(O7.U.b);
            orderConfirmationFragment.A0().B.e();
            orderConfirmationFragment.A0().B.c(false);
        } else {
            orderConfirmationFragment.A0().E.setPhotoCategory(it);
            int i = c.a[it.ordinal()];
            if (i == 1) {
                orderConfirmationFragment.A0().D.addView(orderConfirmationFragment.m0());
                orderConfirmationFragment.A0().B.d();
                TextView labelOnlinePhotoNotAvailablePurchase = orderConfirmationFragment.A0().x;
                C1346t.e(labelOnlinePhotoNotAvailablePurchase, "labelOnlinePhotoNotAvailablePurchase");
                labelOnlinePhotoNotAvailablePurchase.setVisibility(8);
                TextView labelOnlinePhotoSubtotalAmountNotes = orderConfirmationFragment.A0().z;
                C1346t.e(labelOnlinePhotoSubtotalAmountNotes, "labelOnlinePhotoSubtotalAmountNotes");
                labelOnlinePhotoSubtotalAmountNotes.setVisibility(0);
                if (!orderConfirmationFragment.isJapanese) {
                    TextView labelOnlinePhotoSubtotalAmountNotes2 = orderConfirmationFragment.A0().z;
                    C1346t.e(labelOnlinePhotoSubtotalAmountNotes2, "labelOnlinePhotoSubtotalAmountNotes");
                    int i2 = R.dimen.size_20_dp;
                    Context contextRequireContext = orderConfirmationFragment.requireContext();
                    C1346t.e(contextRequireContext, "requireContext(...)");
                    q1.r(labelOnlinePhotoSubtotalAmountNotes2, 0, P0.c(i2, contextRequireContext), 0, 0, 13, null);
                }
                orderConfirmationFragment.g0(true);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                orderConfirmationFragment.A0().D.addView(orderConfirmationFragment.h0());
                orderConfirmationFragment.A0().B.e();
                TextView labelOnlinePhotoNotAvailablePurchase2 = orderConfirmationFragment.A0().x;
                C1346t.e(labelOnlinePhotoNotAvailablePurchase2, "labelOnlinePhotoNotAvailablePurchase");
                labelOnlinePhotoNotAvailablePurchase2.setVisibility(orderConfirmationFragment.isJapanese ? 8 : 0);
                TextView labelOnlinePhotoSubtotalAmountNotes3 = orderConfirmationFragment.A0().z;
                C1346t.e(labelOnlinePhotoSubtotalAmountNotes3, "labelOnlinePhotoSubtotalAmountNotes");
                labelOnlinePhotoSubtotalAmountNotes3.setVisibility(8);
                orderConfirmationFragment.g0(orderConfirmationFragment.isJapanese);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(OrderConfirmationFragment orderConfirmationFragment, int i) {
        C0588d c0588dX0 = orderConfirmationFragment.x0();
        if (c0588dX0 != null) {
            c0588dX0.setSumPrice(i);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(OrderConfirmationFragment orderConfirmationFragment, int i) {
        C0588d c0588dX0 = orderConfirmationFragment.x0();
        if (c0588dX0 != null) {
            c0588dX0.setDownloadableSizeSamePrice(i);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(OrderConfirmationFragment orderConfirmationFragment, int i) {
        C0587c c0587cV0 = orderConfirmationFragment.v0();
        if (c0587cV0 != null) {
            c0587cV0.setProductSetCount(i);
            c0587cV0.setMinusIsEnabled(i > 1);
            c0587cV0.setPlusIsEnabled(i < 99);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(OrderConfirmationFragment orderConfirmationFragment, int i) {
        C0587c c0587cV0 = orderConfirmationFragment.v0();
        if (c0587cV0 != null) {
            c0587cV0.setSumPrice(i);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(OrderConfirmationFragment orderConfirmationFragment, Integer num) {
        C0587c c0587cV0 = orderConfirmationFragment.v0();
        if (c0587cV0 != null) {
            c0587cV0.setSamePriceRemainingCount(num != null ? num.intValue() : 0);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(OrderConfirmationFragment orderConfirmationFragment, String str) {
        C0587c c0587cV0 = orderConfirmationFragment.v0();
        if (c0587cV0 != null) {
            if (str == null) {
                str = "";
            }
            c0587cV0.setCdImage(str);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(OrderConfirmationFragment orderConfirmationFragment, CreditCardResponse creditInfo) {
        C1346t.f(creditInfo, "creditInfo");
        orderConfirmationFragment.A0().E.setCreditCardInfo(creditInfo);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(OrderConfirmationFragment orderConfirmationFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        orderConfirmationFragment.A0().E.f(photoPaymentMethodEnum, false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(OrderConfirmationFragment orderConfirmationFragment, PhotoPaymentConvenienceStore it) {
        C1346t.f(it, "it");
        orderConfirmationFragment.A0().E.setConvenienceStore(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    public static final G R0(OrderConfirmationFragment orderConfirmationFragment, v vVar) {
        boolean z;
        C1346t.f(vVar, "<destruct>");
        O7.U u = (O7.U) vVar.a();
        List list = (List) vVar.b();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = (PhotoPaymentMethodEnum) vVar.c();
        if (u == null || list == null) {
            return G.a;
        }
        TextView textView = orderConfirmationFragment.A0().A;
        boolean z2 = true;
        if (u == O7.U.c) {
            boolean z3 = list.size() > 70;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (C1346t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z3 || z) {
                z2 = false;
            }
        } else if (photoPaymentMethodEnum == null) {
            z2 = false;
        }
        textView.setEnabled(z2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(OrderConfirmationFragment orderConfirmationFragment, boolean z) {
        if (z) {
            P1.d.a(orderConfirmationFragment).M(R.id.action_orderConfirmationFragment_to_orderFixingFragment, new OrderFixingFragmentArgs(orderConfirmationFragment.y0().getFromReorder(), orderConfirmationFragment.y0().getFromOrderCompleteCdBuyButton()).c());
        }
        return G.a;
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
    public static final G T0(OrderConfirmationFragment orderConfirmationFragment, boolean z) {
        List listD;
        List listC;
        i iVar = (i) orderConfirmationFragment.E0().C2().e();
        O7.U u = (O7.U) orderConfirmationFragment.E0().a3().e();
        if (u == null) {
            u = O7.U.c;
        }
        if (z && iVar != null && iVar.m() && iVar.c().isEmpty()) {
            orderConfirmationFragment.f1();
            return G.a;
        }
        int i = c.a[u.ordinal()];
        boolean z2 = false;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (z && iVar != null && !iVar.m()) {
                orderConfirmationFragment.s0().N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (z) {
                if (iVar != null && (listC = iVar.c()) != null) {
                    z2 = !listC.isEmpty();
                }
                if (z2) {
                    orderConfirmationFragment.n0(iVar != null ? iVar.c() : null).N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (z) {
                    orderConfirmationFragment.s0().N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
            } else if (z) {
                orderConfirmationFragment.s0().N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        } else if (z) {
            if ((iVar == null || iVar.m()) ? false : true) {
                orderConfirmationFragment.s0().N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (!z) {
                if (iVar != null) {
                    z2 = !listD.isEmpty();
                }
                if (z2) {
                    orderConfirmationFragment.n0(iVar != null ? iVar.d() : null).N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (z) {
                    orderConfirmationFragment.f1();
                }
            } else if (z) {
                orderConfirmationFragment.f1();
            }
        } else if (!z) {
            if (iVar != null && (listD = iVar.d()) != null) {
                z2 = !listD.isEmpty();
            }
            if (z2) {
                orderConfirmationFragment.n0(iVar != null ? iVar.d() : null).N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (z) {
                orderConfirmationFragment.f1();
            }
        } else if (z) {
            orderConfirmationFragment.f1();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(final OrderConfirmationFragment orderConfirmationFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.q0(it.getError()) || C1946s.o0(it.getError()) || C1946s.n0(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = orderConfirmationFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null)).N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.j0(it.getError()) || C1946s.k0(it.getError())) {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Y9.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return OrderConfirmationFragment.V0(it, orderConfirmationFragment, (Y.a) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: Y9.v
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.W0(this.a, yB);
                }
            });
            yB.N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.t0(it.getError())) {
            Y.Companion companion2 = Y.INSTANCE;
            Throwable error2 = it.getError();
            Context contextRequireContext2 = orderConfirmationFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            companion2.d(C1946s.h(error2, contextRequireContext2, false, null, 6, null)).N(orderConfirmationFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: Y9.w
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.X0(this.a);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: Y9.x
                @Override // Ka.a
                public final Object invoke() {
                    return OrderConfirmationFragment.Y0(this.a, it);
                }
            };
            Context contextRequireContext3 = orderConfirmationFragment.requireContext();
            C1346t.e(contextRequireContext3, "requireContext(...)");
            K.s(contextRequireContext3, it.getError(), aVar, aVar2, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(B8.b bVar, OrderConfirmationFragment orderConfirmationFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = orderConfirmationFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(OrderConfirmationFragment orderConfirmationFragment, Y y) {
        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().o(), orderConfirmationFragment.D0().x(), orderConfirmationFragment.D0().n(O7.U.c)}, null, null, 6, null);
        P1.d.a(y).U(R.id.photoListFragment, false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(OrderConfirmationFragment orderConfirmationFragment) {
        if (orderConfirmationFragment.E0().Z2().e() == null) {
            P1.d.a(orderConfirmationFragment).R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(OrderConfirmationFragment orderConfirmationFragment, B8.b bVar) {
        p066w8.d dVarB0 = orderConfirmationFragment.B0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarB0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(OrderConfirmationFragment orderConfirmationFragment) {
        if (orderConfirmationFragment.E0().a3().e() == O7.U.c) {
            List listK = (List) orderConfirmationFragment.E0().v3().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            if (listK == null || !listK.isEmpty()) {
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    if (C1346t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().k0()}, null, null, 6, null);
                        break;
                    }
                }
            }
        }
        if (orderConfirmationFragment.y0().getFromReorder() || orderConfirmationFragment.y0().getFromOrderComplete()) {
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().o()}, null, null, 6, null);
        }
        if (orderConfirmationFragment.y0().getFromOrderComplete()) {
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{C1741h3.a0(orderConfirmationFragment.D0(), false, 1, null)}, u.FULL_SCREEN, null, 4, null);
        }
        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().k(1), orderConfirmationFragment.D0().B(), orderConfirmationFragment.D0().u(), orderConfirmationFragment.D0().n(O7.U.c), orderConfirmationFragment.D0().w(), orderConfirmationFragment.D0().x()}, null, null, 6, null);
        P1.d.a(orderConfirmationFragment).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(OrderConfirmationFragment orderConfirmationFragment) {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = orderConfirmationFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        orderConfirmationFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(OrderConfirmationFragment orderConfirmationFragment) {
        P1.d.a(orderConfirmationFragment).M(R.id.action_orderConfirmationFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(false, false, true, 3, null).c());
        p066w8.d dVarB0 = orderConfirmationFragment.B0();
        C1741h3 c1741h3D0 = orderConfirmationFragment.D0();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.g;
        p066w8.d.c(dVarB0, new ActionCreate[]{c1741h3D0.g0(photoPaymentMethodEnum)}, null, null, 6, null);
        PaymentOptionsRadioGroupView.g(orderConfirmationFragment.A0().E, photoPaymentMethodEnum, false, 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(OrderConfirmationFragment orderConfirmationFragment, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, PhotoPaymentMethodEnum paymentMethod) {
        C1346t.f(paymentMethod, "paymentMethod");
        if (orderConfirmationFragment.E0().a3().e() == O7.U.b && paymentMethod == PhotoPaymentMethodEnum.j) {
            return G.a;
        }
        CreditCardResponse creditCardResponse = (CreditCardResponse) orderConfirmationFragment.E0().K2().e();
        boolean z = creditCardResponse != null && C1938o.a(creditCardResponse);
        boolean z2 = orderConfirmationFragment.E0().s3().e() != null;
        if (paymentMethod == PhotoPaymentMethodEnum.c && !z) {
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().B()}, null, null, 6, null);
            paymentOptionsRadioGroupView.h();
            CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
            Context contextRequireContext = orderConfirmationFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            orderConfirmationFragment.startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1);
        } else if (paymentMethod != PhotoPaymentMethodEnum.g || z2) {
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().g0(paymentMethod)}, null, null, 6, null);
        } else {
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().B()}, null, null, 6, null);
            paymentOptionsRadioGroupView.h();
            P1.d.a(orderConfirmationFragment).M(R.id.action_orderConfirmationFragment_to_convenienceStoreFragment, new ConvenienceStoreFragmentArgs(true, false, true, 2, null).c());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(OrderConfirmationFragment orderConfirmationFragment) {
        PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = orderConfirmationFragment.A0().E;
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.j;
        PaymentOptionsRadioGroupView.g(paymentOptionsRadioGroupView, photoPaymentMethodEnum, false, 2, null);
        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().g0(photoPaymentMethodEnum), orderConfirmationFragment.D0().n(O7.U.c)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(OrderConfirmationFragment orderConfirmationFragment) {
        Object objE = orderConfirmationFragment.E0().a3().e();
        O7.U u = O7.U.b;
        if (objE != u) {
            CreditCardResponse creditCardResponse = (CreditCardResponse) orderConfirmationFragment.E0().K2().e();
            p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().g0((creditCardResponse == null || !C1938o.a(creditCardResponse)) ? null : PhotoPaymentMethodEnum.c), orderConfirmationFragment.D0().n(u)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderConfirmationFragmentArgs f0(OrderConfirmationFragment orderConfirmationFragment) {
        OrderConfirmationFragmentArgs.Companion companion = OrderConfirmationFragmentArgs.INSTANCE;
        Bundle arguments = orderConfirmationFragment.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final void f1() {
        PhotoPaymentMethodEnum photoPaymentMethodEnum;
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) E0().c3().e();
        String strAn = photoOrderRegistResponse != null ? photoOrderRegistResponse.an() : null;
        O7.U u = (O7.U) E0().a3().e();
        if (u == null) {
            return;
        }
        Integer num = (Integer) E0().F2().e();
        int iIntValue = num != null ? num.intValue() : 0;
        List<PhotoItem> list = (List) E0().v3().e();
        if (list == null || (photoPaymentMethodEnum = (PhotoPaymentMethodEnum) E0().u3().e()) == null) {
            return;
        }
        p066w8.d.c(B0(), new ActionCreate[]{D0().W(strAn, u, iIntValue, list, photoPaymentMethodEnum)}, u.FULL_SCREEN, null, 4, null);
    }

    private final void g0(boolean isVisible) {
        FrameLayout orderDetailLayout = A0().D;
        C1346t.e(orderDetailLayout, "orderDetailLayout");
        orderDetailLayout.setVisibility(isVisible ? 0 : 8);
        TextView textPaymentMethods = A0().G;
        C1346t.e(textPaymentMethods, "textPaymentMethods");
        textPaymentMethods.setVisibility(isVisible ? 0 : 8);
        PaymentOptionsRadioGroupView paymentOptionsRadioGroup = A0().E;
        C1346t.e(paymentOptionsRadioGroup, "paymentOptionsRadioGroup");
        paymentOptionsRadioGroup.setVisibility(isVisible ? 0 : 8);
        TextView nextStep = A0().A;
        C1346t.e(nextStep, "nextStep");
        nextStep.setVisibility(isVisible ? 0 : 8);
    }

    private final C0587c h0() {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        C0587c c0587c = new C0587c(contextRequireContext, null, 2, null);
        Integer num = (Integer) E0().H2().e();
        c0587c.setSumPrice(num != null ? num.intValue() : 0);
        Integer num2 = (Integer) E0().G2().e();
        c0587c.setSamePriceRemainingCount(num2 != null ? num2.intValue() : 0);
        Integer num3 = (Integer) E0().F2().e();
        c0587c.setProductSetCount(num3 != null ? num3.intValue() : 1);
        c0587c.setMinusIsEnabled(c0587c.getProductSetCount() > 1);
        c0587c.setPlusIsEnabled(c0587c.getProductSetCount() < 99);
        String str = (String) E0().E2().e();
        if (str == null) {
            str = "";
        }
        c0587c.setCdImage(str);
        c0587c.setProductNoticeDisplayed(!y0().getFromReorder());
        c0587c.setOnClickMinus(new Ka.a() { // from class: Y9.r
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.i0(this.a);
            }
        });
        c0587c.setOnClickPlus(new Ka.a() { // from class: Y9.s
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.j0(this.a);
            }
        });
        return c0587c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(OrderConfirmationFragment orderConfirmationFragment) {
        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().m0()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(OrderConfirmationFragment orderConfirmationFragment) {
        p066w8.d.c(orderConfirmationFragment.B0(), new ActionCreate[]{orderConfirmationFragment.D0().g()}, null, null, 6, null);
        return G.a;
    }

    private final C0588d m0() {
        boolean z;
        String string;
        List list = (List) E0().v3().e();
        int size = list != null ? list.size() : 0;
        List list2 = (List) E0().v3().e();
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (C1346t.a(((PhotoItem) it.next()).getBoughtDownLoad(), Boolean.TRUE)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Integer num = (Integer) E0().Q2().e();
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) E0().S2().e();
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (size > 70) {
            string = requireContext().getString(R.string.label_photo_order_over);
        } else {
            string = z ? requireContext().getString(R.string.label_photo_duplicate_error) : null;
        }
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        C0588d c0588d = new C0588d(contextRequireContext, null, 2, null);
        c0588d.setSumPrice(iIntValue);
        c0588d.setDownloadableSizeSamePrice(iIntValue2);
        c0588d.G(size, string);
        return c0588d;
    }

    private final Y n0(List<? extends S9.G> errors) {
        final String strV0;
        if (errors == null || (strV0 = C1321q.v0(errors, "\n", null, null, 0, null, new Ka.l() { // from class: Y9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.o0(this.a, (S9.G) obj);
            }
        }, 30, null)) == null) {
            strV0 = "";
        }
        final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Y9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.p0(strV0, this, (Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: Y9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.q0(this.a, yB, (String) obj);
            }
        });
        return yB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o0(OrderConfirmationFragment orderConfirmationFragment, S9.G error) {
        C1346t.f(error, "error");
        String string = orderConfirmationFragment.getString(error.getMessageRes());
        C1346t.e(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(String str, OrderConfirmationFragment orderConfirmationFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.c(true);
        build.f(str);
        build.h(true);
        String string = orderConfirmationFragment.getString(R.string.label_photo_address_edit);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(final OrderConfirmationFragment orderConfirmationFragment, final Y y, String it) {
        C1346t.f(it, "it");
        l0.a.b(orderConfirmationFragment.new b(), new Ka.a() { // from class: Y9.C
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.r0(this.a, y);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(OrderConfirmationFragment orderConfirmationFragment, Y y) {
        Context contextRequireContext = y.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        orderConfirmationFragment.F0(contextRequireContext, orderConfirmationFragment.C0());
        return G.a;
    }

    private final Y s0() {
        return Y.INSTANCE.b(new Ka.l() { // from class: Y9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.u0(this.a, (Y.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(OrderConfirmationFragment orderConfirmationFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.c(true);
        build.f(orderConfirmationFragment.getString(R.string.label_photo_require_user_information_to_make_purchase));
        return G.a;
    }

    private final C0587c v0() {
        FrameLayout orderDetailLayout = A0().D;
        C1346t.e(orderDetailLayout, "orderDetailLayout");
        j jVarY = m.y(W.a(orderDetailLayout), d.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (C0587c) m.C(jVarY);
    }

    private final C0588d x0() {
        FrameLayout orderDetailLayout = A0().D;
        C1346t.e(orderDetailLayout, "orderDetailLayout");
        j jVarY = m.y(W.a(orderDetailLayout), e.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return (C0588d) m.C(jVarY);
    }

    private final OrderConfirmationFragmentArgs y0() {
        return (OrderConfirmationFragmentArgs) this.args.getValue();
    }

    public final L5 A0() {
        L5 l5 = this.binding;
        if (l5 != null) {
            return l5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d B0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U C0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 D0() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore E0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void F0(Context context, U u) {
        InterfaceC1284h0.b.b(this, context, u);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void N0(TokenCallbackData tokenCallbackData) {
        InterfaceC1284h0.b.c(this, tokenCallbackData);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void W(UpdateProfileCallbackData data) {
        C1346t.f(data, "data");
        List<String> listA = InterfaceC1284h0.INSTANCE.a();
        if (listA == null || !listA.isEmpty()) {
            for (String str : listA) {
                OneIDError error = data.getError();
                if (C1346t.a(str, error != null ? error.getCode() : null)) {
                    Context contextRequireContext = requireContext();
                    C1346t.e(contextRequireContext, "requireContext(...)");
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    C1346t.e(childFragmentManager, "getChildFragmentManager(...)");
                    h1(contextRequireContext, childFragmentManager);
                    return;
                }
            }
        }
    }

    public final void g1(L5 l5) {
        C1346t.f(l5, "<set-?>");
        this.binding = l5;
    }

    public void h1(Context context, FragmentManager fragmentManager) {
        InterfaceC1284h0.b.h(this, context, fragmentManager);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void j(TokenCallbackData tokenCallbackData) {
        InterfaceC1284h0.b.e(this, tokenCallbackData);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<O7.U> liveDataA3 = E0().a3();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA3, viewLifecycleOwner, new Ka.l() { // from class: Y9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.G0(this.a, (O7.U) obj);
            }
        });
        LiveData<Integer> liveDataQ2 = E0().Q2();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataQ2, viewLifecycleOwner2, new Ka.l() { // from class: Y9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.H0(this.a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataS2 = E0().S2();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS2, viewLifecycleOwner3, new Ka.l() { // from class: Y9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.I0(this.a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataF2 = E0().F2();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF2, viewLifecycleOwner4, new Ka.l() { // from class: Y9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.J0(this.a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataH2 = E0().H2();
        androidx.lifecycle.m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH2, viewLifecycleOwner5, new Ka.l() { // from class: Y9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.K0(this.a, ((Integer) obj).intValue());
            }
        });
        LiveData<Integer> liveDataG2 = E0().G2();
        androidx.lifecycle.m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG2, viewLifecycleOwner6, new Ka.l() { // from class: Y9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.L0(this.a, (Integer) obj);
            }
        });
        LiveData<String> liveDataE2 = E0().E2();
        androidx.lifecycle.m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE2, viewLifecycleOwner7, new Ka.l() { // from class: Y9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.M0(this.a, (String) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = E0().K2();
        androidx.lifecycle.m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK2, viewLifecycleOwner8, new Ka.l() { // from class: Y9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.O0(this.a, (CreditCardResponse) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = E0().u3();
        androidx.lifecycle.m viewLifecycleOwner9 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataU3, viewLifecycleOwner9, new Ka.l() { // from class: Y9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.P0(this.a, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = E0().s3();
        androidx.lifecycle.m viewLifecycleOwner10 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS3, viewLifecycleOwner10, new Ka.l() { // from class: Y9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.Q0(this.a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData liveDataK = C1960z0.k(E0().a3(), E0().v3(), E0().u3());
        androidx.lifecycle.m viewLifecycleOwner11 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK, viewLifecycleOwner11, new Ka.l() { // from class: Y9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.R0(this.a, (p079za.v) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(E0().c3());
        androidx.lifecycle.m viewLifecycleOwner12 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner12, new Ka.l() { // from class: Y9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.S0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(E0().C2());
        androidx.lifecycle.m viewLifecycleOwner13 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner13, new Ka.l() { // from class: Y9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.T0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = E0().a();
        androidx.lifecycle.m viewLifecycleOwner14 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner14, new Ka.l() { // from class: Y9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.U0(this.a, (B8.b) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode != -1) {
                CreditCardResponse creditCardResponse = (CreditCardResponse) E0().K2().e();
                if (creditCardResponse != null && C1938o.a(creditCardResponse)) {
                    p066w8.d.c(B0(), new ActionCreate[]{D0().g0(PhotoPaymentMethodEnum.c)}, null, null, 6, null);
                    return;
                } else {
                    A0().E.h();
                    p066w8.d.c(B0(), new ActionCreate[]{D0().B()}, null, null, 6, null);
                    return;
                }
            }
            A0().F.setScrollY(0);
            Boolean boolValueOf = data != null ? Boolean.valueOf(data.getBooleanExtra("key_result_credit_card_info_exists", false)) : null;
            p066w8.d.c(B0(), new ActionCreate[]{D0().S()}, null, null, 6, null);
            if (!C1346t.a(boolValueOf, Boolean.TRUE)) {
                A0().E.h();
                p066w8.d.c(B0(), new ActionCreate[]{D0().B()}, null, null, 6, null);
            } else {
                PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = A0().E;
                PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.c;
                paymentOptionsRadioGroupView.f(photoPaymentMethodEnum, false);
                p066w8.d.c(B0(), new ActionCreate[]{D0().g0(photoPaymentMethodEnum)}, null, null, 6, null);
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        p066w8.d.c(B0(), new ActionCreate[]{D0().y(), D0().V(), D0().S(), D0().g0((y0().getFromReorder() || y0().getFromOrderComplete() || y0().getFromOrderCompleteCdBuyButton()) ? null : PhotoPaymentMethodEnum.j), D0().z()}, u.FULL_SCREEN, null, 4, null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        g1((L5) androidx.databinding.f.e(inflater, R.layout.fragment_order_confirmation, container, false));
        C0().w1("Onlinephoto_Order_Confirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.p1);
        return A0().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        String string = getString(R.string.label_photo_recommended_buy_movie);
        C1346t.e(string, "getString(...)");
        TextView labelOnlinePhotoRecommendedBuy = A0().y;
        C1346t.e(labelOnlinePhotoRecommendedBuy, "labelOnlinePhotoRecommendedBuy");
        d1.a(labelOnlinePhotoRecommendedBuy, string);
        TextView labelOnlinePhotoRecommendedBuy2 = A0().y;
        C1346t.e(labelOnlinePhotoRecommendedBuy2, "labelOnlinePhotoRecommendedBuy");
        labelOnlinePhotoRecommendedBuy2.setVisibility(this.isJapanese ? 0 : 8);
        OlcToolbar toolbar = A0().I;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        final PaymentOptionsRadioGroupView paymentOptionsRadioGroupView = A0().E;
        paymentOptionsRadioGroupView.setSaveEnabled(false);
        paymentOptionsRadioGroupView.setPhotoCategory(O7.U.c);
        paymentOptionsRadioGroupView.setOnClickCardChange(new Ka.a() { // from class: Y9.k
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.a1(this.a);
            }
        });
        paymentOptionsRadioGroupView.setOnClickConvenienceStoreChange(new Ka.a() { // from class: Y9.l
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.b1(this.a);
            }
        });
        paymentOptionsRadioGroupView.setOnSelectPaymentMethod(new Ka.l() { // from class: Y9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderConfirmationFragment.c1(this.a, paymentOptionsRadioGroupView, (PhotoPaymentMethodEnum) obj);
            }
        });
        A0().B.h(new Ka.a() { // from class: Y9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.d1(this.a);
            }
        }, new Ka.a() { // from class: Y9.o
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.e1(this.a);
            }
        });
        TextView nextStep = A0().A;
        C1346t.e(nextStep, "nextStep");
        nextStep.setOnClickListener(new g(nextStep, this));
        U7.G.a(this, new Ka.a() { // from class: Y9.q
            @Override // Ka.a
            public final Object invoke() {
                return OrderConfirmationFragment.Z0(this.a);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.InterfaceC1284h0
    public void t0(UpdateProfileCallbackData updateProfileCallbackData) {
        InterfaceC1284h0.b.f(this, updateProfileCallbackData);
    }
}
