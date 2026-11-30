package com.disney.wdpro.paymentsui.activities;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView;
import com.disney.wdpro.paymentsui.barcodescanner.ViewfinderView;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.c;
import pm.f;
import t30.e;
import t30.f0;
import t30.g0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\u0004*\u0001=\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView$a;", "<init>", "()V", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "", "Y1", "(Ljava/lang/Class;)V", "", "W1", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "outState", "onSaveInstanceState", "", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "G0", "X", "Landroid/view/View;", "view", "switchFlashlight", "(Landroid/view/View;)V", "Lnp/c;", "binding", "Lnp/c;", "isFlashActive", "Z", "Lcom/disney/wdpro/paymentsui/barcodescanner/d;", "capture", "Lcom/disney/wdpro/paymentsui/barcodescanner/d;", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView;", "barcodeScannerView", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView;", "Landroid/widget/Button;", "switchFlashlightButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/paymentsui/barcodescanner/ViewfinderView;", "viewfinderView", "Lcom/disney/wdpro/paymentsui/barcodescanner/ViewfinderView;", "", "", "analyticsContextMap", "Ljava/util/Map;", "Ljava/lang/Class;", "aService", "Ls30/a;", "mBound", "Ljava/lang/Boolean;", "com/disney/wdpro/paymentsui/activities/DpayBarcodeScanner$a", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner$a;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpayBarcodeScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpayBarcodeScanner.kt\ncom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
public final class DpayBarcodeScanner extends d implements DecoratedBarcodeView.a {
    private s30.a aService;
    private Class<s30.a> analyticsService;
    private DecoratedBarcodeView barcodeScannerView;
    private c binding;
    private com.disney.wdpro.paymentsui.barcodescanner.d capture;
    private boolean isFlashActive;
    private Button switchFlashlightButton;
    private ViewfinderView viewfinderView;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private Boolean mBound = Boolean.FALSE;
    private final a dpayAnalyticsConnection = new a();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/activities/DpayBarcodeScanner$a", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "arg0", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            DpayBarcodeScanner.this.aService = ((s30.a.BinderC0072a) service).getThis$0();
            DpayBarcodeScanner.this.mBound = Boolean.TRUE;
            s30.a aVar = DpayBarcodeScanner.this.aService;
            if (aVar != null) {
                g0.w(DpayBarcodeScanner.this.analyticsContextMap, aVar);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            DpayBarcodeScanner.this.mBound = Boolean.FALSE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "", "run", "()V", "kotlin-stdlib"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nkotlin/concurrent/TimersKt$timerTask$1\n+ 2 DpayBarcodeScanner.kt\ncom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner\n*L\n1#1,148:1\n103#2,3:149\n*E\n"})
    public static final class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DpayBarcodeScanner.this.setResult(86);
            DpayBarcodeScanner.this.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean W1() {
        return getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y1(Class<s30.a> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView.a
    public void G0() {
        Button button = this.switchFlashlightButton;
        if (button != null) {
            s30.a aVar = this.aService;
            if (aVar != null) {
                g0.v(this.analyticsContextMap, aVar, true);
            }
            Drawable drawable = getDrawable(pm.d.payments_flash_off);
            e eVar = e.INSTANCE;
            eVar.p();
            eVar.p();
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(getColor(pm.b.white), PorterDuff.Mode.MULTIPLY));
            }
            button.setBackground(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView.a
    public void X() {
        Button button = this.switchFlashlightButton;
        if (button != null) {
            s30.a aVar = this.aService;
            if (aVar != null) {
                g0.v(this.analyticsContextMap, aVar, false);
            }
            Drawable drawable = getDrawable(pm.d.payments_flash_on);
            e eVar = e.INSTANCE;
            eVar.p();
            eVar.p();
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(getColor(pm.b.white), PorterDuff.Mode.MULTIPLY));
            }
            button.setBackground(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        Button button;
        super.onCreate(savedInstanceState);
        getWindow().setFlags(8192, 8192);
        Serializable serializableExtra = getIntent().getSerializableExtra("clientInterface");
        com.disney.wdpro.paymentsui.barcodescanner.d dVar = null;
        Class<s30.a> cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
        if (cls != null) {
            this.analyticsService = cls;
            Y1(cls);
        }
        c cVarC = c.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        this.binding = cVarC;
        if (cVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cVarC = null;
        }
        setContentView(cVarC.b());
        View viewFindViewById = findViewById(f.payment_scanner_title);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setText(f0.d(this, "payment_scan_barcode_title"));
        }
        View viewFindViewById2 = findViewById(f.dpay_barcode_instr_layout);
        LinearLayout linearLayout = viewFindViewById2 instanceof LinearLayout ? (LinearLayout) viewFindViewById2 : null;
        if (linearLayout != null) {
            linearLayout.setContentDescription(f0.d(this, "payment_scan_card_content"));
        }
        View viewFindViewById3 = findViewById(f.payment_scan_instructions);
        TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView2 != null) {
            textView2.setText(f0.d(this, "payment_scan_card_hint"));
        }
        View viewFindViewById4 = findViewById(f.zxing_barcode_scanner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) viewFindViewById4;
        this.barcodeScannerView = decoratedBarcodeView;
        if (decoratedBarcodeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            decoratedBarcodeView = null;
        }
        decoratedBarcodeView.setTorchListener(this);
        this.switchFlashlightButton = (Button) findViewById(f.switch_flashlight);
        this.viewfinderView = (ViewfinderView) findViewById(f.zxing_viewfinder_view);
        if (!W1() && (button = this.switchFlashlightButton) != null) {
            button.setVisibility(8);
        }
        DecoratedBarcodeView decoratedBarcodeView2 = this.barcodeScannerView;
        if (decoratedBarcodeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            decoratedBarcodeView2 = null;
        }
        com.disney.wdpro.paymentsui.barcodescanner.d dVar2 = new com.disney.wdpro.paymentsui.barcodescanner.d(this, decoratedBarcodeView2);
        this.capture = dVar2;
        dVar2.o(getIntent(), savedInstanceState);
        com.disney.wdpro.paymentsui.barcodescanner.d dVar3 = this.capture;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
        } else {
            dVar = dVar3;
        }
        dVar.k();
        e eVar = e.INSTANCE;
        eVar.p();
        eVar.p();
        eVar.p();
        eVar.p();
        new Timer().schedule(new b(), (long) eVar.x().a());
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        com.disney.wdpro.paymentsui.barcodescanner.d dVar = this.capture;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            dVar = null;
        }
        dVar.t();
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeScannerView;
        if (decoratedBarcodeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            decoratedBarcodeView = null;
        }
        return decoratedBarcodeView.onKeyDown(keyCode, event) || super/*androidx.appcompat.app.d*/.onKeyDown(keyCode, event);
    }

