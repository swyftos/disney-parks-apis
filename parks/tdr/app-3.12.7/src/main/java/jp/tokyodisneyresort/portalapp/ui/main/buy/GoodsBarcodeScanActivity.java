package jp.tokyodisneyresort.portalapp.ui.main.buy;

import H8.p0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Q;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p193o9.C4770c;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.G;
import p311xa.A0;
import p311xa.C5707a;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: GoodsBarcodeScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/GoodsBarcodeScanActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lt7/G;", "E", "Lt7/G;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "B4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "C4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;)V", "sharedStore", "", "H", "Lza/k;", "D4", "()Z", "shouldOpenTps", "I", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoodsBarcodeScanActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private G binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public GoodsBarcodeScanScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k shouldOpenTps = l.a(new Ka.a() { // from class: o9.J
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(GoodsBarcodeScanActivity.F4(this.f49547a));
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GoodsBarcodeScanActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/GoodsBarcodeScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "shouldOpenTps", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Z)Landroid/content/Intent;", "", "BARCODE_DATA", "Ljava/lang/String;", "KEY_SHOULD_OPEN_TPS", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, boolean shouldOpenTps) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) GoodsBarcodeScanActivity.class);
            intent.putExtra("key_should_open_tps", shouldOpenTps);
            return intent;
        }

        private Companion() {
        }
    }

    private final boolean D4() {
        return ((Boolean) this.shouldOpenTps.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E4(GoodsBarcodeScanActivity goodsBarcodeScanActivity, String barcodeValue) {
        C4448t.f(barcodeValue, "barcodeValue");
        Intent intent = new Intent();
        intent.putExtra("barcode_data", barcodeValue);
        goodsBarcodeScanActivity.setResult(-1, intent);
        if (goodsBarcodeScanActivity.D4()) {
            goodsBarcodeScanActivity.startActivity(TpsWebViewActivity.INSTANCE.a(goodsBarcodeScanActivity, barcodeValue));
            goodsBarcodeScanActivity.W2().K1(barcodeValue);
        }
        C5707a.k(goodsBarcodeScanActivity, 500L);
        goodsBarcodeScanActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F4(GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
        return goodsBarcodeScanActivity.getIntent().getBooleanExtra("key_should_open_tps", false);
    }

    public final DispatchingAndroidInjector<Object> B4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("dispatchingAndroidInjector");
        return null;
    }

    public final GoodsBarcodeScanScreenStore C4() {
        GoodsBarcodeScanScreenStore goodsBarcodeScanScreenStore = this.sharedStore;
        if (goodsBarcodeScanScreenStore != null) {
            return goodsBarcodeScanScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return null;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return B4();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        G gD = G.D(getLayoutInflater());
        this.binding = gD;
        if (gD == null) {
            C4448t.w("binding");
            gD = null;
        }
        setContentView(gD.o());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C4448t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        Q qR = supportFragmentManager.r();
        qR.u(true);
        G g10 = this.binding;
        if (g10 == null) {
            C4448t.w("binding");
            g10 = null;
        }
        qR.b(g10.f52094x.getId(), new C4770c());
        qR.i();
        A0.D(C4().D(), this, new Ka.l() { // from class: o9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GoodsBarcodeScanActivity.E4(this.f49546a, (String) obj));
            }
        });
        U.x1(W2(), "ParkShopping_BarcodeScan", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.BUY_SCAN_BARCODE);
    }
}
