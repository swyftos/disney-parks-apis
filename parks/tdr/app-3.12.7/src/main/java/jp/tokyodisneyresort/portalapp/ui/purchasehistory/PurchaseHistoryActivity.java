package jp.tokyodisneyresort.portalapp.ui.purchasehistory;

import A8.b;
import H8.p0;
import K8.Z;
import K8.i0;
import Ka.l;
import L7.y0;
import O9.PhotoPendingPurchaseData;
import O9.j;
import Ua.s;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.billingclient.api.AbstractC2492b;
import com.android.billingclient.api.C2497g;
import com.android.billingclient.api.C2498h;
import com.android.billingclient.api.C2501k;
import com.android.billingclient.api.InterfaceC2494d;
import com.android.billingclient.api.InterfaceC2499i;
import com.android.billingclient.api.InterfaceC2504n;
import com.android.billingclient.api.InterfaceC2505o;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.r;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4367d0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5066t0;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.R3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001=\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J)\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/utils/d0;", "<init>", "()V", "Lza/G;", "V4", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/t0;", "E", "Lt7/t0;", "binding", "Lv8/d;", "F", "Lv8/d;", "S4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "T4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;)V", "sharedStore", "Lw8/R3;", "H", "Lw8/R3;", "R4", "()Lw8/R3;", "setActionCreator", "(Lw8/R3;)V", "actionCreator", "Lcom/android/billingclient/api/b;", "I", "Lcom/android/billingclient/api/b;", "billingClient", "Landroid/os/Handler;", "J", "Landroid/os/Handler;", "billingServiceReconnectHandler", "", "V", "reconnectMilliseconds", "jp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b", "W", "Ljp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b;", "billingClientStateListener", "", "X", "Ljava/lang/String;", "latestPurchaseToken", "Y", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseHistoryActivity extends p0 implements InterfaceC4367d0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5066t0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public PurchaseHistoryStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public R3 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private AbstractC2492b billingClient;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private Handler billingServiceReconnectHandler;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private long reconnectMilliseconds = 1000;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final b billingClientStateListener = new b();

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private String latestPurchaseToken = "";

    /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b", "Lcom/android/billingclient/api/d;", "Lza/G;", "d", "()V", "Lcom/android/billingclient/api/g;", "billingResult", "a", "(Lcom/android/billingclient/api/g;)V", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC2494d {
        b() {
        }

        private final void d() {
            Handler handler = PurchaseHistoryActivity.this.billingServiceReconnectHandler;
            if (handler == null) {
                C4448t.w("billingServiceReconnectHandler");
                handler = null;
            }
            final PurchaseHistoryActivity purchaseHistoryActivity = PurchaseHistoryActivity.this;
            handler.postDelayed(new Runnable() { // from class: ja.n
                @Override // java.lang.Runnable
                public final void run() {
                    PurchaseHistoryActivity.b.e(purchaseHistoryActivity, this);
                }
            }, PurchaseHistoryActivity.this.reconnectMilliseconds);
            PurchaseHistoryActivity purchaseHistoryActivity2 = PurchaseHistoryActivity.this;
            purchaseHistoryActivity2.reconnectMilliseconds = Math.min(purchaseHistoryActivity2.reconnectMilliseconds * ((long) 2), 900000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(PurchaseHistoryActivity purchaseHistoryActivity, b bVar) {
            AbstractC2492b abstractC2492b = purchaseHistoryActivity.billingClient;
            if (abstractC2492b == null) {
                C4448t.w("billingClient");
                abstractC2492b = null;
            }
            abstractC2492b.g(bVar);
        }

        @Override // com.android.billingclient.api.InterfaceC2494d
        public void a(C2497g billingResult) {
            C4448t.f(billingResult, "billingResult");
            PurchaseHistoryActivity.this.reconnectMilliseconds = 1000L;
        }

        @Override // com.android.billingclient.api.InterfaceC2494d
        public void b() {
            d();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PurchaseHistoryActivity.this.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, PurchaseHistoryActivity.this, y0.TVC2_RES_ORDER_LIST, null, null, 12, null), 1002);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PurchaseHistoryActivity purchaseHistoryActivity = PurchaseHistoryActivity.this;
            purchaseHistoryActivity.startActivity(TpsWebViewActivity.INSTANCE.e(purchaseHistoryActivity));
            U.x1(PurchaseHistoryActivity.this.W2(), "ParkShopping_PurchaseHistory", null, 2, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PurchaseHistoryActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PurchaseHistoryActivity f46320b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46321a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f46322b;

            public a(View view, f fVar) {
                this.f46321a = view;
                this.f46322b = fVar;
            }

            public final void a(Long l10) {
                this.f46321a.setOnClickListener(this.f46322b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.f46319a = view;
            this.f46320b = purchaseHistoryActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46319a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46319a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46319a, this)));
            y0 y0Var = y0.APP_MOBILE_ORDER_HISTORY;
            PurchaseHistoryActivity purchaseHistoryActivity = this.f46320b;
            InterfaceC4367d0.a.d(purchaseHistoryActivity, purchaseHistoryActivity, y0Var, null, null, n.c.f51690b, 12, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PurchaseHistoryActivity f46324b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46325a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f46326b;

            public a(View view, g gVar) {
                this.f46325a = view;
                this.f46326b = gVar;
            }

            public final void a(Long l10) {
                this.f46325a.setOnClickListener(this.f46326b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.f46323a = view;
            this.f46324b = purchaseHistoryActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            AbstractC2492b abstractC2492b = null;
            this.f46323a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46323a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46323a, this)));
            AbstractC2492b abstractC2492b2 = this.f46324b.billingClient;
            if (abstractC2492b2 == null) {
                C4448t.w("billingClient");
            } else {
                abstractC2492b = abstractC2492b2;
            }
            abstractC2492b.f(r.a().b("inapp").a(), this.f46324b.new h());
        }
    }

    /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class h implements InterfaceC2504n {

        /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a implements InterfaceC2499i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f46328a = new a();

            a() {
            }

            @Override // com.android.billingclient.api.InterfaceC2499i
            public final void a(C2497g c2497g, String str) {
                C4448t.f(c2497g, "<unused var>");
                C4448t.f(str, "<unused var>");
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((Purchase) t10).d()), Long.valueOf(((Purchase) t11).d()));
            }
        }

        h() {
        }

        @Override // com.android.billingclient.api.InterfaceC2504n
        public final void a(C2497g billingResult, List<Purchase> purchases) {
            boolean z10;
            C4448t.f(billingResult, "billingResult");
            C4448t.f(purchases, "purchases");
            if (billingResult.c() != 0) {
                PurchaseHistoryActivity purchaseHistoryActivity = PurchaseHistoryActivity.this;
                purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                return;
            }
            if (purchases != null && purchases.isEmpty()) {
                z10 = false;
                break;
            }
            Iterator<T> it = purchases.iterator();
            do {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                z10 = true;
            } while (((Purchase) it.next()).c() != 1);
            if (purchases.isEmpty() || !z10) {
                PurchaseHistoryActivity purchaseHistoryActivity2 = PurchaseHistoryActivity.this;
                purchaseHistoryActivity2.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity2, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                return;
            }
            List listT0 = C4423q.T0(purchases, new b());
            PurchaseHistoryActivity purchaseHistoryActivity3 = PurchaseHistoryActivity.this;
            Iterator it2 = listT0.iterator();
            if (it2.hasNext()) {
                Purchase purchase = (Purchase) it2.next();
                if (purchase.g()) {
                    C2498h c2498hA = C2498h.b().b(purchase.e()).a();
                    C4448t.e(c2498hA, "build(...)");
                    AbstractC2492b abstractC2492b = purchaseHistoryActivity3.billingClient;
                    if (abstractC2492b == null) {
                        C4448t.w("billingClient");
                        abstractC2492b = null;
                    }
                    abstractC2492b.a(c2498hA, a.f46328a);
                    purchaseHistoryActivity3.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity3, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                    return;
                }
                if (p230r7.g.f51057a.H().contains(purchase.e())) {
                    purchaseHistoryActivity3.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity3, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                    return;
                }
                purchaseHistoryActivity3.latestPurchaseToken = purchase.e();
                p283v8.d dVarS4 = purchaseHistoryActivity3.S4();
                R3 r3R4 = purchaseHistoryActivity3.R4();
                String strE = purchase.e();
                C4448t.e(strE, "getPurchaseToken(...)");
                String str = purchase.b().get(0);
                C4448t.e(str, "get(...)");
                p283v8.d.c(dVarS4, new ActionCreate[]{r3R4.f(strE, str)}, null, "error_tag_request_pending_purchase", 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U4(C2497g c2497g, List list) {
        C4448t.f(c2497g, "<unused var>");
    }

    private final void V4() {
        A0.z(T4().a(), this, new l() { // from class: ja.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.W4(this.f37645a, (b) obj);
            }
        });
        A0.z(T4().F(), this, new l() { // from class: ja.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.d5(this.f37646a, (PhotoPendingPurchaseData) obj);
            }
        });
        A0.z(T4().E(), this, new l() { // from class: ja.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.g5(this.f37647a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(final PurchaseHistoryActivity purchaseHistoryActivity, final A8.b it) {
        C4448t.f(it, "it");
        Throwable error = it.getError();
        String errorTag = it.getErrorTag();
        if (C4448t.a(errorTag, "error_tag_request_checkout")) {
            if (C5742s.l0(error)) {
                purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
            } else if (C5742s.m0(error) || C5742s.n0(error) || C5742s.k0(error) || C5742s.p0(error) || C5742s.i0(error)) {
                final Z zB = Z.INSTANCE.b(new l() { // from class: ja.j
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return PurchaseHistoryActivity.b5(it, purchaseHistoryActivity, (Z.a) obj);
                    }
                });
                zB.g0(new Ka.a() { // from class: ja.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.c5(zB, purchaseHistoryActivity);
                    }
                });
                zB.L(purchaseHistoryActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            } else if (C5742s.s0(error)) {
                Z.INSTANCE.d(C5742s.h(it.getError(), purchaseHistoryActivity, false, null, 6, null)).L(purchaseHistoryActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            } else {
                M.s(purchaseHistoryActivity, error, new Ka.a() { // from class: ja.l
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.X4(this.f37655a);
                    }
                }, new Ka.a() { // from class: ja.m
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.Y4(this.f37656a, it);
                    }
                }, N.DIALOG, null, false, 96, null);
            }
        } else if (!C4448t.a(errorTag, "error_tag_request_pending_purchase")) {
            M.s(purchaseHistoryActivity, error, new Ka.a() { // from class: ja.b
                @Override // Ka.a
                public final Object invoke() {
                    return PurchaseHistoryActivity.Z4();
                }
            }, new Ka.a() { // from class: ja.c
                @Override // Ka.a
                public final Object invoke() {
                    return PurchaseHistoryActivity.a5(this.f37643a, it);
                }
            }, null, null, false, 112, null);
        } else if (C5742s.r0(error)) {
            p230r7.g gVar = p230r7.g.f51057a;
            List listE1 = C4423q.e1(gVar.H());
            listE1.add(purchaseHistoryActivity.latestPurchaseToken);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE1) {
                if (!s.i0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            gVar.b1(C4423q.b0(arrayList));
            purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        } else {
            purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(PurchaseHistoryActivity purchaseHistoryActivity) {
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, true, null, null, 24, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(PurchaseHistoryActivity purchaseHistoryActivity, A8.b bVar) {
        p283v8.d dVarS4 = purchaseHistoryActivity.S4();
        ActionCreate[] actions = bVar.getActions();
        dVarS4.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, "error_tag_request_checkout");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(PurchaseHistoryActivity purchaseHistoryActivity, A8.b bVar) {
        p283v8.d dVarS4 = purchaseHistoryActivity.S4();
        ActionCreate[] actions = bVar.getActions();
        dVarS4.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), v.FULL_SCREEN, "error_tag_request_pending_purchase");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5(A8.b bVar, PurchaseHistoryActivity purchaseHistoryActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(bVar.getError(), purchaseHistoryActivity, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(Z z10, PurchaseHistoryActivity purchaseHistoryActivity) {
        z10.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, true, null, null, 24, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(final PurchaseHistoryActivity purchaseHistoryActivity, final PhotoPendingPurchaseData photoPendingPurchaseData) {
        C4448t.f(photoPendingPurchaseData, "photoPendingPurchaseData");
        p062e8.s.f33103a.f(purchaseHistoryActivity, new Ka.a() { // from class: ja.h
            @Override // Ka.a
            public final Object invoke() {
                return PurchaseHistoryActivity.e5(this.f37648a, photoPendingPurchaseData);
            }
        }, new Ka.a() { // from class: ja.i
            @Override // Ka.a
            public final Object invoke() {
                return PurchaseHistoryActivity.f5(this.f37650a);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(PurchaseHistoryActivity purchaseHistoryActivity, PhotoPendingPurchaseData photoPendingPurchaseData) {
        p283v8.d.c(purchaseHistoryActivity.S4(), new ActionCreate[]{purchaseHistoryActivity.R4().e(photoPendingPurchaseData)}, null, "error_tag_request_checkout", 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(PurchaseHistoryActivity purchaseHistoryActivity) {
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(PurchaseHistoryActivity purchaseHistoryActivity, String it) {
        C4448t.f(it, "it");
        C2498h c2498hA = C2498h.b().b(it).a();
        C4448t.e(c2498hA, "build(...)");
        AbstractC2492b abstractC2492b = purchaseHistoryActivity.billingClient;
        if (abstractC2492b == null) {
            C4448t.w("billingClient");
            abstractC2492b = null;
        }
        abstractC2492b.a(c2498hA, new InterfaceC2499i() { // from class: ja.d
            @Override // com.android.billingclient.api.InterfaceC2499i
            public final void a(C2497g c2497g, String str) {
                PurchaseHistoryActivity.h5(c2497g, str);
            }
        });
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(C2497g c2497g, String str) {
        C4448t.f(c2497g, "<unused var>");
        C4448t.f(str, "<unused var>");
    }

    public final R3 R4() {
        R3 r10 = this.actionCreator;
        if (r10 != null) {
            return r10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d S4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PurchaseHistoryStore T4() {
        PurchaseHistoryStore purchaseHistoryStore = this.sharedStore;
        if (purchaseHistoryStore != null) {
            return purchaseHistoryStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5066t0 abstractC5066t0 = this.binding;
        if (abstractC5066t0 == null) {
            C4448t.w("binding");
            abstractC5066t0 = null;
        }
        ConstraintLayout container = abstractC5066t0.f54073w;
        C4448t.e(container, "container");
        return container;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1002) {
            if (requestCode == 1040 && i0.INSTANCE.a(data) == i0.MOBILE_ORDER_ADDED) {
                setResult(resultCode, data);
                finish();
                return;
            }
            return;
        }
        if (resultCode == -1) {
            if (data != null) {
                setResult(-1, data);
            }
            onBackPressed();
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC5066t0) androidx.databinding.f.g(this, R$layout.activity_purchase_history);
        this.billingServiceReconnectHandler = new Handler(Looper.getMainLooper());
        AbstractC2492b abstractC2492bA = AbstractC2492b.d(this).c(C2501k.c().b().a()).b().d(new InterfaceC2505o() { // from class: ja.a
            @Override // com.android.billingclient.api.InterfaceC2505o
            public final void a(C2497g c2497g, List list) {
                PurchaseHistoryActivity.U4(c2497g, list);
            }
        }).a();
        this.billingClient = abstractC2492bA;
        if (abstractC2492bA == null) {
            C4448t.w("billingClient");
            abstractC2492bA = null;
        }
        abstractC2492bA.g(this.billingClientStateListener);
        boolean zC = C4369e0.f46862a.c();
        AbstractC5066t0 abstractC5066t0 = this.binding;
        if (abstractC5066t0 == null) {
            C4448t.w("binding");
            abstractC5066t0 = null;
        }
        OlcToolbar toolbar = abstractC5066t0.f54072E;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        AbstractC5066t0 abstractC5066t1 = this.binding;
        if (abstractC5066t1 == null) {
            C4448t.w("binding");
            abstractC5066t1 = null;
        }
        TextView textReservationAndPurchaseHistory = abstractC5066t1.f54071D;
        C4448t.e(textReservationAndPurchaseHistory, "textReservationAndPurchaseHistory");
        textReservationAndPurchaseHistory.setOnClickListener(new c());
        AbstractC5066t0 abstractC5066t2 = this.binding;
        if (abstractC5066t2 == null) {
            C4448t.w("binding");
            abstractC5066t2 = null;
        }
        TextView mobileOrderHistoryText = abstractC5066t2.f54075y;
        C4448t.e(mobileOrderHistoryText, "mobileOrderHistoryText");
        mobileOrderHistoryText.setOnClickListener(new f(mobileOrderHistoryText, this));
        AbstractC5066t0 abstractC5066t3 = this.binding;
        if (abstractC5066t3 == null) {
            C4448t.w("binding");
            abstractC5066t3 = null;
        }
        View photoDivider = abstractC5066t3.f54076z;
        C4448t.e(photoDivider, "photoDivider");
        AbstractC5066t0 abstractC5066t4 = this.binding;
        if (abstractC5066t4 == null) {
            C4448t.w("binding");
            abstractC5066t4 = null;
        }
        TextView textPhotoPurchaseHistory = abstractC5066t4.f54070C;
        C4448t.e(textPhotoPurchaseHistory, "textPhotoPurchaseHistory");
        photoDivider.setVisibility(textPhotoPurchaseHistory.getVisibility() == 0 ? 0 : 8);
        AbstractC5066t0 abstractC5066t5 = this.binding;
        if (abstractC5066t5 == null) {
            C4448t.w("binding");
            abstractC5066t5 = null;
        }
        TextView textPhotoPurchaseHistory2 = abstractC5066t5.f54070C;
        C4448t.e(textPhotoPurchaseHistory2, "textPhotoPurchaseHistory");
        textPhotoPurchaseHistory2.setOnClickListener(new g(textPhotoPurchaseHistory2, this));
        AbstractC5066t0 abstractC5066t6 = this.binding;
        if (abstractC5066t6 == null) {
            C4448t.w("binding");
            abstractC5066t6 = null;
        }
        TextView textMerchandisePurchaseHistory = abstractC5066t6.f54069B;
        C4448t.e(textMerchandisePurchaseHistory, "textMerchandisePurchaseHistory");
        textMerchandisePurchaseHistory.setOnClickListener(new d());
        AbstractC5066t0 abstractC5066t7 = this.binding;
        if (abstractC5066t7 == null) {
            C4448t.w("binding");
            abstractC5066t7 = null;
        }
        TextView textMerchandisePurchaseHistory2 = abstractC5066t7.f54069B;
        C4448t.e(textMerchandisePurchaseHistory2, "textMerchandisePurchaseHistory");
        textMerchandisePurchaseHistory2.setVisibility(p230r7.c.f51053a.o() && zC ? 0 : 8);
        AbstractC5066t0 abstractC5066t8 = this.binding;
        if (abstractC5066t8 == null) {
            C4448t.w("binding");
            abstractC5066t8 = null;
        }
        View purchaseDivider = abstractC5066t8.f54068A;
        C4448t.e(purchaseDivider, "purchaseDivider");
        AbstractC5066t0 abstractC5066t9 = this.binding;
        if (abstractC5066t9 == null) {
            C4448t.w("binding");
            abstractC5066t9 = null;
        }
        TextView textMerchandisePurchaseHistory3 = abstractC5066t9.f54069B;
        C4448t.e(textMerchandisePurchaseHistory3, "textMerchandisePurchaseHistory");
        purchaseDivider.setVisibility(textMerchandisePurchaseHistory3.getVisibility() == 0 ? 0 : 8);
        V4();
        U.x1(W2(), "PurchaseHistory", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.USER_PURCHASE_HISTORY);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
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
}
