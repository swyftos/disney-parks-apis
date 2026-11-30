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
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.paymentsui.barcodescanner.CaptureManager;
import com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView;
import com.disney.wdpro.paymentsui.barcodescanner.ViewfinderView;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\u0004*\u0001=\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView$TorchListener;", "<init>", "()V", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "", "startAnalyticsService", "(Ljava/lang/Class;)V", "", "hasFlash", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "outState", "onSaveInstanceState", "", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onTorchOff", "onTorchOn", "Landroid/view/View;", "view", "switchFlashlight", "(Landroid/view/View;)V", "Lrm/c;", "binding", "Lrm/c;", "isFlashActive", "Z", "Lcom/disney/wdpro/paymentsui/barcodescanner/CaptureManager;", "capture", "Lcom/disney/wdpro/paymentsui/barcodescanner/CaptureManager;", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView;", "barcodeScannerView", "Lcom/disney/wdpro/paymentsui/barcodescanner/DecoratedBarcodeView;", "Landroid/widget/Button;", "switchFlashlightButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/paymentsui/barcodescanner/ViewfinderView;", "viewfinderView", "Lcom/disney/wdpro/paymentsui/barcodescanner/ViewfinderView;", "", "", "analyticsContextMap", "Ljava/util/Map;", "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "mBound", "Ljava/lang/Boolean;", "com/disney/wdpro/paymentsui/activities/DpayBarcodeScanner$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner$dpayAnalyticsConnection$1;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpayBarcodeScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpayBarcodeScanner.kt\ncom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
public final class DpayBarcodeScanner extends com.disney.wdpro.commons.d implements DecoratedBarcodeView.TorchListener {

    @Nullable
    private DpayAnalyticsService aService;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private DecoratedBarcodeView barcodeScannerView;
    private rm.c binding;
    private CaptureManager capture;
    private boolean isFlashActive;

    @Nullable
    private Button switchFlashlightButton;

    @Nullable
    private ViewfinderView viewfinderView;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @Nullable
    private Boolean mBound = Boolean.FALSE;