    protected void onPause() {
        super.onPause();
        com.disney.wdpro.paymentsui.barcodescanner.d dVar = this.capture;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            dVar = null;
        }
        dVar.u();
    }

    protected void onResume() {
        super.onResume();
        com.disney.wdpro.paymentsui.barcodescanner.d dVar = this.capture;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            dVar = null;
        }
        dVar.w();
    }

    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        com.disney.wdpro.paymentsui.barcodescanner.d dVar = this.capture;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            dVar = null;
        }
        dVar.x(outState);
    }

    public final void switchFlashlight(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.switchFlashlightButton != null) {
            DecoratedBarcodeView decoratedBarcodeView = null;
            if (this.isFlashActive) {
                this.isFlashActive = false;
                DecoratedBarcodeView decoratedBarcodeView2 = this.barcodeScannerView;
                if (decoratedBarcodeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
                } else {
                    decoratedBarcodeView = decoratedBarcodeView2;
                }
                decoratedBarcodeView.h();
                return;
            }
            this.isFlashActive = true;
            DecoratedBarcodeView decoratedBarcodeView3 = this.barcodeScannerView;
            if (decoratedBarcodeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            } else {
                decoratedBarcodeView = decoratedBarcodeView3;
            }
            decoratedBarcodeView.i();
        }
    }
}
