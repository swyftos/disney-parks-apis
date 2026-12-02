package jp.tokyodisneyresort.portalapp.ui.photo.orderfixing;

import G7.O;
import G7.v;
import L8.Y;
import O7.t;
import U7.C1938o;
import U7.C1946s;
import U7.C1960z0;
import U7.H0;
import U7.I0;
import U7.c1;
import U7.d1;
import U7.q1;
import U7.y0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LiveData;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.k;
import com.android.billingclient.api.l;
import com.android.billingclient.api.m;
import com.android.billingclient.api.n;
import com.android.billingclient.api.o;
import com.android.billingclient.api.p;
import com.android.billingclient.api.q;
import com.android.billingclient.api.r;
import f8.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.photo.authorize.AuthorizeWebViewFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentMethodsChangeFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.orderfixing.OrderFixingFragment;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p068wa.C1640c;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.P5;

/* JADX INFO: compiled from: OrderFixingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0007*\u0002\u0088\u0001\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008d\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010\u0003J#\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010'J\u0019\u00101\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J-\u00108\u001a\u0004\u0018\u0001072\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u0001052\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u0002072\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b=\u00102J)\u0010B\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000bH\u0016¢\u0006\u0004\bD\u0010\u0003R\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020n0m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008e\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "paymentMethod", "", "totalAmountLimit", "LL8/Y;", "Q0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;I)LL8/Y;", "Lza/G;", "N1", "Lcom/android/billingclient/api/Purchase;", "purchase", "T1", "(Lcom/android/billingclient/api/Purchase;)V", "", "orderUniqueId", "LG7/O;", "userInfo", "Lf8/i;", "billingAddress", "shippingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBand", "emailAddress", "Q1", "(Ljava/lang/String;LG7/O;Lf8/i;Lf8/i;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;Ljava/lang/String;)V", "d2", "i2", "P0", "V1", "P1", "X0", "U1", "", "entered", "R0", "(Z)V", "g2", "visible", "entry", "X1", "(ZZ)V", "enable", "c2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lx7/P5;", "b", "Lx7/P5;", "S0", "()Lx7/P5;", "W1", "(Lx7/P5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "T0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "W0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "V0", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "U0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "", "Lcom/android/billingclient/api/l;", "g", "Ljava/util/List;", "productDetailsList", "Lcom/android/billingclient/api/b;", "h", "Lcom/android/billingclient/api/b;", "billingClient", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "billingServiceReconnectHandler", "j", "Lcom/android/billingclient/api/Purchase;", "latestPurchase", "k", "Z", "isStartedPurchaseFlow", "Lcom/android/billingclient/api/o;", "l", "Lcom/android/billingclient/api/o;", "purchasesUpdatedListener", "", "m", "J", "reconnectMilliseconds", "jp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c", "n", "Ljp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c;", "billingClientStateListener", "o", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OrderFixingFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public P5 binding;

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
    private List<l> productDetailsList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private com.android.billingclient.api.b billingClient;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Handler billingServiceReconnectHandler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Purchase latestPurchase;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isStartedPurchaseFlow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final o purchasesUpdatedListener = new o() { // from class: Z9.i
        public final void a(com.android.billingclient.api.g gVar, List list) {
            OrderFixingFragment.I1(this.a, gVar, list);
        }
    };

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long reconnectMilliseconds = 1000;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final c billingClientStateListener = new c();

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
            int[] iArr2 = new int[O7.U.values().length];
            try {
                iArr2[O7.U.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[O7.U.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c", "Lcom/android/billingclient/api/d;", "Lza/G;", "d", "()V", "Lcom/android/billingclient/api/g;", "billingResult", "a", "(Lcom/android/billingclient/api/g;)V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements com.android.billingclient.api.d {
        c() {
        }

        private final void d() {
            Handler handler = OrderFixingFragment.this.billingServiceReconnectHandler;
            if (handler == null) {
                C1346t.w("billingServiceReconnectHandler");
                handler = null;
            }
            final OrderFixingFragment orderFixingFragment = OrderFixingFragment.this;
            handler.postDelayed(new Runnable() { // from class: Z9.Y
                @Override // java.lang.Runnable
                public final void run() {
                    OrderFixingFragment.c.e(orderFixingFragment, this);
                }
            }, OrderFixingFragment.this.reconnectMilliseconds);
            OrderFixingFragment orderFixingFragment2 = OrderFixingFragment.this;
            orderFixingFragment2.reconnectMilliseconds = Math.min(orderFixingFragment2.reconnectMilliseconds * ((long) 2), 900000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(OrderFixingFragment orderFixingFragment, c cVar) {
            com.android.billingclient.api.b bVar = orderFixingFragment.billingClient;
            if (bVar == null) {
                C1346t.w("billingClient");
                bVar = null;
            }
            bVar.g(cVar);
        }

        public void a(com.android.billingclient.api.g billingResult) {
            C1346t.f(billingResult, "billingResult");
            OrderFixingFragment.this.reconnectMilliseconds = 1000L;
            if (billingResult.c() == 0) {
                OrderFixingFragment.this.N1();
            }
        }

        public void b() {
            d();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(OrderFixingFragment.this).M(R.id.action_orderFixingFragment_to_paymentMethodsChangeFragment, new PaymentMethodsChangeFragmentArgs((PhotoPaymentMethodEnum) OrderFixingFragment.this.W0().u3().e(), true).c());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(OrderFixingFragment.this).L(R.id.action_orderFixingFragment_to_deliveryDestinationFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(OrderFixingFragment.this).L(R.id.action_orderFixingFragment_to_deliveryTimeFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderFixingFragment.this.R0(false);
            P1.d.a(OrderFixingFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ OrderFixingFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ h b;

            public a(View view, h hVar) {
                this.a = view;
                this.b = hVar;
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

        public h(View view, OrderFixingFragment orderFixingFragment) {
            this.a = view;
            this.b = orderFixingFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            String strAn;
            f8.i iVar;
            f8.i iVar2;
            PhotoDeliveryTimeBand photoDeliveryTimeBand;
            O7.U u;
            com.android.billingclient.api.b bVar = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            PhotoPaymentMethodEnum photoPaymentMethodEnum = (PhotoPaymentMethodEnum) this.b.W0().u3().e();
            PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) this.b.W0().c3().e();
            if (photoOrderRegistResponse == null || (strAn = photoOrderRegistResponse.an()) == null) {
                return;
            }
            int iEn = photoOrderRegistResponse.en();
            int iFn = photoOrderRegistResponse.fn();
            O o = (O) this.b.W0().z3().e();
            if (o == null || (iVar = (f8.i) this.b.W0().C2().e()) == null || (iVar2 = (f8.i) this.b.W0().w3().e()) == null || (photoDeliveryTimeBand = (PhotoDeliveryTimeBand) this.b.W0().t3().e()) == null || (u = (O7.U) this.b.W0().a3().e()) == null) {
                return;
            }
            if (photoPaymentMethodEnum != null && I0.b(photoPaymentMethodEnum) && iEn > iFn) {
                this.b.Q0(photoPaymentMethodEnum, iFn).N(this.b.getChildFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
            int i = b.b[u.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                com.android.billingclient.api.b bVar2 = this.b.billingClient;
                if (bVar2 == null) {
                    C1346t.w("billingClient");
                } else {
                    bVar = bVar2;
                }
                bVar.f(r.a().b("inapp").a(), this.b.new i());
                return;
            }
            switch (photoPaymentMethodEnum == null ? -1 : b.a[photoPaymentMethodEnum.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    CreditCardResponse creditCardResponse = (CreditCardResponse) this.b.W0().K2().e();
                    if (!(creditCardResponse != null ? C1938o.b(creditCardResponse) : false)) {
                        this.b.d2();
                        return;
                    }
                    if ((this.b.S0().Q.getText().length() == 0) || this.b.S0().Q.getText().length() >= 255) {
                        this.b.g2();
                        return;
                    } else {
                        OrderFixingFragment orderFixingFragment = this.b;
                        orderFixingFragment.Q1(strAn, o, iVar, iVar2, photoDeliveryTimeBand, orderFixingFragment.S0().Q.getText());
                        return;
                    }
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                case 3:
                case 4:
                    OrderFixingFragment.R1(this.b, strAn, o, iVar, iVar2, photoDeliveryTimeBand, null, 32, null);
                    return;
                case 5:
                case 6:
                case 7:
                    p066w8.d.c(this.b.T0(), new ActionCreate[]{this.b.V0().P(strAn, o, iVar, iVar2, photoDeliveryTimeBand, photoPaymentMethodEnum == PhotoPaymentMethodEnum.g ? (PhotoPaymentConvenienceStore) this.b.W0().s3().e() : null)}, u.FULL_SCREEN, null, 4, null);
                    return;
                default:
                    Y.Companion companion = Y.INSTANCE;
                    String string = this.b.getString(R.string.label_online_photo_payment_method_none_notice);
                    C1346t.e(string, "getString(...)");
                    companion.d(string).N(this.b.getChildFragmentManager(), "OlcBlurDialogFragment");
                    return;
            }
        }
    }

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class i implements n {

        /* JADX INFO: compiled from: OrderFixingFragment.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class a implements com.android.billingclient.api.i {
            final /* synthetic */ OrderFixingFragment a;

            a(OrderFixingFragment orderFixingFragment) {
                this.a = orderFixingFragment;
            }

            public final void a(com.android.billingclient.api.g billingResultConsume, String purchaseToken) {
                C1346t.f(billingResultConsume, "billingResultConsume");
                C1346t.f(purchaseToken, "purchaseToken");
                if (billingResultConsume.c() == 0) {
                    Purchase purchase = this.a.latestPurchase;
                    if (C1346t.a(purchaseToken, purchase != null ? purchase.e() : null)) {
                        P1.d.a(this.a).L(R.id.action_orderFixingFragment_to_orderCompleteFragment);
                    } else {
                        this.a.X0();
                    }
                }
            }
        }

        i() {
        }

        public final void a(com.android.billingclient.api.g billingResult, List<Purchase> purchases) {
            Object next;
            String strA;
            C1346t.f(billingResult, "billingResult");
            C1346t.f(purchases, "purchases");
            if (billingResult.c() == 0) {
                if (purchases.isEmpty()) {
                    OrderFixingFragment.this.X0();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : purchases) {
                    if (((Purchase) obj).c() == 1) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                Object obj2 = null;
                com.android.billingclient.api.b bVar = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long jD = ((Purchase) next).d();
                        do {
                            Object next2 = it.next();
                            long jD2 = ((Purchase) next2).d();
                            if (jD > jD2) {
                                next = next2;
                                jD = jD2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Purchase purchase = (Purchase) next;
                if (purchase != null) {
                    OrderFixingFragment orderFixingFragment = OrderFixingFragment.this;
                    if (purchase.g()) {
                        com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(purchase.e()).a();
                        C1346t.e(hVarA, "build(...)");
                        com.android.billingclient.api.b bVar2 = orderFixingFragment.billingClient;
                        if (bVar2 == null) {
                            C1346t.w("billingClient");
                        } else {
                            bVar = bVar2;
                        }
                        bVar.a(hVarA, new a(orderFixingFragment));
                        return;
                    }
                    orderFixingFragment.latestPurchase = purchase;
                    p066w8.d dVarT0 = orderFixingFragment.T0();
                    C1741h3 c1741h3V0 = orderFixingFragment.V0();
                    Object obj3 = purchase.b().get(0);
                    C1346t.e(obj3, "get(...)");
                    String strE = purchase.e();
                    C1346t.e(strE, "getPurchaseToken(...)");
                    p066w8.d.c(dVarT0, new ActionCreate[]{c1741h3V0.Y((String) obj3, strE)}, u.FULL_SCREEN, null, 4, null);
                    return;
                }
                OrderFixingFragment orderFixingFragment2 = OrderFixingFragment.this;
                for (Object obj4 : purchases) {
                    Object obj5 = ((Purchase) obj4).b().get(0);
                    PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) orderFixingFragment2.W0().Z2().e();
                    if (photoMasterResponse != null) {
                        List list = (List) orderFixingFragment2.W0().v3().e();
                        strA = H0.a(photoMasterResponse, list != null ? list.size() : 0);
                    } else {
                        strA = null;
                    }
                    if (C1346t.a(obj5, strA)) {
                        obj2 = obj4;
                        break;
                    }
                }
                Purchase purchase2 = (Purchase) obj2;
                if (purchase2 == null) {
                    orderFixingFragment2.X0();
                    return;
                }
                orderFixingFragment2.latestPurchase = purchase2;
                p066w8.d dVarT1 = orderFixingFragment2.T0();
                C1741h3 c1741h3V1 = orderFixingFragment2.V0();
                Object obj6 = purchase2.b().get(0);
                C1346t.e(obj6, "get(...)");
                String strE2 = purchase2.e();
                C1346t.e(strE2, "getPurchaseToken(...)");
                p066w8.d.c(dVarT1, new ActionCreate[]{c1741h3V1.Y((String) obj6, strE2)}, u.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(OrderFixingFragment orderFixingFragment) {
        p066w8.d.c(orderFixingFragment.T0(), new ActionCreate[]{orderFixingFragment.V0().x()}, null, null, 6, null);
        orderFixingFragment.P0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B1(final OrderFixingFragment orderFixingFragment, final String it) {
        C1346t.f(it, "it");
        final O o = (O) orderFixingFragment.W0().z3().e();
        if (o == null) {
            return G.a;
        }
        final f8.i iVar = (f8.i) orderFixingFragment.W0().C2().e();
        if (iVar == null) {
            return G.a;
        }
        final Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase == null) {
            return G.a;
        }
        s sVar = s.a;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        sVar.f(contextRequireContext, new Ka.a() { // from class: Z9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.C1(this.a, it, o, iVar, purchase);
            }
        }, new Ka.a() { // from class: Z9.o
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.D1();
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C1(OrderFixingFragment orderFixingFragment, String str, O o, f8.i iVar, Purchase purchase) {
        orderFixingFragment.requireActivity().getIntent().putExtra("key_from_pending_purchase", true);
        p066w8.d dVarT0 = orderFixingFragment.T0();
        C1741h3 c1741h3V0 = orderFixingFragment.V0();
        String strE = purchase.e();
        C1346t.e(strE, "getPurchaseToken(...)");
        Object obj = purchase.b().get(0);
        C1346t.e(obj, "get(...)");
        dVarT0.b(new ActionCreate[]{c1741h3V0.Q(str, o, iVar, strE, (String) obj)}, u.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E1(OrderFixingFragment orderFixingFragment, v it) {
        String strAn;
        String strA;
        C1346t.f(it, "it");
        Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase == null) {
            return G.a;
        }
        if (it.c() == O7.u.b && it.b() == t.b && it.a() == O7.s.c) {
            com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(purchase.e()).a();
            C1346t.e(hVarA, "build(...)");
            com.android.billingclient.api.b bVar = orderFixingFragment.billingClient;
            if (bVar == null) {
                C1346t.w("billingClient");
                bVar = null;
            }
            bVar.a(hVarA, new com.android.billingclient.api.i() { // from class: Z9.k
                public final void a(com.android.billingclient.api.g gVar, String str) {
                    OrderFixingFragment.F1(gVar, str);
                }
            });
            orderFixingFragment.X0();
        } else {
            if (it.c() != O7.u.c) {
                List list = (List) orderFixingFragment.W0().v3().e();
                if (list == null) {
                    return G.a;
                }
                int size = list.size();
                O o = (O) orderFixingFragment.W0().z3().e();
                if (o == null) {
                    return G.a;
                }
                f8.i iVar = (f8.i) orderFixingFragment.W0().C2().e();
                if (iVar == null) {
                    return G.a;
                }
                PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) orderFixingFragment.W0().c3().e();
                if (photoOrderRegistResponse == null || (strAn = photoOrderRegistResponse.an()) == null) {
                    return G.a;
                }
                if (v7.f.a.H().contains(purchase.e())) {
                    PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) orderFixingFragment.W0().Z2().e();
                    if (photoMasterResponse == null || (strA = H0.a(photoMasterResponse, size)) == null) {
                        return G.a;
                    }
                    if (C1346t.a(purchase.b().get(0), strA)) {
                        p066w8.d dVarT0 = orderFixingFragment.T0();
                        C1741h3 c1741h3V0 = orderFixingFragment.V0();
                        String strE = purchase.e();
                        C1346t.e(strE, "getPurchaseToken(...)");
                        dVarT0.b(new ActionCreate[]{c1741h3V0.Q(strAn, o, iVar, strE, strA)}, u.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
                    } else {
                        orderFixingFragment.X0();
                    }
                } else if (it.c() == O7.u.d) {
                    Y.Companion companion = Y.INSTANCE;
                    String string = orderFixingFragment.getString(R.string.label_photo_pending_caution_description);
                    C1346t.e(string, "getString(...)");
                    companion.d(string).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    p066w8.d dVarT1 = orderFixingFragment.T0();
                    C1741h3 c1741h3V1 = orderFixingFragment.V0();
                    String strE2 = purchase.e();
                    C1346t.e(strE2, "getPurchaseToken(...)");
                    p066w8.d.c(dVarT1, new ActionCreate[]{c1741h3V1.X(strE2)}, null, "TAG_REQUEST_PENDING_PURCHASE", 2, null);
                }
                return G.a;
            }
            orderFixingFragment.X0();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(com.android.billingclient.api.g gVar, String str) {
        C1346t.f(gVar, "<unused var>");
        C1346t.f(str, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G G1(LinkTextView linkTextView, OrderFixingFragment orderFixingFragment) {
        C1346t.c(linkTextView);
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        q1.v(linkTextView, WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.x), false, null, 12, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G H1(LinkTextView linkTextView, OrderFixingFragment orderFixingFragment) {
        C1346t.c(linkTextView);
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        q1.v(linkTextView, WebViewActivity.Companion.b(companion, contextRequireContext, y0.a(O7.y0.w), false, null, 12, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(final OrderFixingFragment orderFixingFragment, com.android.billingclient.api.g billingResult, List list) {
        final Purchase purchase;
        String strA;
        C1346t.f(billingResult, "billingResult");
        if (billingResult.c() != 0) {
            Y.Companion companion = Y.INSTANCE;
            String string = orderFixingFragment.requireContext().getString(R.string.label_photo_purchase_failure);
            C1346t.e(string, "getString(...)");
            companion.d(string).N(orderFixingFragment.requireActivity().getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (orderFixingFragment.isStartedPurchaseFlow) {
            ArrayList arrayList = null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    Object obj2 = ((Purchase) obj).b().get(0);
                    PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) orderFixingFragment.W0().Z2().e();
                    if (photoMasterResponse != null) {
                        List list2 = (List) orderFixingFragment.W0().v3().e();
                        strA = H0.a(photoMasterResponse, list2 != null ? list2.size() : 0);
                    } else {
                        strA = null;
                    }
                    if (C1346t.a(obj2, strA)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList == null || (purchase = (Purchase) C1321q.n0(arrayList)) == null) {
                return;
            }
            orderFixingFragment.latestPurchase = purchase;
            if (S8.e.a.e()) {
                final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Z9.u
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return OrderFixingFragment.J1(this.a, (L8.Y.a) obj3);
                    }
                });
                yB.o(new Ka.l() { // from class: Z9.v
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return OrderFixingFragment.K1(yB, orderFixingFragment, purchase, (String) obj3);
                    }
                });
                yB.N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else {
                orderFixingFragment.T1(purchase);
            }
            orderFixingFragment.isStartedPurchaseFlow = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J1(OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R.string.label_photo_disability_dialog_description));
        String string = orderFixingFragment.getString(R.string.label_photo_disability_dialog_continue);
        C1346t.e(string, "getString(...)");
        Y.b bVar = Y.b.PRIMARY;
        build.a(string, bVar);
        String string2 = orderFixingFragment.getString(R.string.label_photo_disability_dialog_timeout);
        C1346t.e(string2, "getString(...)");
        build.a(string2, bVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K1(Y y, final OrderFixingFragment orderFixingFragment, final Purchase purchase, String it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, y.getString(R.string.label_photo_disability_dialog_continue))) {
            orderFixingFragment.T1(purchase);
        } else if (C1346t.a(it, y.getString(R.string.label_photo_disability_dialog_timeout))) {
            orderFixingFragment.V1();
            orderFixingFragment.latestPurchase = purchase;
            Context contextRequireContext = y.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.s(contextRequireContext, new UnavailableException(), new Ka.a() { // from class: Z9.P
                @Override // Ka.a
                public final Object invoke() {
                    return OrderFixingFragment.L1();
                }
            }, new Ka.a() { // from class: Z9.Q
                @Override // Ka.a
                public final Object invoke() {
                    return OrderFixingFragment.M1(this.a, purchase);
                }
            }, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M1(OrderFixingFragment orderFixingFragment, Purchase purchase) {
        orderFixingFragment.T1(purchase);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N1() {
        List<String> listK;
        ArrayList arrayList = new ArrayList();
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) W0().Z2().e();
        if (photoMasterResponse == null || (listK = H0.b(photoMasterResponse)) == null) {
            listK = C1321q.k();
        }
        Iterator<String> it = listK.iterator();
        while (it.hasNext()) {
            p.b bVarA = p.b.a().b(it.next()).c("inapp").a();
            C1346t.e(bVarA, "build(...)");
            arrayList.add(bVarA);
        }
        p.a aVarB = p.a().b(arrayList);
        C1346t.e(aVarB, "setProductList(...)");
        com.android.billingclient.api.b bVar = this.billingClient;
        if (bVar == null) {
            C1346t.w("billingClient");
            bVar = null;
        }
        bVar.e(aVarB.a(), new m() { // from class: Z9.j
            public final void a(com.android.billingclient.api.g gVar, com.android.billingclient.api.q qVar) {
                OrderFixingFragment.O1(this.a, gVar, qVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(OrderFixingFragment orderFixingFragment, com.android.billingclient.api.g billingResult, q queryProductDetailList) {
        C1346t.f(billingResult, "billingResult");
        C1346t.f(queryProductDetailList, "queryProductDetailList");
        if (billingResult.c() == 0) {
            orderFixingFragment.productDetailsList = queryProductDetailList.a();
        }
    }

    private final void P0() {
        p066w8.d.c(T0(), new ActionCreate[]{V0().o(), V0().x()}, null, null, 6, null);
        P1.d.a(this).U(R.id.photoListFragment, false);
    }

    private final void P1() {
        String strE;
        Purchase purchase = this.latestPurchase;
        if (purchase == null || (strE = purchase.e()) == null) {
            strE = "";
        }
        v7.f fVar = v7.f.a;
        List listE1 = C1321q.e1(fVar.H());
        listE1.remove(strE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE1) {
            if (!Ua.s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        fVar.b1(C1321q.b0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Y Q0(PhotoPaymentMethodEnum paymentMethod, int totalAmountLimit) {
        int i2 = totalAmountLimit % 10000;
        String string = getString(paymentMethod == PhotoPaymentMethodEnum.g ? R.string.label_online_photo_over_total_amount_limit_convenience_store : R.string.label_online_photo_over_total_amount_limit, new Object[]{c1.a(String.valueOf(totalAmountLimit / 10000)), i2 == 0 ? "" : c1.a(String.valueOf(i2))});
        C1346t.e(string, "getString(...)");
        return Y.INSTANCE.d(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q1(final String orderUniqueId, final O userInfo, final f8.i billingAddress, final f8.i shippingAddress, final PhotoDeliveryTimeBand deliveryTimeBand, final String emailAddress) {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        new C1640c(contextRequireContext).c(new Ka.p() { // from class: Z9.r
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OrderFixingFragment.S1(this.a, orderUniqueId, userInfo, billingAddress, shippingAddress, deliveryTimeBand, emailAddress, (String) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(boolean entered) {
        if (C1346t.a(Boolean.valueOf(entered), W0().T2().e())) {
            return;
        }
        p066w8.d.c(T0(), new ActionCreate[]{V0().I(entered)}, null, null, 6, null);
    }

    static /* synthetic */ void R1(OrderFixingFragment orderFixingFragment, String str, O o, f8.i iVar, f8.i iVar2, PhotoDeliveryTimeBand photoDeliveryTimeBand, String str2, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str2 = "";
        }
        orderFixingFragment.Q1(str, o, iVar, iVar2, photoDeliveryTimeBand, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S1(OrderFixingFragment orderFixingFragment, String str, O o, f8.i iVar, f8.i iVar2, PhotoDeliveryTimeBand photoDeliveryTimeBand, String str2, String userAgent, String accept) {
        C1346t.f(userAgent, "userAgent");
        C1346t.f(accept, "accept");
        p066w8.d.c(orderFixingFragment.T0(), new ActionCreate[]{orderFixingFragment.V0().O(str, o, iVar, iVar2, photoDeliveryTimeBand, accept, userAgent, str2)}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    private final void T1(Purchase purchase) {
        f8.i iVar;
        PhotoOrderRegistResponse photoOrderRegistResponse;
        String strAn;
        O o = (O) W0().z3().e();
        if (o == null || (iVar = (f8.i) W0().C2().e()) == null || (photoOrderRegistResponse = (PhotoOrderRegistResponse) W0().c3().e()) == null || (strAn = photoOrderRegistResponse.an()) == null) {
            return;
        }
        int iC = purchase.c();
        if (iC == 1) {
            p066w8.d dVarT0 = T0();
            C1741h3 c1741h3V0 = V0();
            String strE = purchase.e();
            C1346t.e(strE, "getPurchaseToken(...)");
            Object obj = purchase.b().get(0);
            C1346t.e(obj, "get(...)");
            dVarT0.b(new ActionCreate[]{c1741h3V0.Q(strAn, o, iVar, strE, (String) obj)}, u.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        } else if (iC == 2) {
            p066w8.d dVarT1 = T0();
            C1741h3 c1741h3V1 = V0();
            String strE2 = purchase.e();
            C1346t.e(strE2, "getPurchaseToken(...)");
            dVarT1.b(new ActionCreate[]{c1741h3V1.b0(strAn, strE2)}, u.FULL_SCREEN, "TAG_REQUEST_REGISTER_PENDING_PURCHASE");
        }
        this.latestPurchase = purchase;
    }

    private final void U1() {
        T0().b(new ActionCreate[]{V0().T()}, u.FULL_SCREEN, "error_tag_credit_card_email");
    }

    private final void V1() {
        String strE;
        Purchase purchase = this.latestPurchase;
        if (purchase == null || (strE = purchase.e()) == null) {
            strE = "";
        }
        v7.f fVar = v7.f.a;
        List listE1 = C1321q.e1(fVar.H());
        listE1.add(strE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE1) {
            if (!Ua.s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        fVar.b1(C1321q.b0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X0() {
        String strA;
        Object next;
        this.isStartedPurchaseFlow = true;
        List list = (List) W0().v3().e();
        if (list != null) {
            int size = list.size();
            PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) W0().Z2().e();
            if (photoMasterResponse == null || (strA = H0.a(photoMasterResponse, size)) == null) {
                return;
            }
            List<l> list2 = this.productDetailsList;
            com.android.billingclient.api.b bVar = null;
            if (list2 == null) {
                C1346t.w("productDetailsList");
                list2 = null;
            }
            Iterator<T> it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1346t.a(((l) next).c(), strA));
            l lVar = (l) next;
            if (lVar == null) {
                return;
            }
            com.android.billingclient.api.f fVarA = com.android.billingclient.api.f.a().b(C1321q.e(com.android.billingclient.api.f.b.a().b(lVar).a())).a();
            C1346t.e(fVarA, "build(...)");
            com.android.billingclient.api.b bVar2 = this.billingClient;
            if (bVar2 == null) {
                C1346t.w("billingClient");
            } else {
                bVar = bVar2;
            }
            bVar.c(requireActivity(), fVarA);
        }
    }

    private final void X1(boolean visible, boolean entry) {
        ConstraintLayout emailAddress = S0().O;
        C1346t.e(emailAddress, "emailAddress");
        emailAddress.setVisibility(visible ? 0 : 8);
        TextView emailAddressTitle = S0().R;
        C1346t.e(emailAddressTitle, "emailAddressTitle");
        d1.d(emailAddressTitle, entry ? R.color.b4 : R.color.g3);
        final ClearEditTextView clearEditTextView = S0().Q;
        clearEditTextView.setFocusChange(new Ka.l() { // from class: Z9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.Z1(this.a, clearEditTextView, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView.setEditTextStateChanged(new Ka.l() { // from class: Z9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.a2(this.a, (EditText) obj);
            }
        });
        clearEditTextView.setEditorAction(new Ka.l() { // from class: Z9.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.b2(clearEditTextView, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0196  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final G Y0(final OrderFixingFragment orderFixingFragment, final B8.b it) {
        String strA;
        C1346t.f(it, "it");
        final Throwable error = it.getError();
        String errorTag = it.getErrorTag();
        switch (errorTag.hashCode()) {
            case -2012538790:
                if (errorTag.equals("TAG_CHECKOUT_PHOTO_BILLING")) {
                    if (C1946s.q0(error) || C1946s.o0(error) || C1946s.l0(error) || C1946s.n0(error) || C1946s.j0(error) || C1946s.u0(error)) {
                        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Z9.C
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.a1(error, orderFixingFragment, (L8.Y.a) obj);
                            }
                        });
                        yB.g0(new Ka.a() { // from class: Z9.D
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.b1(this.a);
                            }
                        });
                        yB.N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    } else if (C1946s.m0(error)) {
                        P1.d.a(orderFixingFragment).L(R.id.action_orderFixingFragment_to_orderCompleteFragment);
                    } else {
                        Ka.a aVar = new Ka.a() { // from class: Z9.E
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.c1(this.a, it);
                            }
                        };
                        Context contextRequireContext = orderFixingFragment.requireContext();
                        C1346t.e(contextRequireContext, "requireContext(...)");
                        K.s(contextRequireContext, error, new Ka.a() { // from class: Z9.F
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.d1();
                            }
                        }, aVar, L.DIALOG, null, false, 96, null);
                    }
                } else if (!C1946s.q0(error) || C1946s.o0(error)) {
                    Y.Companion companion = Y.INSTANCE;
                    Context contextRequireContext2 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext2, "requireContext(...)");
                    companion.d(C1946s.h(error, contextRequireContext2, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (C1946s.r0(error)) {
                    X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new Ka.l() { // from class: Z9.z
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return OrderFixingFragment.k1(error, orderFixingFragment, (L8.Y.a) obj);
                        }
                    }), "OlcBlurDialogFragment"));
                } else if (C1946s.t0(error)) {
                    Y.Companion companion2 = Y.INSTANCE;
                    Throwable error2 = it.getError();
                    Context contextRequireContext3 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext3, "requireContext(...)");
                    companion2.d(C1946s.h(error2, contextRequireContext3, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Ka.a aVar2 = new Ka.a() { // from class: Z9.A
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.l1(this.a, it);
                        }
                    };
                    Context contextRequireContext4 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext4, "requireContext(...)");
                    K.s(contextRequireContext4, error, new Ka.a() { // from class: Z9.B
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.m1();
                        }
                    }, aVar2, L.DIALOG, null, false, 96, null);
                }
                break;
            case -782829993:
                if (errorTag.equals("error_tag_credit_card_email")) {
                    Context contextRequireContext5 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext5, "requireContext(...)");
                    Throwable error3 = it.getError();
                    Context contextRequireContext6 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext6, "requireContext(...)");
                    K.A(contextRequireContext5, C1946s.h(error3, contextRequireContext6, false, null, 6, null), null, new Ka.a() { // from class: Z9.x
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.Z0(this.a);
                        }
                    }, 4, null);
                } else if (C1946s.q0(error)) {
                    Y.Companion companion3 = Y.INSTANCE;
                    Context contextRequireContext7 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext7, "requireContext(...)");
                    companion3.d(C1946s.h(error, contextRequireContext7, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Y.Companion companion4 = Y.INSTANCE;
                    Context contextRequireContext8 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext8, "requireContext(...)");
                    companion4.d(C1946s.h(error, contextRequireContext8, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            case -203603010:
                if (errorTag.equals("TAG_REQUEST_PENDING_PURCHASE")) {
                    if (C1946s.s0(error)) {
                        Purchase purchase = orderFixingFragment.latestPurchase;
                        if (purchase != null) {
                            List list = (List) orderFixingFragment.W0().v3().e();
                            if (list == null) {
                                break;
                            } else {
                                int size = list.size();
                                PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) orderFixingFragment.W0().Z2().e();
                                if (photoMasterResponse == null || (strA = H0.a(photoMasterResponse, size)) == null) {
                                    break;
                                } else if (C1346t.a(purchase.b().get(0), strA)) {
                                    orderFixingFragment.T1(purchase);
                                    orderFixingFragment.V1();
                                } else {
                                    orderFixingFragment.X0();
                                }
                            }
                        } else {
                            break;
                        }
                    } else {
                        Context contextRequireContext9 = orderFixingFragment.requireContext();
                        C1346t.e(contextRequireContext9, "requireContext(...)");
                        K.s(contextRequireContext9, error, new Ka.a() { // from class: Z9.G
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.e1();
                            }
                        }, new Ka.a() { // from class: Z9.I
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.f1();
                            }
                        }, L.DIALOG, null, false, 96, null);
                    }
                } else if (C1946s.q0(error)) {
                    Y.Companion companion5 = Y.INSTANCE;
                    Context contextRequireContext10 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext10, "requireContext(...)");
                    companion5.d(C1946s.h(error, contextRequireContext10, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Y.Companion companion6 = Y.INSTANCE;
                    Context contextRequireContext11 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext11, "requireContext(...)");
                    companion6.d(C1946s.h(error, contextRequireContext11, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            case 681053072:
                if (errorTag.equals("TAG_REQUEST_REGISTER_PENDING_PURCHASE")) {
                    if (C1946s.o0(error) || C1946s.q0(error)) {
                        Y yB2 = Y.INSTANCE.b(new Ka.l() { // from class: Z9.J
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.g1(error, orderFixingFragment, (L8.Y.a) obj);
                            }
                        });
                        yB2.g0(new Ka.a() { // from class: Z9.K
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.h1(this.a);
                            }
                        });
                        yB2.N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        Y yB3 = Y.INSTANCE.b(new Ka.l() { // from class: Z9.L
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.i1(error, orderFixingFragment, (L8.Y.a) obj);
                            }
                        });
                        yB3.o(new Ka.l() { // from class: Z9.y
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.j1(this.a, it, (String) obj);
                            }
                        });
                        yB3.N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    }
                } else if (C1946s.q0(error)) {
                    Y.Companion companion7 = Y.INSTANCE;
                    Context contextRequireContext12 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext12, "requireContext(...)");
                    companion7.d(C1946s.h(error, contextRequireContext12, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Y.Companion companion8 = Y.INSTANCE;
                    Context contextRequireContext13 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext13, "requireContext(...)");
                    companion8.d(C1946s.h(error, contextRequireContext13, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            default:
                if (C1946s.q0(error)) {
                    Y.Companion companion9 = Y.INSTANCE;
                    Context contextRequireContext14 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext14, "requireContext(...)");
                    companion9.d(C1946s.h(error, contextRequireContext14, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Y.Companion companion10 = Y.INSTANCE;
                    Context contextRequireContext15 = orderFixingFragment.requireContext();
                    C1346t.e(contextRequireContext15, "requireContext(...)");
                    companion10.d(C1946s.h(error, contextRequireContext15, false, null, 6, null)).N(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
        }
        return G.a;
    }

    static /* synthetic */ void Y1(OrderFixingFragment orderFixingFragment, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        orderFixingFragment.X1(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.U1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z1(OrderFixingFragment orderFixingFragment, ClearEditTextView clearEditTextView, boolean z) {
        TextView emailAddressTitle = orderFixingFragment.S0().R;
        C1346t.e(emailAddressTitle, "emailAddressTitle");
        d1.d(emailAddressTitle, (z || clearEditTextView.getText().length() > 0) ? R.color.b4 : R.color.g3);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(Throwable th, OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(th, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a2(OrderFixingFragment orderFixingFragment, EditText edit) {
        C1346t.f(edit, "edit");
        orderFixingFragment.R0(true);
        Editable text = edit.getText();
        C1346t.e(text, "getText(...)");
        orderFixingFragment.c2(text.length() > 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.P0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G b2(ClearEditTextView clearEditTextView, int i2) {
        if (i2 == 6) {
            clearEditTextView.clearFocus();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(OrderFixingFragment orderFixingFragment, B8.b bVar) {
        p066w8.d dVarT0 = orderFixingFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        dVarT0.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        return G.a;
    }

    private final void c2(boolean enable) {
        S0().S.setEnabled(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: Z9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.e2(this.a, (L8.Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: Z9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.f2(this.a, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e2(OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R.string.label_no_card_holder_dialog_message));
        build.c(true);
        build.d(true);
        String string = orderFixingFragment.getString(R.string.label_no_card_holder_dialog_button_message);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f2(OrderFixingFragment orderFixingFragment, String it) {
        C1346t.f(it, "it");
        orderFixingFragment.i2();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(Throwable th, OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(th, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g2() {
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new Ka.l() { // from class: Z9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.h2(this.a, (L8.Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.P0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h2(OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R.string.label_mail_entry_error));
        build.e(false);
        build.d(false);
        String string = orderFixingFragment.getString(R.string.label_close);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(Throwable th, OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(th, contextRequireContext, false, null, 6, null));
        String string = orderFixingFragment.getString(R.string.label_reload);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    private final void i2() {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(OrderFixingFragment orderFixingFragment, B8.b bVar, String str) {
        C1346t.f(str, "<unused var>");
        p066w8.d dVarT0 = orderFixingFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, "TAG_REQUEST_REGISTER_PENDING_PURCHASE", 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(Throwable th, OrderFixingFragment orderFixingFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(th, contextRequireContext, false, null, 6, null));
        build.e(false);
        build.d(false);
        String string = orderFixingFragment.getString(R.string.label_close);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(OrderFixingFragment orderFixingFragment, B8.b bVar) {
        p066w8.d dVarT0 = orderFixingFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1(OrderFixingFragment orderFixingFragment, O7.U photoCategory) {
        C1346t.f(photoCategory, "photoCategory");
        Group cdOnlyGroup = orderFixingFragment.S0().C;
        C1346t.e(cdOnlyGroup, "cdOnlyGroup");
        O7.U u = O7.U.b;
        cdOnlyGroup.setVisibility(photoCategory == u ? 0 : 8);
        Group cdOnlyDeliveryGroup = orderFixingFragment.S0().B;
        C1346t.e(cdOnlyDeliveryGroup, "cdOnlyDeliveryGroup");
        cdOnlyDeliveryGroup.setVisibility(photoCategory == u ? 0 : 8);
        TextView subtotalAmountNotes = orderFixingFragment.S0().h0;
        C1346t.e(subtotalAmountNotes, "subtotalAmountNotes");
        subtotalAmountNotes.setVisibility(photoCategory == O7.U.c ? 0 : 8);
        orderFixingFragment.S0().e0.setText(photoCategory == u ? orderFixingFragment.getString(R.string.label_cd_set_count) : orderFixingFragment.getString(R.string.label_download));
        orderFixingFragment.S0().r0.setText(photoCategory == u ? orderFixingFragment.getString(R.string.label_cd_product_set_count) : orderFixingFragment.getString(R.string.label_photo_order_count));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(OrderFixingFragment orderFixingFragment, PhotoOrderRegistResponse it) {
        C1346t.f(it, "it");
        TextView productSum = orderFixingFragment.S0().d0;
        C1346t.e(productSum, "productSum");
        d1.i(productSum, R.string.unit_yen, it.dn());
        TextView productSum2 = orderFixingFragment.S0().d0;
        C1346t.e(productSum2, "productSum");
        productSum2.setVisibility(orderFixingFragment.W0().a3().e() == O7.U.b ? 0 : 8);
        orderFixingFragment.S0().I.setText(orderFixingFragment.getString(R.string.unit_yen, new Object[]{Integer.valueOf(it.cn())}));
        orderFixingFragment.S0().D.setText(orderFixingFragment.getString(R.string.unit_yen, new Object[]{Integer.valueOf(it.bn())}));
        orderFixingFragment.S0().x.setText(orderFixingFragment.getString(R.string.unit_yen, new Object[]{Integer.valueOf(it.en())}));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p1(OrderFixingFragment orderFixingFragment, p079za.v vVar) {
        String string;
        C1346t.f(vVar, "<destruct>");
        O7.U u = (O7.U) vVar.a();
        List list = (List) vVar.b();
        Integer num = (Integer) vVar.c();
        if (u == null || list == null || num == null) {
            return G.a;
        }
        TextView textView = orderFixingFragment.S0().c0;
        int i2 = b.b[u.ordinal()];
        if (i2 == 1) {
            string = orderFixingFragment.getString(R.string.label_product_set_count_cd, new Object[]{num});
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = orderFixingFragment.getString(R.string.label_product_set_count, new Object[]{Integer.valueOf(list.size())});
        }
        textView.setText(string);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(OrderFixingFragment orderFixingFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        String strA;
        TextView textView = orderFixingFragment.S0().W;
        if (photoPaymentMethodEnum == null) {
            strA = orderFixingFragment.getString(R.string.label_not_assign_payment_method);
        } else {
            Context contextRequireContext = orderFixingFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            strA = I0.a(photoPaymentMethodEnum, contextRequireContext);
        }
        textView.setText(strA);
        TextView convenienceStoreName = orderFixingFragment.S0().F;
        C1346t.e(convenienceStoreName, "convenienceStoreName");
        convenienceStoreName.setVisibility(photoPaymentMethodEnum == PhotoPaymentMethodEnum.g ? 0 : 8);
        TextView creditCardNumber = orderFixingFragment.S0().G;
        C1346t.e(creditCardNumber, "creditCardNumber");
        PhotoPaymentMethodEnum photoPaymentMethodEnum2 = PhotoPaymentMethodEnum.c;
        creditCardNumber.setVisibility(photoPaymentMethodEnum == photoPaymentMethodEnum2 ? 0 : 8);
        TextView paymentCreditMethod = orderFixingFragment.S0().V;
        C1346t.e(paymentCreditMethod, "paymentCreditMethod");
        paymentCreditMethod.setVisibility(photoPaymentMethodEnum == photoPaymentMethodEnum2 ? 0 : 8);
        Group paymentMethodGroup = orderFixingFragment.S0().Y;
        C1346t.e(paymentMethodGroup, "paymentMethodGroup");
        paymentMethodGroup.setVisibility(photoPaymentMethodEnum != PhotoPaymentMethodEnum.j ? 0 : 8);
        Y1(orderFixingFragment, photoPaymentMethodEnum == photoPaymentMethodEnum2, false, 2, null);
        if (photoPaymentMethodEnum == photoPaymentMethodEnum2) {
            orderFixingFragment.U1();
        } else {
            orderFixingFragment.c2(true);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(OrderFixingFragment orderFixingFragment, CreditCardResponse it) {
        C1346t.f(it, "it");
        orderFixingFragment.S0().G.setText(it.an());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(OrderFixingFragment orderFixingFragment, G7.c it) {
        CreditCardResponse creditCardResponse;
        C1346t.f(it, "it");
        if (orderFixingFragment.W0().T2().e() == null || C1346t.a(orderFixingFragment.W0().T2().e(), Boolean.FALSE)) {
            ClearEditTextView clearEditTextView = orderFixingFragment.S0().Q;
            String strA = it.a();
            if (strA == null) {
                strA = "";
            }
            clearEditTextView.setText(strA);
        }
        Object objE = orderFixingFragment.W0().u3().e();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.c;
        orderFixingFragment.X1(objE == photoPaymentMethodEnum && (creditCardResponse = (CreditCardResponse) orderFixingFragment.W0().K2().e()) != null && C1938o.a(creditCardResponse), orderFixingFragment.S0().Q.getText().length() > 0);
        orderFixingFragment.c2(orderFixingFragment.W0().u3().e() != photoPaymentMethodEnum || orderFixingFragment.S0().Q.getText().length() > 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(OrderFixingFragment orderFixingFragment, PhotoPaymentConvenienceStore it) {
        C1346t.f(it, "it");
        orderFixingFragment.S0().F.setText(it.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u1(OrderFixingFragment orderFixingFragment, f8.i it) {
        C1346t.f(it, "it");
        orderFixingFragment.S0().J.setText(orderFixingFragment.getString(R.string.label_order_fixing_full_name_sama, new Object[]{it.f() + it.b()}));
        orderFixingFragment.S0().K.setText(it.e().length() > 0 ? orderFixingFragment.getString(R.string.label_order_fixing_name_kana_title, new Object[]{it.e()}) : "");
        orderFixingFragment.S0().b0.setText(it.j().b());
        orderFixingFragment.S0().w.setText(it.k() + " " + it.g() + it.h());
        orderFixingFragment.S0().a0.setText(it.i());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(OrderFixingFragment orderFixingFragment, PhotoDeliveryTimeBand it) {
        C1346t.f(it, "it");
        orderFixingFragment.S0().L.setText(it.getName());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(OrderFixingFragment orderFixingFragment, PhotoOrderAuthorizeResponse it) {
        C1346t.f(it, "it");
        OrderFixingFragmentArgs.Companion companion = OrderFixingFragmentArgs.INSTANCE;
        Bundle arguments = orderFixingFragment.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderFixingFragmentArgs orderFixingFragmentArgsA = companion.a(arguments);
        P1.d.a(orderFixingFragment).M(R.id.action_orderFixingFragment_to_authorizeWebViewFragment, new AuthorizeWebViewFragmentArgs(orderFixingFragmentArgsA.getFromReorder(), orderFixingFragmentArgsA.getFromOrderCompleteCdBuyButton()).c());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x1(OrderFixingFragment orderFixingFragment, PhotoOrderCheckoutResponse it) {
        C1346t.f(it, "it");
        OrderFixingFragmentArgs.Companion companion = OrderFixingFragmentArgs.INSTANCE;
        Bundle arguments = orderFixingFragment.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderFixingFragmentArgs orderFixingFragmentArgsA = companion.a(arguments);
        OrderCompleteFragmentArgs orderCompleteFragmentArgs = new OrderCompleteFragmentArgs(orderFixingFragmentArgsA.getFromReorder(), orderFixingFragmentArgsA.getFromOrderCompleteCdBuyButton(), false, 4, null);
        Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase != null) {
            com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(purchase.e()).a();
            C1346t.e(hVarA, "build(...)");
            com.android.billingclient.api.b bVar = orderFixingFragment.billingClient;
            if (bVar == null) {
                C1346t.w("billingClient");
                bVar = null;
            }
            bVar.a(hVarA, new com.android.billingclient.api.i() { // from class: Z9.t
                public final void a(com.android.billingclient.api.g gVar, String str) {
                    OrderFixingFragment.y1(gVar, str);
                }
            });
        }
        P1.d.a(orderFixingFragment).M(R.id.action_orderFixingFragment_to_orderCompleteFragment, orderCompleteFragmentArgs.d());
        orderFixingFragment.P1();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(com.android.billingclient.api.g gVar, String str) {
        C1346t.f(gVar, "<unused var>");
        C1346t.f(str, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1(final OrderFixingFragment orderFixingFragment, boolean z) {
        s sVar = s.a;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        sVar.j(contextRequireContext, new Ka.a() { // from class: Z9.s
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.A1(this.a);
            }
        });
        return G.a;
    }

    public final P5 S0() {
        P5 p5 = this.binding;
        if (p5 != null) {
            return p5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d T0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U U0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 V0() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore W0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void W1(P5 p5) {
        C1346t.f(p5, "<set-?>");
        this.binding = p5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        C1960z0.z(W0().a(), this, new Ka.l() { // from class: Z9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.Y0(this.a, (B8.b) obj);
            }
        });
        LiveData<O7.U> liveDataA3 = W0().a3();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA3, viewLifecycleOwner, new Ka.l() { // from class: Z9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.n1(this.a, (O7.U) obj);
            }
        });
        LiveData<PhotoOrderRegistResponse> liveDataC3 = W0().c3();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataC3, viewLifecycleOwner2, new Ka.l() { // from class: Z9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.o1(this.a, (PhotoOrderRegistResponse) obj);
            }
        });
        LiveData liveDataK = C1960z0.k(W0().a3(), W0().v3(), W0().F2());
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK, viewLifecycleOwner3, new Ka.l() { // from class: Z9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.p1(this.a, (p079za.v) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = W0().u3();
        androidx.lifecycle.m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataU3, viewLifecycleOwner4, new Ka.l() { // from class: Z9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.q1(this.a, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = W0().K2();
        androidx.lifecycle.m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataK2, viewLifecycleOwner5, new Ka.l() { // from class: Z9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.r1(this.a, (CreditCardResponse) obj);
            }
        });
        LiveData<G7.c> liveDataU2 = W0().U2();
        androidx.lifecycle.m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU2, viewLifecycleOwner6, new Ka.l() { // from class: Z9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.s1(this.a, (G7.c) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = W0().s3();
        androidx.lifecycle.m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS3, viewLifecycleOwner7, new Ka.l() { // from class: Z9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.t1(this.a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData<f8.i> liveDataW3 = W0().w3();
        androidx.lifecycle.m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW3, viewLifecycleOwner8, new Ka.l() { // from class: Z9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.u1(this.a, (f8.i) obj);
            }
        });
        LiveData<PhotoDeliveryTimeBand> liveDataT3 = W0().t3();
        androidx.lifecycle.m viewLifecycleOwner9 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT3, viewLifecycleOwner9, new Ka.l() { // from class: Z9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.v1(this.a, (PhotoDeliveryTimeBand) obj);
            }
        });
        LiveData<PhotoOrderAuthorizeResponse> liveDataB2 = W0().B2();
        androidx.lifecycle.m viewLifecycleOwner10 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB2, viewLifecycleOwner10, new Ka.l() { // from class: Z9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.w1(this.a, (PhotoOrderAuthorizeResponse) obj);
            }
        });
        LiveData<PhotoOrderCheckoutResponse> liveDataJ2 = W0().J2();
        androidx.lifecycle.m viewLifecycleOwner11 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ2, viewLifecycleOwner11, new Ka.l() { // from class: Z9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.x1(this.a, (PhotoOrderCheckoutResponse) obj);
            }
        });
        LiveData<Boolean> liveDataE3 = W0().E3();
        androidx.lifecycle.m viewLifecycleOwner12 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE3, viewLifecycleOwner12, new Ka.l() { // from class: Z9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.z1(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<String> liveDataD3 = W0().d3();
        androidx.lifecycle.m viewLifecycleOwner13 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataD3, viewLifecycleOwner13, new Ka.l() { // from class: Z9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.B1(this.a, (String) obj);
            }
        });
        LiveData<v> liveDataE4 = W0().e3();
        androidx.lifecycle.m viewLifecycleOwner14 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE4, viewLifecycleOwner14, new Ka.l() { // from class: Z9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.E1(this.a, (G7.v) obj);
            }
        });
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            p066w8.d.c(T0(), new ActionCreate[]{V0().S()}, null, null, 6, null);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        R0(false);
        this.billingServiceReconnectHandler = new Handler(Looper.getMainLooper());
        com.android.billingclient.api.b bVarA = com.android.billingclient.api.b.d(requireContext()).d(this.purchasesUpdatedListener).c(k.c().b().a()).b().a();
        this.billingClient = bVarA;
        if (bVarA == null) {
            C1346t.w("billingClient");
            bVarA = null;
        }
        bVarA.g(this.billingClientStateListener);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        W1((P5) androidx.databinding.f.e(inflater, R.layout.fragment_order_fixing, container, false));
        U0().w1("Onlinephoto_Order_Definition");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.r1);
        return S0().o();
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        Handler handler = this.billingServiceReconnectHandler;
        com.android.billingclient.api.b bVar = null;
        if (handler == null) {
            C1346t.w("billingServiceReconnectHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        com.android.billingclient.api.b bVar2 = this.billingClient;
        if (bVar2 == null) {
            C1346t.w("billingClient");
        } else {
            bVar = bVar2;
        }
        bVar.b();
    }

    /* JADX WARN: Type inference failed for: r4v14, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.LinkTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = S0().t0;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new g());
        Button buttonPaymentMethodsChange = S0().A;
        C1346t.e(buttonPaymentMethodsChange, "buttonPaymentMethodsChange");
        buttonPaymentMethodsChange.setOnClickListener(new d());
        Button buttonDeliveryChange = S0().y;
        C1346t.e(buttonDeliveryChange, "buttonDeliveryChange");
        buttonDeliveryChange.setOnClickListener(new e());
        Button buttonDeliveryTimeChange = S0().z;
        C1346t.e(buttonDeliveryTimeChange, "buttonDeliveryTimeChange");
        buttonDeliveryTimeChange.setOnClickListener(new f());
        TextView next = S0().S;
        C1346t.e(next, "next");
        next.setOnClickListener(new h(next, this));
        TextView downloadCaution = S0().N;
        C1346t.e(downloadCaution, "downloadCaution");
        downloadCaution.setVisibility(W0().a3().e() == O7.U.c ? 0 : 8);
        final ?? r4 = S0().T;
        O7.U u = (O7.U) W0().a3().e();
        int i2 = u == null ? -1 : b.b[u.ordinal()];
        if (i2 == 1) {
            r4.setText(getString(R.string.label_order_fixing_cd_notes));
        } else if (i2 == 2) {
            r4.setText(getString(R.string.label_order_fixing_download_notes));
        }
        r4.v();
        r4.s(R.string.label_order_fixing_notes_link_specified_commerce, R.color.b3, false, new Ka.a() { // from class: Z9.g
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.G1(r4, this);
            }
        });
        r4.s(R.string.label_order_fixing_notes_link_consents, R.color.b3, false, new Ka.a() { // from class: Z9.h
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.H1(r4, this);
            }
        });
    }
}
