package jp.tokyodisneyresort.portalapp.ui.purchasehistory;

import B8.b;
import I8.q0;
import Ka.l;
import L8.Y;
import L8.h0;
import O7.y0;
import P9.PhotoPendingPurchaseData;
import P9.j;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import Ua.s;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.g;
import com.android.billingclient.api.i;
import com.android.billingclient.api.k;
import com.android.billingclient.api.o;
import com.android.billingclient.api.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1272b0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1827r3;
import p079za.G;
import x7.t0;

/* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001=\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J)\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/utils/b0;", "<init>", "()V", "Lza/G;", "X4", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/t0;", "F", "Lx7/t0;", "binding", "Lw8/d;", "G", "Lw8/d;", "U4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "V4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PurchaseHistoryStore;)V", "sharedStore", "Lx8/r3;", "I", "Lx8/r3;", "T4", "()Lx8/r3;", "setActionCreator", "(Lx8/r3;)V", "actionCreator", "Lcom/android/billingclient/api/b;", "J", "Lcom/android/billingclient/api/b;", "billingClient", "Landroid/os/Handler;", "V", "Landroid/os/Handler;", "billingServiceReconnectHandler", "", "W", "reconnectMilliseconds", "jp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b", "X", "Ljp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b;", "billingClientStateListener", "", "Y", "Ljava/lang/String;", "latestPurchaseToken", "Z", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PurchaseHistoryActivity extends q0 implements InterfaceC1272b0 {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private t0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public PurchaseHistoryStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public C1827r3 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private com.android.billingclient.api.b billingClient;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private Handler billingServiceReconnectHandler;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private long reconnectMilliseconds = 1000;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final b billingClientStateListener = new b();

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private String latestPurchaseToken = "";

    /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/purchasehistory/PurchaseHistoryActivity$b", "Lcom/android/billingclient/api/d;", "Lza/G;", "d", "()V", "Lcom/android/billingclient/api/g;", "billingResult", "a", "(Lcom/android/billingclient/api/g;)V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements com.android.billingclient.api.d {
        b() {
        }

        private final void d() {
            Handler handler = PurchaseHistoryActivity.this.billingServiceReconnectHandler;
            if (handler == null) {
                C1346t.w("billingServiceReconnectHandler");
                handler = null;
            }
            final PurchaseHistoryActivity purchaseHistoryActivity = PurchaseHistoryActivity.this;
            handler.postDelayed(new Runnable() { // from class: ka.n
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
            com.android.billingclient.api.b bVar2 = purchaseHistoryActivity.billingClient;
            if (bVar2 == null) {
                C1346t.w("billingClient");
                bVar2 = null;
            }
            bVar2.g(bVar);
        }

        public void a(com.android.billingclient.api.g billingResult) {
            C1346t.f(billingResult, "billingResult");
            PurchaseHistoryActivity.this.reconnectMilliseconds = 1000L;
        }

        public void b() {
            d();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PurchaseHistoryActivity.this.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, PurchaseHistoryActivity.this, y0.g, null, null, 12, null), 1002);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.appcompat.app.c cVar = PurchaseHistoryActivity.this;
            cVar.startActivity(TpsWebViewActivity.INSTANCE.e(cVar));
            PurchaseHistoryActivity.this.X2().w1("ParkShopping_PurchaseHistory");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PurchaseHistoryActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PurchaseHistoryActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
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

        public f(View view, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.a = view;
            this.b = purchaseHistoryActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            y0 y0Var = y0.J;
            androidx.appcompat.app.c cVar = this.b;
            InterfaceC1272b0.a.d(cVar, cVar, y0Var, null, null, n.c.b, 12, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PurchaseHistoryActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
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

        public g(View view, PurchaseHistoryActivity purchaseHistoryActivity) {
            this.a = view;
            this.b = purchaseHistoryActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            com.android.billingclient.api.b bVar = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            com.android.billingclient.api.b bVar2 = this.b.billingClient;
            if (bVar2 == null) {
                C1346t.w("billingClient");
            } else {
                bVar = bVar2;
            }
            bVar.f(r.a().b("inapp").a(), this.b.new h());
        }
    }

    /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class h implements com.android.billingclient.api.n {

        /* JADX INFO: compiled from: PurchaseHistoryActivity.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class a implements i {
            public static final a a = new a();

            a() {
            }

            public final void a(com.android.billingclient.api.g gVar, String str) {
                C1346t.f(gVar, "<unused var>");
                C1346t.f(str, "<unused var>");
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(((Purchase) t).d()), Long.valueOf(((Purchase) t2).d()));
            }
        }

        h() {
        }

        /* JADX WARN: Type inference failed for: r4v5, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity] */
        public final void a(com.android.billingclient.api.g billingResult, List<Purchase> purchases) {
            boolean z;
            C1346t.f(billingResult, "billingResult");
            C1346t.f(purchases, "purchases");
            if (billingResult.c() != 0) {
                androidx.appcompat.app.c cVar = PurchaseHistoryActivity.this;
                cVar.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, cVar, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                return;
            }
            if (purchases != null && purchases.isEmpty()) {
                z = false;
                break;
            }
            Iterator<T> it = purchases.iterator();
            do {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                z = true;
            } while (((Purchase) it.next()).c() != 1);
            if (purchases.isEmpty() || !z) {
                androidx.appcompat.app.c cVar2 = PurchaseHistoryActivity.this;
                cVar2.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, cVar2, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                return;
            }
            List listT0 = C1321q.T0(purchases, new b());
            ?? r4 = PurchaseHistoryActivity.this;
            Iterator it2 = listT0.iterator();
            if (it2.hasNext()) {
                Purchase purchase = (Purchase) it2.next();
                if (purchase.g()) {
                    com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(purchase.e()).a();
                    C1346t.e(hVarA, "build(...)");
                    com.android.billingclient.api.b bVar = ((PurchaseHistoryActivity) r4).billingClient;
                    if (bVar == null) {
                        C1346t.w("billingClient");
                        bVar = null;
                    }
                    bVar.a(hVarA, a.a);
                    r4.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, r4, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                    return;
                }
                if (v7.f.a.H().contains(purchase.e())) {
                    r4.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, r4, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
                    return;
                }
                ((PurchaseHistoryActivity) r4).latestPurchaseToken = purchase.e();
                p066w8.d dVarU4 = r4.U4();
                C1827r3 c1827r3T4 = r4.T4();
                String strE = purchase.e();
                C1346t.e(strE, "getPurchaseToken(...)");
                Object obj = purchase.b().get(0);
                C1346t.e(obj, "get(...)");
                p066w8.d.c(dVarU4, new ActionCreate[]{c1827r3T4.f(strE, (String) obj)}, null, "error_tag_request_pending_purchase", 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W4(com.android.billingclient.api.g gVar, List list) {
        C1346t.f(gVar, "<unused var>");
    }

    private final void X4() {
        C1960z0.z(V4().a(), this, new l() { // from class: ka.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.Y4(this.a, (b) obj);
            }
        });
        C1960z0.z(V4().F(), this, new l() { // from class: ka.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.f5(this.a, (PhotoPendingPurchaseData) obj);
            }
        });
        C1960z0.z(V4().E(), this, new l() { // from class: ka.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PurchaseHistoryActivity.i5(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Y4(final PurchaseHistoryActivity purchaseHistoryActivity, final B8.b it) {
        C1346t.f(it, "it");
        Throwable error = it.getError();
        String errorTag = it.getErrorTag();
        if (C1346t.a(errorTag, "error_tag_request_checkout")) {
            if (C1946s.m0(error)) {
                purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
            } else if (C1946s.n0(error) || C1946s.o0(error) || C1946s.l0(error) || C1946s.q0(error) || C1946s.j0(error)) {
                final Y yB = Y.INSTANCE.b(new l() { // from class: ka.j
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return PurchaseHistoryActivity.d5(it, purchaseHistoryActivity, (Y.a) obj);
                    }
                });
                yB.g0(new Ka.a() { // from class: ka.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.e5(yB, purchaseHistoryActivity);
                    }
                });
                yB.N(purchaseHistoryActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            } else if (C1946s.t0(error)) {
                Y.INSTANCE.d(C1946s.h(it.getError(), purchaseHistoryActivity, false, null, 6, null)).N(purchaseHistoryActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            } else {
                K.s(purchaseHistoryActivity, error, new Ka.a() { // from class: ka.l
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.Z4(this.a);
                    }
                }, new Ka.a() { // from class: ka.m
                    @Override // Ka.a
                    public final Object invoke() {
                        return PurchaseHistoryActivity.a5(this.a, it);
                    }
                }, L.DIALOG, null, false, 96, null);
            }
        } else if (!C1346t.a(errorTag, "error_tag_request_pending_purchase")) {
            K.s(purchaseHistoryActivity, error, new Ka.a() { // from class: ka.b
                @Override // Ka.a
                public final Object invoke() {
                    return PurchaseHistoryActivity.b5();
                }
            }, new Ka.a() { // from class: ka.c
                @Override // Ka.a
                public final Object invoke() {
                    return PurchaseHistoryActivity.c5(this.a, it);
                }
            }, null, null, false, 112, null);
        } else if (C1946s.s0(error)) {
            v7.f fVar = v7.f.a;
            List listE1 = C1321q.e1(fVar.H());
            listE1.add(purchaseHistoryActivity.latestPurchaseToken);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE1) {
                if (!s.i0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            fVar.b1(C1321q.b0(arrayList));
            purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        } else {
            purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Z4(PurchaseHistoryActivity purchaseHistoryActivity) {
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, true, null, null, 24, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(PurchaseHistoryActivity purchaseHistoryActivity, B8.b bVar) {
        p066w8.d dVarU4 = purchaseHistoryActivity.U4();
        ActionCreate[] actions = bVar.getActions();
        dVarU4.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, "error_tag_request_checkout");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(PurchaseHistoryActivity purchaseHistoryActivity, B8.b bVar) {
        p066w8.d dVarU4 = purchaseHistoryActivity.U4();
        ActionCreate[] actions = bVar.getActions();
        dVarU4.b((ActionCreate[]) Arrays.copyOf(actions, actions.length), u.FULL_SCREEN, "error_tag_request_pending_purchase");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G d5(B8.b bVar, PurchaseHistoryActivity purchaseHistoryActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(bVar.getError(), purchaseHistoryActivity, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G e5(Y y, PurchaseHistoryActivity purchaseHistoryActivity) {
        y.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, true, null, null, 24, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G f5(final PurchaseHistoryActivity purchaseHistoryActivity, final PhotoPendingPurchaseData photoPendingPurchaseData) {
        C1346t.f(photoPendingPurchaseData, "photoPendingPurchaseData");
        f8.s.a.f(purchaseHistoryActivity, new Ka.a() { // from class: ka.h
            @Override // Ka.a
            public final Object invoke() {
                return PurchaseHistoryActivity.g5(this.a, photoPendingPurchaseData);
            }
        }, new Ka.a() { // from class: ka.i
            @Override // Ka.a
            public final Object invoke() {
                return PurchaseHistoryActivity.h5(this.a);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(PurchaseHistoryActivity purchaseHistoryActivity, PhotoPendingPurchaseData photoPendingPurchaseData) {
        p066w8.d.c(purchaseHistoryActivity.U4(), new ActionCreate[]{purchaseHistoryActivity.T4().e(photoPendingPurchaseData)}, null, "error_tag_request_checkout", 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G h5(PurchaseHistoryActivity purchaseHistoryActivity) {
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_HISTORY, false, null, null, 28, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G i5(PurchaseHistoryActivity purchaseHistoryActivity, String it) {
        C1346t.f(it, "it");
        com.android.billingclient.api.h hVarA = com.android.billingclient.api.h.b().b(it).a();
        C1346t.e(hVarA, "build(...)");
        com.android.billingclient.api.b bVar = purchaseHistoryActivity.billingClient;
        if (bVar == null) {
            C1346t.w("billingClient");
            bVar = null;
        }
        bVar.a(hVarA, new i() { // from class: ka.d
            public final void a(g gVar, String str) {
                PurchaseHistoryActivity.j5(gVar, str);
            }
        });
        purchaseHistoryActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, purchaseHistoryActivity, j.PHOTO_PURCHASE_COMPLETE, true, null, null, 24, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(com.android.billingclient.api.g gVar, String str) {
        C1346t.f(gVar, "<unused var>");
        C1346t.f(str, "<unused var>");
    }

    public final C1827r3 T4() {
        C1827r3 c1827r3 = this.actionCreator;
        if (c1827r3 != null) {
            return c1827r3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d U4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        t0 t0Var = this.binding;
        if (t0Var == null) {
            C1346t.w("binding");
            t0Var = null;
        }
        ConstraintLayout container = t0Var.w;
        C1346t.e(container, "container");
        return container;
    }

    public final PurchaseHistoryStore V4() {
        PurchaseHistoryStore purchaseHistoryStore = this.sharedStore;
        if (purchaseHistoryStore != null) {
            return purchaseHistoryStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1002) {
            if (requestCode == 1040 && h0.INSTANCE.a(data) == h0.MOBILE_ORDER_ADDED) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_purchase_history);
        this.billingServiceReconnectHandler = new Handler(Looper.getMainLooper());
        com.android.billingclient.api.b bVarA = com.android.billingclient.api.b.d(this).c(k.c().b().a()).b().d(new o() { // from class: ka.a
            public final void a(g gVar, List list) {
                PurchaseHistoryActivity.W4(gVar, list);
            }
        }).a();
        this.billingClient = bVarA;
        t0 t0Var = null;
        if (bVarA == null) {
            C1346t.w("billingClient");
            bVarA = null;
        }
        bVarA.g(this.billingClientStateListener);
        boolean zC = C1274c0.a.c();
        t0 t0Var2 = this.binding;
        if (t0Var2 == null) {
            C1346t.w("binding");
            t0Var2 = null;
        }
        OlcToolbar toolbar = t0Var2.E;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        t0 t0Var3 = this.binding;
        if (t0Var3 == null) {
            C1346t.w("binding");
            t0Var3 = null;
        }
        TextView textReservationAndPurchaseHistory = t0Var3.D;
        C1346t.e(textReservationAndPurchaseHistory, "textReservationAndPurchaseHistory");
        textReservationAndPurchaseHistory.setOnClickListener(new c());
        t0 t0Var4 = this.binding;
        if (t0Var4 == null) {
            C1346t.w("binding");
            t0Var4 = null;
        }
        TextView mobileOrderHistoryText = t0Var4.y;
        C1346t.e(mobileOrderHistoryText, "mobileOrderHistoryText");
        v8.b bVar = v8.b.a;
        mobileOrderHistoryText.setVisibility(bVar.d() ? 0 : 8);
        t0 t0Var5 = this.binding;
        if (t0Var5 == null) {
            C1346t.w("binding");
            t0Var5 = null;
        }
        View mobileOrderDivider = t0Var5.x;
        C1346t.e(mobileOrderDivider, "mobileOrderDivider");
        t0 t0Var6 = this.binding;
        if (t0Var6 == null) {
            C1346t.w("binding");
            t0Var6 = null;
        }
        TextView mobileOrderHistoryText2 = t0Var6.y;
        C1346t.e(mobileOrderHistoryText2, "mobileOrderHistoryText");
        mobileOrderDivider.setVisibility(mobileOrderHistoryText2.getVisibility() == 0 ? 0 : 8);
        t0 t0Var7 = this.binding;
        if (t0Var7 == null) {
            C1346t.w("binding");
            t0Var7 = null;
        }
        TextView mobileOrderHistoryText3 = t0Var7.y;
        C1346t.e(mobileOrderHistoryText3, "mobileOrderHistoryText");
        mobileOrderHistoryText3.setOnClickListener(new f(mobileOrderHistoryText3, this));
        t0 t0Var8 = this.binding;
        if (t0Var8 == null) {
            C1346t.w("binding");
            t0Var8 = null;
        }
        View photoDivider = t0Var8.z;
        C1346t.e(photoDivider, "photoDivider");
        t0 t0Var9 = this.binding;
        if (t0Var9 == null) {
            C1346t.w("binding");
            t0Var9 = null;
        }
        TextView textPhotoPurchaseHistory = t0Var9.C;
        C1346t.e(textPhotoPurchaseHistory, "textPhotoPurchaseHistory");
        photoDivider.setVisibility(textPhotoPurchaseHistory.getVisibility() == 0 ? 0 : 8);
        t0 t0Var10 = this.binding;
        if (t0Var10 == null) {
            C1346t.w("binding");
            t0Var10 = null;
        }
        TextView textPhotoPurchaseHistory2 = t0Var10.C;
        C1346t.e(textPhotoPurchaseHistory2, "textPhotoPurchaseHistory");
        textPhotoPurchaseHistory2.setOnClickListener(new g(textPhotoPurchaseHistory2, this));
        t0 t0Var11 = this.binding;
        if (t0Var11 == null) {
            C1346t.w("binding");
            t0Var11 = null;
        }
        TextView textMerchandisePurchaseHistory = t0Var11.B;
        C1346t.e(textMerchandisePurchaseHistory, "textMerchandisePurchaseHistory");
        textMerchandisePurchaseHistory.setOnClickListener(new d());
        t0 t0Var12 = this.binding;
        if (t0Var12 == null) {
            C1346t.w("binding");
            t0Var12 = null;
        }
        TextView textMerchandisePurchaseHistory2 = t0Var12.B;
        C1346t.e(textMerchandisePurchaseHistory2, "textMerchandisePurchaseHistory");
        textMerchandisePurchaseHistory2.setVisibility(!bVar.m() && zC ? 0 : 8);
        t0 t0Var13 = this.binding;
        if (t0Var13 == null) {
            C1346t.w("binding");
            t0Var13 = null;
        }
        View purchaseDivider = t0Var13.A;
        C1346t.e(purchaseDivider, "purchaseDivider");
        t0 t0Var14 = this.binding;
        if (t0Var14 == null) {
            C1346t.w("binding");
        } else {
            t0Var = t0Var14;
        }
        TextView textMerchandisePurchaseHistory3 = t0Var.B;
        C1346t.e(textMerchandisePurchaseHistory3, "textMerchandisePurchaseHistory");
        purchaseDivider.setVisibility(textMerchandisePurchaseHistory3.getVisibility() == 0 ? 0 : 8);
        X4();
        X2().w1("PurchaseHistory");
        w7.d.a.k(this, w7.b.C0);
    }

    protected void onDestroy() {
        super.onDestroy();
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
}