    @NotNull
    private final DpayBarcodeScanner$dpayAnalyticsConnection$1 dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner$dpayAnalyticsConnection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            this.this$0.aService = ((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0();
            this.this$0.mBound = Boolean.TRUE;
            DpayAnalyticsService dpayAnalyticsService = this.this$0.aService;
            if (dpayAnalyticsService != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsBarcodeScanState(this.this$0.analyticsContextMap, dpayAnalyticsService);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            this.this$0.mBound = Boolean.FALSE;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean hasFlash() {
        return getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String mobileContentByKey;
        String mobileContentByKey2;
        String mobileContentByKey3;
        String mobileContentByKey4;
        Button button;
        super.onCreate(savedInstanceState);
        getWindow().setFlags(8192, 8192);
        Serializable serializableExtra = getIntent().getSerializableExtra(PaymentsConstants.CLIENT_INTERFACE);
        rm.c cVar = null;
        Class<DpayAnalyticsService> cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
        if (cls != null) {
            this.analyticsService = cls;
            startAnalyticsService(cls);
        }
        rm.c cVarC = rm.c.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        this.binding = cVarC;
        if (cVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cVarC = null;
        }
        setContentView(cVarC.b());
        View viewFindViewById = findViewById(com.disney.wdpro.f.payment_scanner_title);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setText(PaymentCopyTextKt.paymentCopy((Context) this, "payment_scan_barcode_title"));
        }
        View viewFindViewById2 = findViewById(com.disney.wdpro.f.dpay_barcode_instr_layout);
        LinearLayout linearLayout = viewFindViewById2 instanceof LinearLayout ? (LinearLayout) viewFindViewById2 : null;
        if (linearLayout != null) {
            linearLayout.setContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_scan_card_content"));
        }
        View viewFindViewById3 = findViewById(com.disney.wdpro.f.payment_scan_instructions);
        TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView2 != null) {
            textView2.setText(PaymentCopyTextKt.paymentCopy((Context) this, "payment_scan_card_hint"));
        }
        View viewFindViewById4 = findViewById(com.disney.wdpro.f.zxing_barcode_scanner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) viewFindViewById4;
        this.barcodeScannerView = decoratedBarcodeView;
        if (decoratedBarcodeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            decoratedBarcodeView = null;
        }
        decoratedBarcodeView.setTorchListener(this);
        this.switchFlashlightButton = (Button) findViewById(com.disney.wdpro.f.switch_flashlight);
        this.viewfinderView = (ViewfinderView) findViewById(com.disney.wdpro.f.zxing_viewfinder_view);
        if (!hasFlash() && (button = this.switchFlashlightButton) != null) {
            button.setVisibility(8);
        }
        DecoratedBarcodeView decoratedBarcodeView2 = this.barcodeScannerView;
        if (decoratedBarcodeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            decoratedBarcodeView2 = null;
        }
        CaptureManager captureManager = new CaptureManager(this, decoratedBarcodeView2);
        this.capture = captureManager;
        captureManager.initializeFromIntent(getIntent(), savedInstanceState);
        CaptureManager captureManager2 = this.capture;
        if (captureManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            captureManager2 = null;
        }
        captureManager2.decode();
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        if (contentCopyData != null && (mobileContentByKey4 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, PaymentsConstants.GC_SCAN_FRAME_A11Y_INSTR)) != null) {
            rm.c cVar2 = this.binding;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                cVar2 = null;
            }
            cVar2.paymentScanFrame.setContentDescription(mobileContentByKey4);
        }
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 != null && (mobileContentByKey3 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData2, PaymentsConstants.GC_SCAN_INSTR)) != null) {
            rm.c cVar3 = this.binding;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                cVar3 = null;
            }
            cVar3.paymentScanInstructions.setText(mobileContentByKey3);
        }
        ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
        if (contentCopyData3 != null && (mobileContentByKey2 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData3, PaymentsConstants.GC_SCAN_A11Y_INSTR)) != null) {
            rm.c cVar4 = this.binding;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                cVar4 = null;
            }
            cVar4.dpayBarcodeInstrLayout.setContentDescription(mobileContentByKey2);
        }
        ContentCopyData contentCopyData4 = cardValidator.getContentCopyData();
        if (contentCopyData4 != null && (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData4, PaymentsConstants.GC_SCAN_A11Y_F_ON_HINT)) != null) {
            rm.c cVar5 = this.binding;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                cVar = cVar5;
            }
            cVar.switchFlashlight.setContentDescription(mobileContentByKey);
        }
        new Timer().schedule(new TimerTask() { // from class: com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner$onCreate$$inlined$schedule$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.this$0.setResult(86);
                this.this$0.finish();
            }
        }, (long) cardValidator.getFinancialSettingsHelper().getBarcodeTimeOut());
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        CaptureManager captureManager = this.capture;
        if (captureManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            captureManager = null;
        }
        captureManager.onDestroy();
    }

    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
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
        CaptureManager captureManager = this.capture;
        if (captureManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            captureManager = null;
        }
        captureManager.onPause();
    }

    protected void onResume() {
        super.onResume();
        CaptureManager captureManager = this.capture;
        if (captureManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            captureManager = null;
        }
        captureManager.onResume();
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        CaptureManager captureManager = this.capture;
        if (captureManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("capture");
            captureManager = null;
        }
        captureManager.onSaveInstanceState(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView.TorchListener
    public void onTorchOff() {
        String mobileContentByKey;
        String mobileContentByKey2;
        Button button = this.switchFlashlightButton;
        if (button != null) {
            DpayAnalyticsService dpayAnalyticsService = this.aService;
            if (dpayAnalyticsService != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsBarcodeFlashLightToggle(this.analyticsContextMap, dpayAnalyticsService, true);
            }
            Drawable drawable = getDrawable(com.disney.wdpro.d.payments_flash_off);
            CardValidator cardValidator = CardValidator.INSTANCE;
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            rm.c cVar = null;
            if (contentCopyData != null && (mobileContentByKey2 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, PaymentsConstants.GC_SCAN_A11Y_F_OFF_HINT)) != null) {
                rm.c cVar2 = this.binding;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    cVar2 = null;
                }
                cVar2.switchFlashlight.setContentDescription(mobileContentByKey2);
            }
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            if (contentCopyData2 != null && (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData2, PaymentsConstants.GC_SCAN_A11Y_F_OFF)) != null) {
                rm.c cVar3 = this.binding;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    cVar = cVar3;
                }
                cVar.switchFlashlight.announceForAccessibility(mobileContentByKey);
            }
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(getColor(com.disney.wdpro.b.white), PorterDuff.Mode.MULTIPLY));
            }
            button.setBackground(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView.TorchListener
    public void onTorchOn() {
        String mobileContentByKey;
        String mobileContentByKey2;
        Button button = this.switchFlashlightButton;
        if (button != null) {
            DpayAnalyticsService dpayAnalyticsService = this.aService;
            if (dpayAnalyticsService != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsBarcodeFlashLightToggle(this.analyticsContextMap, dpayAnalyticsService, false);
            }
            Drawable drawable = getDrawable(com.disney.wdpro.d.payments_flash_on);
            CardValidator cardValidator = CardValidator.INSTANCE;
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            rm.c cVar = null;
            if (contentCopyData != null && (mobileContentByKey2 = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, PaymentsConstants.GC_SCAN_A11Y_F_ON_HINT)) != null) {
                rm.c cVar2 = this.binding;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    cVar2 = null;
                }
                cVar2.switchFlashlight.setContentDescription(mobileContentByKey2);
            }
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            if (contentCopyData2 != null && (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData2, PaymentsConstants.GC_SCAN_A11Y_F_ON)) != null) {
                rm.c cVar3 = this.binding;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    cVar = cVar3;
                }
                cVar.switchFlashlight.announceForAccessibility(mobileContentByKey);
            }
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(getColor(com.disney.wdpro.b.white), PorterDuff.Mode.MULTIPLY));
            }
            button.setBackground(drawable);
        }
    }

    public final void switchFlashlight(@NotNull View view) {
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
                decoratedBarcodeView.setTorchOff();
                return;
            }
            this.isFlashActive = true;
            DecoratedBarcodeView decoratedBarcodeView3 = this.barcodeScannerView;
            if (decoratedBarcodeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barcodeScannerView");
            } else {
                decoratedBarcodeView = decoratedBarcodeView3;
            }
            decoratedBarcodeView.setTorchOn();
        }
    }
}
