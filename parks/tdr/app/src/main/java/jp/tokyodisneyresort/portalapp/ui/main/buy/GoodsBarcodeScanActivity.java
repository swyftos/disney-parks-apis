package jp.tokyodisneyresort.portalapp.ui.main.buy;

import I8.q0;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Q;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p045p9.C1536c;
import p079za.k;
import p079za.l;
import w7.d;
import x7.G;

/* JADX INFO: compiled from: GoodsBarcodeScanActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/GoodsBarcodeScanActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lx7/G;", "F", "Lx7/G;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "G", "Ldagger/android/DispatchingAndroidInjector;", "D4", "()Ldagger/android/DispatchingAndroidInjector;", "setDispatchingAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "dispatchingAndroidInjector", "Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "E4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/GoodsBarcodeScanScreenStore;)V", "sharedStore", "", "I", "Lza/k;", "F4", "()Z", "shouldOpenTps", "J", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class GoodsBarcodeScanActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private G binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> dispatchingAndroidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public GoodsBarcodeScanScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k shouldOpenTps = l.a(new Ka.a() { // from class: p9.J
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(GoodsBarcodeScanActivity.H4(this.a));
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GoodsBarcodeScanActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/buy/GoodsBarcodeScanActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "shouldOpenTps", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Z)Landroid/content/Intent;", "", "BARCODE_DATA", "Ljava/lang/String;", "KEY_SHOULD_OPEN_TPS", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, boolean shouldOpenTps) {
            C1346t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) GoodsBarcodeScanActivity.class);
            intent.putExtra("key_should_open_tps", shouldOpenTps);
            return intent;
        }

        private Companion() {
        }
    }

    private final boolean F4() {
        return ((Boolean) this.shouldOpenTps.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean G4(GoodsBarcodeScanActivity goodsBarcodeScanActivity, String barcodeValue) {
        C1346t.f(barcodeValue, "barcodeValue");
        Intent intent = new Intent();
        intent.putExtra("barcode_data", barcodeValue);
        goodsBarcodeScanActivity.setResult(-1, intent);
        if (goodsBarcodeScanActivity.F4()) {
            goodsBarcodeScanActivity.startActivity(TpsWebViewActivity.INSTANCE.a(goodsBarcodeScanActivity, barcodeValue));
            goodsBarcodeScanActivity.X2().J1(barcodeValue);
        }
        U7.a.k(goodsBarcodeScanActivity, 500L);
        goodsBarcodeScanActivity.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean H4(GoodsBarcodeScanActivity goodsBarcodeScanActivity) {
        return goodsBarcodeScanActivity.getIntent().getBooleanExtra("key_should_open_tps", false);
    }

    public final DispatchingAndroidInjector<Object> D4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.dispatchingAndroidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("dispatchingAndroidInjector");
        return null;
    }

    public final GoodsBarcodeScanScreenStore E4() {
        GoodsBarcodeScanScreenStore goodsBarcodeScanScreenStore = this.sharedStore;
        if (goodsBarcodeScanScreenStore != null) {
            return goodsBarcodeScanScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return null;
    }

    public dagger.android.a<Object> f() {
        return D4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingD = G.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        G g = null;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        Q qR = supportFragmentManager.r();
        qR.u(true);
        G g2 = this.binding;
        if (g2 == null) {
            C1346t.w("binding");
        } else {
            g = g2;
        }
        qR.b(g.x.getId(), new C1536c());
        qR.i();
        C1960z0.D(E4().D(), this, new Ka.l() { // from class: p9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GoodsBarcodeScanActivity.G4(this.a, (String) obj));
            }
        });
        X2().w1("ParkShopping_BarcodeScan");
        d.a.k(this, w7.b.H);
    }
}
