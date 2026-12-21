package jp.tokyodisneyresort.portalapp.ui.photo.orderfixing;

import D7.GetCreditCardEmailResponse;
import D7.PhotoGooglePlayBillingPurchaseProductTokenResponse;
import D7.UserResponseV3;
import K8.Z;
import Ka.l;
import Ka.p;
import L7.EnumC1458s;
import L7.EnumC1459t;
import L7.EnumC1460u;
import L7.y0;
import R9.PhotoItem;
import X8.ShowDialogEvent;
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
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import com.android.billingclient.api.AbstractC2492b;
import com.android.billingclient.api.C2496f;
import com.android.billingclient.api.C2497g;
import com.android.billingclient.api.C2498h;
import com.android.billingclient.api.C2501k;
import com.android.billingclient.api.C2502l;
import com.android.billingclient.api.C2506p;
import com.android.billingclient.api.C2507q;
import com.android.billingclient.api.InterfaceC2494d;
import com.android.billingclient.api.InterfaceC2499i;
import com.android.billingclient.api.InterfaceC2503m;
import com.android.billingclient.api.InterfaceC2504n;
import com.android.billingclient.api.InterfaceC2505o;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.r;
import com.disney.id.android.Guest;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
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
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p062e8.PhotoAddressInfo;
import p062e8.s;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.N5;
import p283v8.ActionCreate;
import p283v8.v;
import p285va.C5357c;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5735o;
import p311xa.C5742s;
import p311xa.I0;
import p311xa.J0;
import p311xa.Z0;
import p311xa.e1;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: OrderFixingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0007*\u0002\u008a\u0001\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u0003J#\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020&2\b\b\u0002\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b0\u0010)J\u0019\u00103\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J-\u0010:\u001a\u0004\u0018\u0001092\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b?\u00104J)\u0010D\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00062\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u000bH\u0016¢\u0006\u0004\bF\u0010\u0003R\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010~\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u0081\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u0090\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "paymentMethod", "", "totalAmountLimit", "LK8/Z;", "R0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;I)LK8/Z;", "Lza/G;", "O1", "Lcom/android/billingclient/api/Purchase;", "purchase", "U1", "(Lcom/android/billingclient/api/Purchase;)V", "", "orderUniqueId", "LD7/O;", "userInfo", "Le8/i;", "billingAddress", "shippingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBand", "T1", "(Ljava/lang/String;LD7/O;Le8/i;Le8/i;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;)V", "emailAddress", "R1", "(Ljava/lang/String;LD7/O;Le8/i;Le8/i;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;Ljava/lang/String;)V", "e2", "j2", "Q0", "W1", "Q1", "Y0", "V1", "", "entered", "S0", "(Z)V", "h2", "visible", "entry", "Y1", "(ZZ)V", "enable", "d2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lt7/N5;", "b", "Lt7/N5;", "T0", "()Lt7/N5;", "X1", "(Lt7/N5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "U0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "X0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "W0", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "V0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "", "Lcom/android/billingclient/api/l;", "g", "Ljava/util/List;", "productDetailsList", "Lcom/android/billingclient/api/b;", "h", "Lcom/android/billingclient/api/b;", "billingClient", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "billingServiceReconnectHandler", "j", "Lcom/android/billingclient/api/Purchase;", "latestPurchase", "k", "Z", "isStartedPurchaseFlow", "Lcom/android/billingclient/api/o;", "l", "Lcom/android/billingclient/api/o;", "purchasesUpdatedListener", "", "m", "J", "reconnectMilliseconds", "jp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c", "n", "Ljp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c;", "billingClientStateListener", "o", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrderFixingFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public N5 binding;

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
    private List<C2502l> productDetailsList;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private AbstractC2492b billingClient;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Handler billingServiceReconnectHandler;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Purchase latestPurchase;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isStartedPurchaseFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2505o purchasesUpdatedListener = new InterfaceC2505o() { // from class: Y9.i
        @Override // com.android.billingclient.api.InterfaceC2505o
        public final void a(C2497g c2497g, List list) {
            OrderFixingFragment.J1(this.f13740a, c2497g, list);
        }
    };

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long reconnectMilliseconds = 1000;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final c billingClientStateListener = new c();

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45925b;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.DOCOMO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.AU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.SOFTBANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.CVS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.ATM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.YAMATO_DEFERRED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f45924a = iArr;
            int[] iArr2 = new int[L7.U.values().length];
            try {
                iArr2[L7.U.CD.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[L7.U.DL.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            f45925b = iArr2;
        }
    }

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/orderfixing/OrderFixingFragment$c", "Lcom/android/billingclient/api/d;", "Lza/G;", "d", "()V", "Lcom/android/billingclient/api/g;", "billingResult", "a", "(Lcom/android/billingclient/api/g;)V", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC2494d {
        c() {
        }

        private final void d() {
            Handler handler = OrderFixingFragment.this.billingServiceReconnectHandler;
            if (handler == null) {
                C4448t.w("billingServiceReconnectHandler");
                handler = null;
            }
            final OrderFixingFragment orderFixingFragment = OrderFixingFragment.this;
            handler.postDelayed(new Runnable() { // from class: Y9.Y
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
            AbstractC2492b abstractC2492b = orderFixingFragment.billingClient;
            if (abstractC2492b == null) {
                C4448t.w("billingClient");
                abstractC2492b = null;
            }
            abstractC2492b.g(cVar);
        }

        @Override // com.android.billingclient.api.InterfaceC2494d
        public void a(C2497g billingResult) {
            C4448t.f(billingResult, "billingResult");
            OrderFixingFragment.this.reconnectMilliseconds = 1000L;
            if (billingResult.c() == 0) {
                OrderFixingFragment.this.O1();
            }
        }

        @Override // com.android.billingclient.api.InterfaceC2494d
        public void b() {
            d();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(OrderFixingFragment.this).M(R$id.action_orderFixingFragment_to_paymentMethodsChangeFragment, new PaymentMethodsChangeFragmentArgs(OrderFixingFragment.this.X0().u3().e(), true).c());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(OrderFixingFragment.this).L(R$id.action_orderFixingFragment_to_deliveryDestinationFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(OrderFixingFragment.this).L(R$id.action_orderFixingFragment_to_deliveryTimeFragment);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OrderFixingFragment.this.S0(false);
            O1.d.a(OrderFixingFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OrderFixingFragment f45932b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45933a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f45934b;

            public a(View view, h hVar) {
                this.f45933a = view;
                this.f45934b = hVar;
            }

            public final void a(Long l10) {
                this.f45933a.setOnClickListener(this.f45934b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public h(View view, OrderFixingFragment orderFixingFragment) {
            this.f45931a = view;
            this.f45932b = orderFixingFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            String strGn;
            PhotoAddressInfo photoAddressInfoE;
            PhotoAddressInfo photoAddressInfoE2;
            PhotoDeliveryTimeBand photoDeliveryTimeBandE;
            L7.U uE;
            AbstractC2492b abstractC2492b = null;
            this.f45931a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45931a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45931a, this)));
            PhotoPaymentMethodEnum photoPaymentMethodEnumE = this.f45932b.X0().u3().e();
            PhotoOrderRegistResponse photoOrderRegistResponseE = this.f45932b.X0().c3().e();
            if (photoOrderRegistResponseE == null || (strGn = photoOrderRegistResponseE.Gn()) == null) {
                return;
            }
            int iKn = photoOrderRegistResponseE.Kn();
            int iLn = photoOrderRegistResponseE.Ln();
            UserResponseV3 userResponseV3E = this.f45932b.X0().z3().e();
            if (userResponseV3E == null || (photoAddressInfoE = this.f45932b.X0().C2().e()) == null || (photoAddressInfoE2 = this.f45932b.X0().w3().e()) == null || (photoDeliveryTimeBandE = this.f45932b.X0().t3().e()) == null || (uE = this.f45932b.X0().a3().e()) == null) {
                return;
            }
            if (photoPaymentMethodEnumE != null && J0.b(photoPaymentMethodEnumE) && iKn > iLn) {
                this.f45932b.R0(photoPaymentMethodEnumE, iLn).L(this.f45932b.getChildFragmentManager(), "OlcBlurDialogFragment");
                return;
            }
            int i10 = b.f45925b[uE.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC2492b abstractC2492b2 = this.f45932b.billingClient;
                if (abstractC2492b2 == null) {
                    C4448t.w("billingClient");
                } else {
                    abstractC2492b = abstractC2492b2;
                }
                abstractC2492b.f(r.a().b("inapp").a(), this.f45932b.new i());
                return;
            }
            switch (photoPaymentMethodEnumE == null ? -1 : b.f45924a[photoPaymentMethodEnumE.ordinal()]) {
                case 1:
                    CreditCardResponse creditCardResponseE = this.f45932b.X0().K2().e();
                    if (!(creditCardResponseE != null ? C5735o.b(creditCardResponseE) : false)) {
                        this.f45932b.e2();
                        return;
                    }
                    if ((this.f45932b.T0().f52536Q.getText().length() == 0) || this.f45932b.T0().f52536Q.getText().length() >= 255) {
                        this.f45932b.h2();
                        return;
                    } else {
                        OrderFixingFragment orderFixingFragment = this.f45932b;
                        orderFixingFragment.R1(strGn, userResponseV3E, photoAddressInfoE, photoAddressInfoE2, photoDeliveryTimeBandE, orderFixingFragment.T0().f52536Q.getText());
                        return;
                    }
                case 2:
                case 3:
                case 4:
                    this.f45932b.T1(strGn, userResponseV3E, photoAddressInfoE, photoAddressInfoE2, photoDeliveryTimeBandE);
                    return;
                case 5:
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    p283v8.d.c(this.f45932b.U0(), new ActionCreate[]{this.f45932b.W0().Q(strGn, userResponseV3E, photoAddressInfoE, photoAddressInfoE2, photoDeliveryTimeBandE, photoPaymentMethodEnumE == PhotoPaymentMethodEnum.CVS ? this.f45932b.X0().s3().e() : null)}, v.FULL_SCREEN, null, 4, null);
                    return;
                default:
                    Z.Companion companion = Z.INSTANCE;
                    String string = this.f45932b.getString(R$string.label_online_photo_payment_method_none_notice);
                    C4448t.e(string, "getString(...)");
                    companion.d(string).L(this.f45932b.getChildFragmentManager(), "OlcBlurDialogFragment");
                    return;
            }
        }
    }

    /* JADX INFO: compiled from: OrderFixingFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class i implements InterfaceC2504n {

        /* JADX INFO: compiled from: OrderFixingFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a implements InterfaceC2499i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OrderFixingFragment f45936a;

            a(OrderFixingFragment orderFixingFragment) {
                this.f45936a = orderFixingFragment;
            }

            @Override // com.android.billingclient.api.InterfaceC2499i
            public final void a(C2497g billingResultConsume, String purchaseToken) {
                C4448t.f(billingResultConsume, "billingResultConsume");
                C4448t.f(purchaseToken, "purchaseToken");
                if (billingResultConsume.c() == 0) {
                    Purchase purchase = this.f45936a.latestPurchase;
                    if (C4448t.a(purchaseToken, purchase != null ? purchase.e() : null)) {
                        O1.d.a(this.f45936a).L(R$id.action_orderFixingFragment_to_orderCompleteFragment);
                    } else {
                        this.f45936a.Y0();
                    }
                }
            }
        }

        i() {
        }

        @Override // com.android.billingclient.api.InterfaceC2504n
        public final void a(C2497g billingResult, List<Purchase> purchases) {
            Object next;
            String strA;
            C4448t.f(billingResult, "billingResult");
            C4448t.f(purchases, "purchases");
            if (billingResult.c() == 0) {
                if (purchases.isEmpty()) {
                    OrderFixingFragment.this.Y0();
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
                AbstractC2492b abstractC2492b = null;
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
                        C2498h c2498hA = C2498h.b().b(purchase.e()).a();
                        C4448t.e(c2498hA, "build(...)");
                        AbstractC2492b abstractC2492b2 = orderFixingFragment.billingClient;
                        if (abstractC2492b2 == null) {
                            C4448t.w("billingClient");
                        } else {
                            abstractC2492b = abstractC2492b2;
                        }
                        abstractC2492b.a(c2498hA, new a(orderFixingFragment));
                        return;
                    }
                    orderFixingFragment.latestPurchase = purchase;
                    p283v8.d dVarU0 = orderFixingFragment.U0();
                    H3 h3W0 = orderFixingFragment.W0();
                    String str = purchase.b().get(0);
                    C4448t.e(str, "get(...)");
                    String strE = purchase.e();
                    C4448t.e(strE, "getPurchaseToken(...)");
                    p283v8.d.c(dVarU0, new ActionCreate[]{h3W0.Z(str, strE)}, v.FULL_SCREEN, null, 4, null);
                    return;
                }
                OrderFixingFragment orderFixingFragment2 = OrderFixingFragment.this;
                for (Object obj3 : purchases) {
                    String str2 = ((Purchase) obj3).b().get(0);
                    PhotoMasterResponse photoMasterResponseE = orderFixingFragment2.X0().Z2().e();
                    if (photoMasterResponseE != null) {
                        List<PhotoItem> listE = orderFixingFragment2.X0().v3().e();
                        strA = I0.a(photoMasterResponseE, listE != null ? listE.size() : 0);
                    } else {
                        strA = null;
                    }
                    if (C4448t.a(str2, strA)) {
                        obj2 = obj3;
                        break;
                    }
                }
                Purchase purchase2 = (Purchase) obj2;
                if (purchase2 == null) {
                    orderFixingFragment2.Y0();
                    return;
                }
                orderFixingFragment2.latestPurchase = purchase2;
                p283v8.d dVarU1 = orderFixingFragment2.U0();
                H3 h3W1 = orderFixingFragment2.W0();
                String str3 = purchase2.b().get(0);
                C4448t.e(str3, "get(...)");
                String strE2 = purchase2.e();
                C4448t.e(strE2, "getPurchaseToken(...)");
                p283v8.d.c(dVarU1, new ActionCreate[]{h3W1.Z(str3, strE2)}, v.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(final OrderFixingFragment orderFixingFragment, boolean z10) {
        s sVar = s.f33103a;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        sVar.j(contextRequireContext, new Ka.a() { // from class: Y9.s
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.B1(this.f13758a);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B1(OrderFixingFragment orderFixingFragment) {
        p283v8.d.c(orderFixingFragment.U0(), new ActionCreate[]{orderFixingFragment.W0().x()}, null, null, 6, null);
        orderFixingFragment.Q0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C1(final OrderFixingFragment orderFixingFragment, final String it) {
        C4448t.f(it, "it");
        final UserResponseV3 userResponseV3E = orderFixingFragment.X0().z3().e();
        if (userResponseV3E == null) {
            return G.f62060a;
        }
        final PhotoAddressInfo photoAddressInfoE = orderFixingFragment.X0().C2().e();
        if (photoAddressInfoE == null) {
            return G.f62060a;
        }
        final Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase == null) {
            return G.f62060a;
        }
        s sVar = s.f33103a;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        sVar.f(contextRequireContext, new Ka.a() { // from class: Y9.n
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.D1(this.f13744a, it, userResponseV3E, photoAddressInfoE, purchase);
            }
        }, new Ka.a() { // from class: Y9.o
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.E1();
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D1(OrderFixingFragment orderFixingFragment, String str, UserResponseV3 userResponseV3, PhotoAddressInfo photoAddressInfo, Purchase purchase) {
        orderFixingFragment.requireActivity().getIntent().putExtra("key_from_pending_purchase", true);
        p283v8.d dVarU0 = orderFixingFragment.U0();
        H3 h3W0 = orderFixingFragment.W0();
        String strE = purchase.e();
        C4448t.e(strE, "getPurchaseToken(...)");
        String str2 = purchase.b().get(0);
        C4448t.e(str2, "get(...)");
        dVarU0.b(new ActionCreate[]{h3W0.R(str, userResponseV3, photoAddressInfo, strE, str2)}, v.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F1(OrderFixingFragment orderFixingFragment, PhotoGooglePlayBillingPurchaseProductTokenResponse it) {
        String strGn;
        String strA;
        C4448t.f(it, "it");
        Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase == null) {
            return G.f62060a;
        }
        if (it.c() == EnumC1460u.PURCHASED && it.b() == EnumC1459t.UNCONSUMED && it.a() == EnumC1458s.ACKNOWLEDGED) {
            C2498h c2498hA = C2498h.b().b(purchase.e()).a();
            C4448t.e(c2498hA, "build(...)");
            AbstractC2492b abstractC2492b = orderFixingFragment.billingClient;
            if (abstractC2492b == null) {
                C4448t.w("billingClient");
                abstractC2492b = null;
            }
            abstractC2492b.a(c2498hA, new InterfaceC2499i() { // from class: Y9.k
                @Override // com.android.billingclient.api.InterfaceC2499i
                public final void a(C2497g c2497g, String str) {
                    OrderFixingFragment.G1(c2497g, str);
                }
            });
            orderFixingFragment.Y0();
        } else {
            if (it.c() != EnumC1460u.CANCELED) {
                List<PhotoItem> listE = orderFixingFragment.X0().v3().e();
                if (listE == null) {
                    return G.f62060a;
                }
                int size = listE.size();
                UserResponseV3 userResponseV3E = orderFixingFragment.X0().z3().e();
                if (userResponseV3E == null) {
                    return G.f62060a;
                }
                PhotoAddressInfo photoAddressInfoE = orderFixingFragment.X0().C2().e();
                if (photoAddressInfoE == null) {
                    return G.f62060a;
                }
                PhotoOrderRegistResponse photoOrderRegistResponseE = orderFixingFragment.X0().c3().e();
                if (photoOrderRegistResponseE == null || (strGn = photoOrderRegistResponseE.Gn()) == null) {
                    return G.f62060a;
                }
                if (p230r7.g.f51057a.H().contains(purchase.e())) {
                    PhotoMasterResponse photoMasterResponseE = orderFixingFragment.X0().Z2().e();
                    if (photoMasterResponseE == null || (strA = I0.a(photoMasterResponseE, size)) == null) {
                        return G.f62060a;
                    }
                    if (C4448t.a(purchase.b().get(0), strA)) {
                        p283v8.d dVarU0 = orderFixingFragment.U0();
                        H3 h3W0 = orderFixingFragment.W0();
                        String strE = purchase.e();
                        C4448t.e(strE, "getPurchaseToken(...)");
                        dVarU0.b(new ActionCreate[]{h3W0.R(strGn, userResponseV3E, photoAddressInfoE, strE, strA)}, v.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
                    } else {
                        orderFixingFragment.Y0();
                    }
                } else if (it.c() == EnumC1460u.PENDING) {
                    Z.Companion companion = Z.INSTANCE;
                    String string = orderFixingFragment.getString(R$string.label_photo_pending_caution_description);
                    C4448t.e(string, "getString(...)");
                    companion.d(string).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    p283v8.d dVarU1 = orderFixingFragment.U0();
                    H3 h3W1 = orderFixingFragment.W0();
                    String strE2 = purchase.e();
                    C4448t.e(strE2, "getPurchaseToken(...)");
                    p283v8.d.c(dVarU1, new ActionCreate[]{h3W1.Y(strE2)}, null, "TAG_REQUEST_PENDING_PURCHASE", 2, null);
                }
                return G.f62060a;
            }
            orderFixingFragment.Y0();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(C2497g c2497g, String str) {
        C4448t.f(c2497g, "<unused var>");
        C4448t.f(str, "<unused var>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H1(LinkTextView linkTextView, OrderFixingFragment orderFixingFragment) {
        C4448t.c(linkTextView);
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        s1.v(linkTextView, WebViewActivity.Companion.b(companion, contextRequireContext, Z0.a(y0.PHOTO_SCT), false, null, 12, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I1(LinkTextView linkTextView, OrderFixingFragment orderFixingFragment) {
        C4448t.c(linkTextView);
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        s1.v(linkTextView, WebViewActivity.Companion.b(companion, contextRequireContext, Z0.a(y0.PHOTO_AGREEMENT), false, null, 12, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J1(final OrderFixingFragment orderFixingFragment, C2497g billingResult, List list) {
        final Purchase purchase;
        String strA;
        C4448t.f(billingResult, "billingResult");
        if (billingResult.c() != 0) {
            Z.Companion companion = Z.INSTANCE;
            String string = orderFixingFragment.requireContext().getString(R$string.label_photo_purchase_failure);
            C4448t.e(string, "getString(...)");
            companion.d(string).L(orderFixingFragment.requireActivity().getSupportFragmentManager(), "OlcBlurDialogFragment");
            return;
        }
        if (orderFixingFragment.isStartedPurchaseFlow) {
            ArrayList arrayList = null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    String str = ((Purchase) obj).b().get(0);
                    PhotoMasterResponse photoMasterResponseE = orderFixingFragment.X0().Z2().e();
                    if (photoMasterResponseE != null) {
                        List<PhotoItem> listE = orderFixingFragment.X0().v3().e();
                        strA = I0.a(photoMasterResponseE, listE != null ? listE.size() : 0);
                    } else {
                        strA = null;
                    }
                    if (C4448t.a(str, strA)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            if (arrayList == null || (purchase = (Purchase) C4423q.n0(arrayList)) == null) {
                return;
            }
            orderFixingFragment.latestPurchase = purchase;
            if (R8.e.f10734a.e()) {
                final Z zB = Z.INSTANCE.b(new l() { // from class: Y9.u
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return OrderFixingFragment.K1(this.f13759a, (K8.Z.a) obj2);
                    }
                });
                zB.p(new l() { // from class: Y9.v
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return OrderFixingFragment.L1(zB, orderFixingFragment, purchase, (String) obj2);
                    }
                });
                zB.L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else {
                orderFixingFragment.U1(purchase);
            }
            orderFixingFragment.isStartedPurchaseFlow = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K1(OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R$string.label_photo_disability_dialog_description));
        String string = orderFixingFragment.getString(R$string.label_photo_disability_dialog_continue);
        C4448t.e(string, "getString(...)");
        Z.b bVar = Z.b.PRIMARY;
        build.a(string, bVar);
        String string2 = orderFixingFragment.getString(R$string.label_photo_disability_dialog_timeout);
        C4448t.e(string2, "getString(...)");
        build.a(string2, bVar);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L1(Z z10, final OrderFixingFragment orderFixingFragment, final Purchase purchase, String it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, z10.getString(R$string.label_photo_disability_dialog_continue))) {
            orderFixingFragment.U1(purchase);
        } else if (C4448t.a(it, z10.getString(R$string.label_photo_disability_dialog_timeout))) {
            orderFixingFragment.W1();
            orderFixingFragment.latestPurchase = purchase;
            Context contextRequireContext = z10.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, new UnavailableException(), new Ka.a() { // from class: Y9.P
                @Override // Ka.a
                public final Object invoke() {
                    return OrderFixingFragment.M1();
                }
            }, new Ka.a() { // from class: Y9.Q
                @Override // Ka.a
                public final Object invoke() {
                    return OrderFixingFragment.N1(this.f13720a, purchase);
                }
            }, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N1(OrderFixingFragment orderFixingFragment, Purchase purchase) {
        orderFixingFragment.U1(purchase);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O1() {
        List<String> listK;
        ArrayList arrayList = new ArrayList();
        PhotoMasterResponse photoMasterResponseE = X0().Z2().e();
        if (photoMasterResponseE == null || (listK = I0.b(photoMasterResponseE)) == null) {
            listK = C4423q.k();
        }
        Iterator<String> it = listK.iterator();
        while (it.hasNext()) {
            C2506p.b bVarA = C2506p.b.a().b(it.next()).c("inapp").a();
            C4448t.e(bVarA, "build(...)");
            arrayList.add(bVarA);
        }
        C2506p.a aVarB = C2506p.a().b(arrayList);
        C4448t.e(aVarB, "setProductList(...)");
        AbstractC2492b abstractC2492b = this.billingClient;
        if (abstractC2492b == null) {
            C4448t.w("billingClient");
            abstractC2492b = null;
        }
        abstractC2492b.e(aVarB.a(), new InterfaceC2503m() { // from class: Y9.j
            @Override // com.android.billingclient.api.InterfaceC2503m
            public final void a(C2497g c2497g, C2507q c2507q) {
                OrderFixingFragment.P1(this.f13741a, c2497g, c2507q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(OrderFixingFragment orderFixingFragment, C2497g billingResult, C2507q queryProductDetailList) {
        C4448t.f(billingResult, "billingResult");
        C4448t.f(queryProductDetailList, "queryProductDetailList");
        if (billingResult.c() == 0) {
            orderFixingFragment.productDetailsList = queryProductDetailList.a();
        }
    }

    private final void Q0() {
        p283v8.d.c(U0(), new ActionCreate[]{W0().o(), W0().x()}, null, null, 6, null);
        O1.d.a(this).U(R$id.photoListFragment, false);
    }

    private final void Q1() {
        String strE;
        Purchase purchase = this.latestPurchase;
        if (purchase == null || (strE = purchase.e()) == null) {
            strE = "";
        }
        p230r7.g gVar = p230r7.g.f51057a;
        List listE1 = C4423q.e1(gVar.H());
        listE1.remove(strE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE1) {
            if (!Ua.s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        gVar.b1(C4423q.b0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Z R0(PhotoPaymentMethodEnum paymentMethod, int totalAmountLimit) {
        int i10 = totalAmountLimit % ModuleDescriptor.MODULE_VERSION;
        String string = getString(paymentMethod == PhotoPaymentMethodEnum.CVS ? R$string.label_online_photo_over_total_amount_limit_convenience_store : R$string.label_online_photo_over_total_amount_limit, e1.a(String.valueOf(totalAmountLimit / ModuleDescriptor.MODULE_VERSION)), i10 == 0 ? "" : e1.a(String.valueOf(i10)));
        C4448t.e(string, "getString(...)");
        return Z.INSTANCE.d(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R1(final String orderUniqueId, final UserResponseV3 userInfo, final PhotoAddressInfo billingAddress, final PhotoAddressInfo shippingAddress, final PhotoDeliveryTimeBand deliveryTimeBand, final String emailAddress) {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        new C5357c(contextRequireContext).c(new p() { // from class: Y9.r
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OrderFixingFragment.S1(this.f13751a, orderUniqueId, userInfo, billingAddress, shippingAddress, deliveryTimeBand, emailAddress, (String) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(boolean entered) {
        if (C4448t.a(Boolean.valueOf(entered), X0().T2().e())) {
            return;
        }
        p283v8.d.c(U0(), new ActionCreate[]{W0().H(entered)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S1(OrderFixingFragment orderFixingFragment, String str, UserResponseV3 userResponseV3, PhotoAddressInfo photoAddressInfo, PhotoAddressInfo photoAddressInfo2, PhotoDeliveryTimeBand photoDeliveryTimeBand, String str2, String userAgent, String accept) {
        C4448t.f(userAgent, "userAgent");
        C4448t.f(accept, "accept");
        p283v8.d.c(orderFixingFragment.U0(), new ActionCreate[]{orderFixingFragment.W0().N(str, userResponseV3, photoAddressInfo, photoAddressInfo2, photoDeliveryTimeBand, accept, userAgent, str2)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T1(String orderUniqueId, UserResponseV3 userInfo, PhotoAddressInfo billingAddress, PhotoAddressInfo shippingAddress, PhotoDeliveryTimeBand deliveryTimeBand) {
        p283v8.d.c(U0(), new ActionCreate[]{W0().O(orderUniqueId, userInfo, billingAddress, shippingAddress, deliveryTimeBand)}, v.FULL_SCREEN, null, 4, null);
    }

    private final void U1(Purchase purchase) {
        PhotoAddressInfo photoAddressInfoE;
        PhotoOrderRegistResponse photoOrderRegistResponseE;
        String strGn;
        UserResponseV3 userResponseV3E = X0().z3().e();
        if (userResponseV3E == null || (photoAddressInfoE = X0().C2().e()) == null || (photoOrderRegistResponseE = X0().c3().e()) == null || (strGn = photoOrderRegistResponseE.Gn()) == null) {
            return;
        }
        int iC = purchase.c();
        if (iC == 1) {
            p283v8.d dVarU0 = U0();
            H3 h3W0 = W0();
            String strE = purchase.e();
            C4448t.e(strE, "getPurchaseToken(...)");
            String str = purchase.b().get(0);
            C4448t.e(str, "get(...)");
            dVarU0.b(new ActionCreate[]{h3W0.R(strGn, userResponseV3E, photoAddressInfoE, strE, str)}, v.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        } else if (iC == 2) {
            p283v8.d dVarU1 = U0();
            H3 h3W1 = W0();
            String strE2 = purchase.e();
            C4448t.e(strE2, "getPurchaseToken(...)");
            dVarU1.b(new ActionCreate[]{h3W1.c0(strGn, strE2)}, v.FULL_SCREEN, "TAG_REQUEST_REGISTER_PENDING_PURCHASE");
        }
        this.latestPurchase = purchase;
    }

    private final void V1() {
        U0().b(new ActionCreate[]{W0().U()}, v.FULL_SCREEN, "error_tag_credit_card_email");
    }

    private final void W1() {
        String strE;
        Purchase purchase = this.latestPurchase;
        if (purchase == null || (strE = purchase.e()) == null) {
            strE = "";
        }
        p230r7.g gVar = p230r7.g.f51057a;
        List listE1 = C4423q.e1(gVar.H());
        listE1.add(strE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE1) {
            if (!Ua.s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        gVar.b1(C4423q.b0(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        String strA;
        Object next;
        this.isStartedPurchaseFlow = true;
        List<PhotoItem> listE = X0().v3().e();
        if (listE != null) {
            int size = listE.size();
            PhotoMasterResponse photoMasterResponseE = X0().Z2().e();
            if (photoMasterResponseE == null || (strA = I0.a(photoMasterResponseE, size)) == null) {
                return;
            }
            List<C2502l> list = this.productDetailsList;
            AbstractC2492b abstractC2492b = null;
            if (list == null) {
                C4448t.w("productDetailsList");
                list = null;
            }
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((C2502l) next).c(), strA));
            C2502l c2502l = (C2502l) next;
            if (c2502l == null) {
                return;
            }
            C2496f c2496fA = C2496f.a().b(C4423q.e(C2496f.b.a().b(c2502l).a())).a();
            C4448t.e(c2496fA, "build(...)");
            AbstractC2492b abstractC2492b2 = this.billingClient;
            if (abstractC2492b2 == null) {
                C4448t.w("billingClient");
            } else {
                abstractC2492b = abstractC2492b2;
            }
            abstractC2492b.c(requireActivity(), c2496fA);
        }
    }

    private final void Y1(boolean visible, boolean entry) {
        ConstraintLayout emailAddress = T0().f52534O;
        C4448t.e(emailAddress, "emailAddress");
        emailAddress.setVisibility(visible ? 0 : 8);
        TextView emailAddressTitle = T0().f52537R;
        C4448t.e(emailAddressTitle, "emailAddressTitle");
        f1.d(emailAddressTitle, entry ? R$color.f37726b4 : R$color.f37729g3);
        final ClearEditTextView clearEditTextView = T0().f52536Q;
        clearEditTextView.setFocusChange(new l() { // from class: Y9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.a2(this.f13716a, clearEditTextView, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView.setEditTextStateChanged(new l() { // from class: Y9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.b2(this.f13718a, (EditText) obj);
            }
        });
        clearEditTextView.setEditorAction(new l() { // from class: Y9.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.c2(clearEditTextView, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0196  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final G Z0(final OrderFixingFragment orderFixingFragment, final A8.b it) {
        String strA;
        C4448t.f(it, "it");
        final Throwable error = it.getError();
        String errorTag = it.getErrorTag();
        switch (errorTag.hashCode()) {
            case -2012538790:
                if (errorTag.equals("TAG_CHECKOUT_PHOTO_BILLING")) {
                    if (C5742s.p0(error) || C5742s.n0(error) || C5742s.k0(error) || C5742s.m0(error) || C5742s.i0(error) || C5742s.t0(error)) {
                        Z zB = Z.INSTANCE.b(new l() { // from class: Y9.C
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.b1(error, orderFixingFragment, (K8.Z.a) obj);
                            }
                        });
                        zB.g0(new Ka.a() { // from class: Y9.D
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.c1(this.f13707a);
                            }
                        });
                        zB.L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    } else if (C5742s.l0(error)) {
                        O1.d.a(orderFixingFragment).L(R$id.action_orderFixingFragment_to_orderCompleteFragment);
                    } else {
                        Ka.a aVar = new Ka.a() { // from class: Y9.E
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.d1(this.f13708a, it);
                            }
                        };
                        Context contextRequireContext = orderFixingFragment.requireContext();
                        C4448t.e(contextRequireContext, "requireContext(...)");
                        M.s(contextRequireContext, error, new Ka.a() { // from class: Y9.F
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.e1();
                            }
                        }, aVar, N.DIALOG, null, false, 96, null);
                    }
                } else if (!C5742s.p0(error) || C5742s.n0(error)) {
                    Z.Companion companion = Z.INSTANCE;
                    Context contextRequireContext2 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext2, "requireContext(...)");
                    companion.d(C5742s.h(error, contextRequireContext2, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else if (C5742s.q0(error)) {
                    W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: Y9.z
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return OrderFixingFragment.l1(error, orderFixingFragment, (K8.Z.a) obj);
                        }
                    }), "OlcBlurDialogFragment"));
                } else if (C5742s.s0(error)) {
                    Z.Companion companion2 = Z.INSTANCE;
                    Throwable error2 = it.getError();
                    Context contextRequireContext3 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext3, "requireContext(...)");
                    companion2.d(C5742s.h(error2, contextRequireContext3, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Ka.a aVar2 = new Ka.a() { // from class: Y9.A
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.m1(this.f13703a, it);
                        }
                    };
                    Context contextRequireContext4 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext4, "requireContext(...)");
                    M.s(contextRequireContext4, error, new Ka.a() { // from class: Y9.B
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.n1();
                        }
                    }, aVar2, N.DIALOG, null, false, 96, null);
                }
                break;
            case -782829993:
                if (errorTag.equals("error_tag_credit_card_email")) {
                    Context contextRequireContext5 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext5, "requireContext(...)");
                    Throwable error3 = it.getError();
                    Context contextRequireContext6 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext6, "requireContext(...)");
                    M.A(contextRequireContext5, C5742s.h(error3, contextRequireContext6, false, null, 6, null), null, new Ka.a() { // from class: Y9.x
                        @Override // Ka.a
                        public final Object invoke() {
                            return OrderFixingFragment.a1(this.f13764a);
                        }
                    }, 4, null);
                } else if (C5742s.p0(error)) {
                    Z.Companion companion3 = Z.INSTANCE;
                    Context contextRequireContext7 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext7, "requireContext(...)");
                    companion3.d(C5742s.h(error, contextRequireContext7, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Z.Companion companion4 = Z.INSTANCE;
                    Context contextRequireContext8 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext8, "requireContext(...)");
                    companion4.d(C5742s.h(error, contextRequireContext8, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            case -203603010:
                if (errorTag.equals("TAG_REQUEST_PENDING_PURCHASE")) {
                    if (C5742s.r0(error)) {
                        Purchase purchase = orderFixingFragment.latestPurchase;
                        if (purchase != null) {
                            List<PhotoItem> listE = orderFixingFragment.X0().v3().e();
                            if (listE == null) {
                                break;
                            } else {
                                int size = listE.size();
                                PhotoMasterResponse photoMasterResponseE = orderFixingFragment.X0().Z2().e();
                                if (photoMasterResponseE == null || (strA = I0.a(photoMasterResponseE, size)) == null) {
                                    break;
                                } else if (C4448t.a(purchase.b().get(0), strA)) {
                                    orderFixingFragment.U1(purchase);
                                    orderFixingFragment.W1();
                                } else {
                                    orderFixingFragment.Y0();
                                }
                            }
                        } else {
                            break;
                        }
                    } else {
                        Context contextRequireContext9 = orderFixingFragment.requireContext();
                        C4448t.e(contextRequireContext9, "requireContext(...)");
                        M.s(contextRequireContext9, error, new Ka.a() { // from class: Y9.G
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.f1();
                            }
                        }, new Ka.a() { // from class: Y9.I
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.g1();
                            }
                        }, N.DIALOG, null, false, 96, null);
                    }
                } else if (C5742s.p0(error)) {
                    Z.Companion companion5 = Z.INSTANCE;
                    Context contextRequireContext10 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext10, "requireContext(...)");
                    companion5.d(C5742s.h(error, contextRequireContext10, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Z.Companion companion6 = Z.INSTANCE;
                    Context contextRequireContext11 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext11, "requireContext(...)");
                    companion6.d(C5742s.h(error, contextRequireContext11, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            case 681053072:
                if (errorTag.equals("TAG_REQUEST_REGISTER_PENDING_PURCHASE")) {
                    if (C5742s.n0(error) || C5742s.p0(error)) {
                        Z zB2 = Z.INSTANCE.b(new l() { // from class: Y9.J
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.h1(error, orderFixingFragment, (K8.Z.a) obj);
                            }
                        });
                        zB2.g0(new Ka.a() { // from class: Y9.K
                            @Override // Ka.a
                            public final Object invoke() {
                                return OrderFixingFragment.i1(this.f13713a);
                            }
                        });
                        zB2.L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    } else {
                        Z zB3 = Z.INSTANCE.b(new l() { // from class: Y9.L
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.j1(error, orderFixingFragment, (K8.Z.a) obj);
                            }
                        });
                        zB3.p(new l() { // from class: Y9.y
                            @Override // Ka.l
                            public final Object invoke(Object obj) {
                                return OrderFixingFragment.k1(this.f13765a, it, (String) obj);
                            }
                        });
                        zB3.L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                    }
                } else if (C5742s.p0(error)) {
                    Z.Companion companion7 = Z.INSTANCE;
                    Context contextRequireContext12 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext12, "requireContext(...)");
                    companion7.d(C5742s.h(error, contextRequireContext12, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Z.Companion companion8 = Z.INSTANCE;
                    Context contextRequireContext13 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext13, "requireContext(...)");
                    companion8.d(C5742s.h(error, contextRequireContext13, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
            default:
                if (C5742s.p0(error)) {
                    Z.Companion companion9 = Z.INSTANCE;
                    Context contextRequireContext14 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext14, "requireContext(...)");
                    companion9.d(C5742s.h(error, contextRequireContext14, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                } else {
                    Z.Companion companion10 = Z.INSTANCE;
                    Context contextRequireContext15 = orderFixingFragment.requireContext();
                    C4448t.e(contextRequireContext15, "requireContext(...)");
                    companion10.d(C5742s.h(error, contextRequireContext15, false, null, 6, null)).L(orderFixingFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
                }
                break;
        }
        return G.f62060a;
    }

    static /* synthetic */ void Z1(OrderFixingFragment orderFixingFragment, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        orderFixingFragment.Y1(z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.V1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a2(OrderFixingFragment orderFixingFragment, ClearEditTextView clearEditTextView, boolean z10) {
        TextView emailAddressTitle = orderFixingFragment.T0().f52537R;
        C4448t.e(emailAddressTitle, "emailAddressTitle");
        f1.d(emailAddressTitle, (z10 || clearEditTextView.getText().length() > 0) ? R$color.f37726b4 : R$color.f37729g3);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(Throwable th, OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(th, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b2(OrderFixingFragment orderFixingFragment, EditText edit) {
        C4448t.f(edit, "edit");
        orderFixingFragment.S0(true);
        Editable text = edit.getText();
        C4448t.e(text, "getText(...)");
        orderFixingFragment.d2(text.length() > 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.Q0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c2(ClearEditTextView clearEditTextView, int i10) {
        if (i10 == 6) {
            clearEditTextView.clearFocus();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(OrderFixingFragment orderFixingFragment, A8.b bVar) {
        p283v8.d dVarU0 = orderFixingFragment.U0();
        ActionCreate[] actions = bVar.getActions();
        dVarU0.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, "TAG_CHECKOUT_PHOTO_BILLING");
        return G.f62060a;
    }

    private final void d2(boolean enable) {
        T0().f52538S.setEnabled(enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e2() {
        Z zB = Z.INSTANCE.b(new l() { // from class: Y9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.f2(this.f13749a, (K8.Z.a) obj);
            }
        });
        zB.p(new l() { // from class: Y9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.g2(this.f13750a, (String) obj);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f2(OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R$string.label_no_card_holder_dialog_message));
        build.c(true);
        build.d(true);
        String string = orderFixingFragment.getString(R$string.label_no_card_holder_dialog_button_message);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g2(OrderFixingFragment orderFixingFragment, String it) {
        C4448t.f(it, "it");
        orderFixingFragment.j2();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(Throwable th, OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(th, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h2() {
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: Y9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.i2(this.f13743a, (K8.Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(OrderFixingFragment orderFixingFragment) {
        orderFixingFragment.Q0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i2(OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(orderFixingFragment.getString(R$string.label_mail_entry_error));
        build.e(false);
        build.d(false);
        String string = orderFixingFragment.getString(R$string.label_close);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j1(Throwable th, OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(th, contextRequireContext, false, null, 6, null));
        String string = orderFixingFragment.getString(R$string.label_reload);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    private final void j2() {
        CreditInfoActivity.Companion companion = CreditInfoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        startActivityForResult(CreditInfoActivity.Companion.b(companion, contextRequireContext, null, 2, null), 1001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(OrderFixingFragment orderFixingFragment, A8.b bVar, String str) {
        C4448t.f(str, "<unused var>");
        p283v8.d dVarU0 = orderFixingFragment.U0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarU0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, "TAG_REQUEST_REGISTER_PENDING_PURCHASE", 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1(Throwable th, OrderFixingFragment orderFixingFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Context contextRequireContext = orderFixingFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(th, contextRequireContext, false, null, 6, null));
        build.e(false);
        build.d(false);
        String string = orderFixingFragment.getString(R$string.label_close);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(OrderFixingFragment orderFixingFragment, A8.b bVar) {
        p283v8.d dVarU0 = orderFixingFragment.U0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarU0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(OrderFixingFragment orderFixingFragment, L7.U photoCategory) {
        C4448t.f(photoCategory, "photoCategory");
        Group cdOnlyGroup = orderFixingFragment.T0().f52522C;
        C4448t.e(cdOnlyGroup, "cdOnlyGroup");
        L7.U u10 = L7.U.CD;
        cdOnlyGroup.setVisibility(photoCategory == u10 ? 0 : 8);
        Group cdOnlyDeliveryGroup = orderFixingFragment.T0().f52521B;
        C4448t.e(cdOnlyDeliveryGroup, "cdOnlyDeliveryGroup");
        cdOnlyDeliveryGroup.setVisibility(photoCategory == u10 ? 0 : 8);
        TextView subtotalAmountNotes = orderFixingFragment.T0().f52553h0;
        C4448t.e(subtotalAmountNotes, "subtotalAmountNotes");
        subtotalAmountNotes.setVisibility(photoCategory == L7.U.DL ? 0 : 8);
        orderFixingFragment.T0().f52550e0.setText(photoCategory == u10 ? orderFixingFragment.getString(R$string.label_cd_set_count) : orderFixingFragment.getString(R$string.label_download));
        orderFixingFragment.T0().f52563r0.setText(photoCategory == u10 ? orderFixingFragment.getString(R$string.label_cd_product_set_count) : orderFixingFragment.getString(R$string.label_photo_order_count));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p1(OrderFixingFragment orderFixingFragment, PhotoOrderRegistResponse it) {
        C4448t.f(it, "it");
        TextView productSum = orderFixingFragment.T0().f52549d0;
        C4448t.e(productSum, "productSum");
        f1.i(productSum, R$string.unit_yen, it.Jn());
        TextView productSum2 = orderFixingFragment.T0().f52549d0;
        C4448t.e(productSum2, "productSum");
        productSum2.setVisibility(orderFixingFragment.X0().a3().e() == L7.U.CD ? 0 : 8);
        orderFixingFragment.T0().f52528I.setText(orderFixingFragment.getString(R$string.unit_yen, Integer.valueOf(it.In())));
        orderFixingFragment.T0().f52523D.setText(orderFixingFragment.getString(R$string.unit_yen, Integer.valueOf(it.Hn())));
        orderFixingFragment.T0().f52567x.setText(orderFixingFragment.getString(R$string.unit_yen, Integer.valueOf(it.Kn())));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(OrderFixingFragment orderFixingFragment, p337za.v vVar) {
        String string;
        C4448t.f(vVar, "<destruct>");
        L7.U u10 = (L7.U) vVar.a();
        List list = (List) vVar.b();
        Integer num = (Integer) vVar.c();
        if (u10 == null || list == null || num == null) {
            return G.f62060a;
        }
        TextView textView = orderFixingFragment.T0().f52548c0;
        int i10 = b.f45925b[u10.ordinal()];
        if (i10 == 1) {
            string = orderFixingFragment.getString(R$string.label_product_set_count_cd, num);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = orderFixingFragment.getString(R$string.label_product_set_count, Integer.valueOf(list.size()));
        }
        textView.setText(string);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(OrderFixingFragment orderFixingFragment, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        String strA;
        TextView textView = orderFixingFragment.T0().f52542W;
        if (photoPaymentMethodEnum == null) {
            strA = orderFixingFragment.getString(R$string.label_not_assign_payment_method);
        } else {
            Context contextRequireContext = orderFixingFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            strA = J0.a(photoPaymentMethodEnum, contextRequireContext);
        }
        textView.setText(strA);
        TextView convenienceStoreName = orderFixingFragment.T0().f52525F;
        C4448t.e(convenienceStoreName, "convenienceStoreName");
        convenienceStoreName.setVisibility(photoPaymentMethodEnum == PhotoPaymentMethodEnum.CVS ? 0 : 8);
        TextView creditCardNumber = orderFixingFragment.T0().f52526G;
        C4448t.e(creditCardNumber, "creditCardNumber");
        PhotoPaymentMethodEnum photoPaymentMethodEnum2 = PhotoPaymentMethodEnum.CARD;
        creditCardNumber.setVisibility(photoPaymentMethodEnum == photoPaymentMethodEnum2 ? 0 : 8);
        TextView paymentCreditMethod = orderFixingFragment.T0().f52541V;
        C4448t.e(paymentCreditMethod, "paymentCreditMethod");
        paymentCreditMethod.setVisibility(photoPaymentMethodEnum == photoPaymentMethodEnum2 ? 0 : 8);
        Group paymentMethodGroup = orderFixingFragment.T0().f52544Y;
        C4448t.e(paymentMethodGroup, "paymentMethodGroup");
        paymentMethodGroup.setVisibility(photoPaymentMethodEnum != PhotoPaymentMethodEnum.GOOGLE_PLAY_BILLING ? 0 : 8);
        Z1(orderFixingFragment, photoPaymentMethodEnum == photoPaymentMethodEnum2, false, 2, null);
        if (photoPaymentMethodEnum == photoPaymentMethodEnum2) {
            orderFixingFragment.V1();
        } else {
            orderFixingFragment.d2(true);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(OrderFixingFragment orderFixingFragment, CreditCardResponse it) {
        C4448t.f(it, "it");
        orderFixingFragment.T0().f52526G.setText(it.Gn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(OrderFixingFragment orderFixingFragment, GetCreditCardEmailResponse it) {
        CreditCardResponse creditCardResponseE;
        C4448t.f(it, "it");
        if (orderFixingFragment.X0().T2().e() == null || C4448t.a(orderFixingFragment.X0().T2().e(), Boolean.FALSE)) {
            ClearEditTextView clearEditTextView = orderFixingFragment.T0().f52536Q;
            String emailAddress = it.getEmailAddress();
            if (emailAddress == null) {
                emailAddress = "";
            }
            clearEditTextView.setText(emailAddress);
        }
        PhotoPaymentMethodEnum photoPaymentMethodEnumE = orderFixingFragment.X0().u3().e();
        PhotoPaymentMethodEnum photoPaymentMethodEnum = PhotoPaymentMethodEnum.CARD;
        orderFixingFragment.Y1(photoPaymentMethodEnumE == photoPaymentMethodEnum && (creditCardResponseE = orderFixingFragment.X0().K2().e()) != null && C5735o.a(creditCardResponseE), orderFixingFragment.T0().f52536Q.getText().length() > 0);
        orderFixingFragment.d2(orderFixingFragment.X0().u3().e() != photoPaymentMethodEnum || orderFixingFragment.T0().f52536Q.getText().length() > 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u1(OrderFixingFragment orderFixingFragment, PhotoPaymentConvenienceStore it) {
        C4448t.f(it, "it");
        orderFixingFragment.T0().f52525F.setText(it.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(OrderFixingFragment orderFixingFragment, PhotoAddressInfo it) {
        C4448t.f(it, "it");
        orderFixingFragment.T0().f52529J.setText(orderFixingFragment.getString(R$string.label_order_fixing_full_name_sama, it.getLastName() + it.getFirstName()));
        orderFixingFragment.T0().f52530K.setText(it.getKana().length() > 0 ? orderFixingFragment.getString(R$string.label_order_fixing_name_kana_title, it.getKana()) : "");
        orderFixingFragment.T0().f52547b0.setText(it.getPostalCode().b());
        orderFixingFragment.T0().f52566w.setText(it.getStateProvinceName() + " " + it.getLine1() + it.getLine2());
        orderFixingFragment.T0().f52546a0.setText(it.getPhoneNumber());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(OrderFixingFragment orderFixingFragment, PhotoDeliveryTimeBand it) {
        C4448t.f(it, "it");
        orderFixingFragment.T0().f52531L.setText(it.getName());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x1(OrderFixingFragment orderFixingFragment, PhotoOrderAuthorizeResponse it) {
        C4448t.f(it, "it");
        OrderFixingFragmentArgs.Companion companion = OrderFixingFragmentArgs.INSTANCE;
        Bundle arguments = orderFixingFragment.getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderFixingFragmentArgs orderFixingFragmentArgsA = companion.a(arguments);
        O1.d.a(orderFixingFragment).M(R$id.action_orderFixingFragment_to_authorizeWebViewFragment, new AuthorizeWebViewFragmentArgs(orderFixingFragmentArgsA.getFromReorder(), orderFixingFragmentArgsA.getFromOrderCompleteCdBuyButton()).c());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y1(OrderFixingFragment orderFixingFragment, PhotoOrderCheckoutResponse it) {
        C4448t.f(it, "it");
        OrderFixingFragmentArgs.Companion companion = OrderFixingFragmentArgs.INSTANCE;
        Bundle arguments = orderFixingFragment.getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        OrderFixingFragmentArgs orderFixingFragmentArgsA = companion.a(arguments);
        OrderCompleteFragmentArgs orderCompleteFragmentArgs = new OrderCompleteFragmentArgs(orderFixingFragmentArgsA.getFromReorder(), orderFixingFragmentArgsA.getFromOrderCompleteCdBuyButton(), false, 4, null);
        Purchase purchase = orderFixingFragment.latestPurchase;
        if (purchase != null) {
            C2498h c2498hA = C2498h.b().b(purchase.e()).a();
            C4448t.e(c2498hA, "build(...)");
            AbstractC2492b abstractC2492b = orderFixingFragment.billingClient;
            if (abstractC2492b == null) {
                C4448t.w("billingClient");
                abstractC2492b = null;
            }
            abstractC2492b.a(c2498hA, new InterfaceC2499i() { // from class: Y9.t
                @Override // com.android.billingclient.api.InterfaceC2499i
                public final void a(C2497g c2497g, String str) {
                    OrderFixingFragment.z1(c2497g, str);
                }
            });
        }
        O1.d.a(orderFixingFragment).M(R$id.action_orderFixingFragment_to_orderCompleteFragment, orderCompleteFragmentArgs.d());
        orderFixingFragment.Q1();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(C2497g c2497g, String str) {
        C4448t.f(c2497g, "<unused var>");
        C4448t.f(str, "<unused var>");
    }

    public final N5 T0() {
        N5 n10 = this.binding;
        if (n10 != null) {
            return n10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d U0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U V0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 W0() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore X0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void X1(N5 n10) {
        C4448t.f(n10, "<set-?>");
        this.binding = n10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        A0.z(X0().a(), this, new l() { // from class: Y9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.Z0(this.f13730a, (A8.b) obj);
            }
        });
        LiveData<L7.U> liveDataA3 = X0().a3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA3, viewLifecycleOwner, new l() { // from class: Y9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.o1(this.f13724a, (L7.U) obj);
            }
        });
        LiveData<PhotoOrderRegistResponse> liveDataC3 = X0().c3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataC3, viewLifecycleOwner2, new l() { // from class: Y9.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.p1(this.f13725a, (PhotoOrderRegistResponse) obj);
            }
        });
        LiveData liveDataK = A0.k(X0().a3(), X0().v3(), X0().F2());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataK, viewLifecycleOwner3, new l() { // from class: Y9.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.q1(this.f13726a, (p337za.v) obj);
            }
        });
        LiveData<PhotoPaymentMethodEnum> liveDataU3 = X0().u3();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.B(liveDataU3, viewLifecycleOwner4, new l() { // from class: Y9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.r1(this.f13727a, (PhotoPaymentMethodEnum) obj);
            }
        });
        LiveData<CreditCardResponse> liveDataK2 = X0().K2();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataK2, viewLifecycleOwner5, new l() { // from class: Y9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.s1(this.f13731a, (CreditCardResponse) obj);
            }
        });
        LiveData<GetCreditCardEmailResponse> liveDataU2 = X0().U2();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataU2, viewLifecycleOwner6, new l() { // from class: Y9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.t1(this.f13732a, (GetCreditCardEmailResponse) obj);
            }
        });
        LiveData<PhotoPaymentConvenienceStore> liveDataS3 = X0().s3();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataS3, viewLifecycleOwner7, new l() { // from class: Y9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.u1(this.f13733a, (PhotoPaymentConvenienceStore) obj);
            }
        });
        LiveData<PhotoAddressInfo> liveDataW3 = X0().w3();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataW3, viewLifecycleOwner8, new l() { // from class: Y9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.v1(this.f13734a, (PhotoAddressInfo) obj);
            }
        });
        LiveData<PhotoDeliveryTimeBand> liveDataT3 = X0().t3();
        InterfaceC2340m viewLifecycleOwner9 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        A0.z(liveDataT3, viewLifecycleOwner9, new l() { // from class: Y9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.w1(this.f13735a, (PhotoDeliveryTimeBand) obj);
            }
        });
        LiveData<PhotoOrderAuthorizeResponse> liveDataB2 = X0().B2();
        InterfaceC2340m viewLifecycleOwner10 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner10, "getViewLifecycleOwner(...)");
        A0.z(liveDataB2, viewLifecycleOwner10, new l() { // from class: Y9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.x1(this.f13742a, (PhotoOrderAuthorizeResponse) obj);
            }
        });
        LiveData<PhotoOrderCheckoutResponse> liveDataJ2 = X0().J2();
        InterfaceC2340m viewLifecycleOwner11 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner11, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ2, viewLifecycleOwner11, new l() { // from class: Y9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.y1(this.f13763a, (PhotoOrderCheckoutResponse) obj);
            }
        });
        LiveData<Boolean> liveDataE3 = X0().E3();
        InterfaceC2340m viewLifecycleOwner12 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner12, "getViewLifecycleOwner(...)");
        A0.z(liveDataE3, viewLifecycleOwner12, new l() { // from class: Y9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.A1(this.f13710a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<String> liveDataD3 = X0().d3();
        InterfaceC2340m viewLifecycleOwner13 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner13, "getViewLifecycleOwner(...)");
        A0.z(liveDataD3, viewLifecycleOwner13, new l() { // from class: Y9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.C1(this.f13722a, (String) obj);
            }
        });
        LiveData<PhotoGooglePlayBillingPurchaseProductTokenResponse> liveDataE4 = X0().e3();
        InterfaceC2340m viewLifecycleOwner14 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner14, "getViewLifecycleOwner(...)");
        A0.z(liveDataE4, viewLifecycleOwner14, new l() { // from class: Y9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OrderFixingFragment.F1(this.f13723a, (PhotoGooglePlayBillingPurchaseProductTokenResponse) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            p283v8.d.c(U0(), new ActionCreate[]{W0().T()}, null, null, 6, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        S0(false);
        this.billingServiceReconnectHandler = new Handler(Looper.getMainLooper());
        AbstractC2492b abstractC2492bA = AbstractC2492b.d(requireContext()).d(this.purchasesUpdatedListener).c(C2501k.c().b().a()).b().a();
        this.billingClient = abstractC2492bA;
        if (abstractC2492bA == null) {
            C4448t.w("billingClient");
            abstractC2492bA = null;
        }
        abstractC2492bA.g(this.billingClientStateListener);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        X1((N5) androidx.databinding.f.e(inflater, R$layout.fragment_order_fixing, container, false));
        U.x1(V0(), "Onlinephoto_Order_Definition", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_FIX_ORDER);
        return T0().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.billingServiceReconnectHandler;
        AbstractC2492b abstractC2492b = null;
        if (handler == null) {
            C4448t.w("billingServiceReconnectHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        AbstractC2492b abstractC2492b2 = this.billingClient;
        if (abstractC2492b2 == null) {
            C4448t.w("billingClient");
        } else {
            abstractC2492b = abstractC2492b2;
        }
        abstractC2492b.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = T0().f52565t0;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new g());
        Button buttonPaymentMethodsChange = T0().f52520A;
        C4448t.e(buttonPaymentMethodsChange, "buttonPaymentMethodsChange");
        buttonPaymentMethodsChange.setOnClickListener(new d());
        Button buttonDeliveryChange = T0().f52568y;
        C4448t.e(buttonDeliveryChange, "buttonDeliveryChange");
        buttonDeliveryChange.setOnClickListener(new e());
        Button buttonDeliveryTimeChange = T0().f52569z;
        C4448t.e(buttonDeliveryTimeChange, "buttonDeliveryTimeChange");
        buttonDeliveryTimeChange.setOnClickListener(new f());
        TextView next = T0().f52538S;
        C4448t.e(next, "next");
        next.setOnClickListener(new h(next, this));
        TextView downloadCaution = T0().f52533N;
        C4448t.e(downloadCaution, "downloadCaution");
        downloadCaution.setVisibility(X0().a3().e() == L7.U.DL ? 0 : 8);
        final LinkTextView linkTextView = T0().f52539T;
        L7.U uE = X0().a3().e();
        int i10 = uE == null ? -1 : b.f45925b[uE.ordinal()];
        if (i10 == 1) {
            linkTextView.setText(getString(R$string.label_order_fixing_cd_notes));
        } else if (i10 == 2) {
            linkTextView.setText(getString(R$string.label_order_fixing_download_notes));
        }
        linkTextView.v();
        linkTextView.s(R$string.label_order_fixing_notes_link_specified_commerce, R$color.f37725b3, false, new Ka.a() { // from class: Y9.g
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.H1(linkTextView, this);
            }
        });
        linkTextView.s(R$string.label_order_fixing_notes_link_consents, R$color.f37725b3, false, new Ka.a() { // from class: Y9.h
            @Override // Ka.a
            public final Object invoke() {
                return OrderFixingFragment.I1(linkTextView, this);
            }
        });
    }
}
