package com.disney.wdpro.paymentsui.barcodescanner;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k30.e;
import k30.i;
import pm.j;
import t30.f0;
import vd0.r;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class d {
    private static final String TAG = "d";
    private static int cameraPermissionReqCode = 250;
    private Activity activity;
    private boolean askedPermission;
    private DecoratedBarcodeView barcodeView;
    private e beepManager;
    private Handler handler;
    private i inactivityTimer;
    private final CameraPreview.f stateListener;
    private int orientationLock = -1;
    private boolean returnBarcodeImagePath = false;
    private boolean showDialogIfMissingCameraPermission = true;
    private String missingCameraPermissionDialogMessage = "";
    private boolean destroyed = false;
    private boolean finishWhenClosed = false;
    private i30.a callback = new a();

    class a implements i30.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(i30.b bVar) {
            d.this.A(bVar);
        }

        @Override // i30.a
        public void a(List<s> list) {
        }

        @Override // i30.a
        public void b(final i30.b bVar) {
            d.this.barcodeView.e();
            d.this.beepManager.d();
            d.this.handler.post(new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(bVar);
                }
            });
        }
    }

    @Instrumented
    class b implements CameraPreview.f {
        b() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void a() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void b() {
            if (d.this.finishWhenClosed) {
                LogInstrumentation.d(d.TAG, "Camera closed; finishing activity");
                d.this.m();
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
            d.this.l(f0.i("zxingMsgCameraFrameworkBug"));
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void d() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void e() {
        }
    }

    public d(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        b bVar = new b();
        this.stateListener = bVar;
        this.askedPermission = false;
        this.activity = activity;
        this.barcodeView = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().i(bVar);
        this.handler = new Handler();
        this.inactivityTimer = new i(activity, new Runnable() { // from class: i30.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r();
            }
        });
        this.beepManager = new e(activity);
    }

    private void C() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("MISSING_CAMERA_PERMISSION", true);
        this.activity.setResult(0, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.activity.finish();
    }

    private String n(i30.b bVar) {
        if (!this.returnBarcodeImagePath) {
            return null;
        }
        Bitmap bitmapB = bVar.b();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.activity.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmapB.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e) {
            LogInstrumentation.w(TAG, "Unable to create temporary file and store bitmap! " + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(DialogInterface dialogInterface, int i) {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(DialogInterface dialogInterface) {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        LogInstrumentation.d(TAG, "Finishing due to inactivity");
        m();
    }

    @TargetApi(23)
    private void y() {
        if (androidx.core.content.a.checkSelfPermission(this.activity, "android.permission.CAMERA") == 0) {
            this.barcodeView.g();
        } else {
            if (this.askedPermission) {
                return;
            }
            androidx.core.app.a.f(this.activity, new String[]{"android.permission.CAMERA"}, cameraPermissionReqCode);
            this.askedPermission = true;
        }
    }

    public static Intent z(i30.b bVar, String str) {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", bVar.toString());
        intent.putExtra("SCAN_RESULT_FORMAT", bVar.a().toString());
        byte[] bArrC = bVar.c();
        if (bArrC != null && bArrC.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArrC);
        }
        Map<r, Object> mapD = bVar.d();
        if (mapD != null) {
            r rVar = r.UPC_EAN_EXTENSION;
            if (mapD.containsKey(rVar)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", mapD.get(rVar).toString());
            }
            Number number = (Number) mapD.get(r.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) mapD.get(r.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) mapD.get(r.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i = 0;
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i, (byte[]) it.next());
                    i++;
                }
            }
        }
        if (str != null) {
            intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
        }
        return intent;
    }

    protected void A(i30.b bVar) {
        this.activity.setResult(-1, z(bVar, n(bVar)));
        j();
    }

    protected void B() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("TIMEOUT", true);
        this.activity.setResult(0, intent);
        j();
    }

    public void D(boolean z, String str) {
        this.showDialogIfMissingCameraPermission = z;
        if (str == null) {
            str = "";
        }
        this.missingCameraPermissionDialogMessage = str;
    }

    protected void j() {
        if (this.barcodeView.getBarcodeView().s()) {
            m();
        } else {
            this.finishWhenClosed = true;
        }
        this.barcodeView.e();
        this.inactivityTimer.d();
    }

    public void k() {
        this.barcodeView.b(this.callback);
    }

    protected void l(String str) {
        if (this.activity.isFinishing() || this.destroyed || this.finishWhenClosed) {
            return;
        }
        if (str.isEmpty()) {
            str = f0.i("zxingMsgCameraFrameworkBug");
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
        builder.setTitle(this.activity.getString(j.app_name));
        builder.setMessage(str);
        builder.setPositiveButton(j.dialog_button_ok, new DialogInterface.OnClickListener() { // from class: i30.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.p(dialogInterface, i);
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: i30.d
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.q(dialogInterface);
            }
        });
        builder.show();
    }

    public void o(Intent intent, Bundle bundle) {
        this.activity.getWindow().addFlags(128);
        if (bundle != null) {
            this.orientationLock = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                s();
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                this.barcodeView.d(intent);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                this.beepManager.e(false);
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                D(intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true), intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"));
            }
            if (intent.hasExtra("TIMEOUT")) {
                this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.B();
                    }
                }, intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                this.returnBarcodeImagePath = true;
            }
        }
    }

    protected void s() {
        if (this.orientationLock == -1) {
            int rotation = this.activity.getWindowManager().getDefaultDisplay().getRotation();
            int i = this.activity.getResources().getConfiguration().orientation;
            int i2 = 0;
            if (i == 2) {
                if (rotation != 0 && rotation != 1) {
                    i2 = 8;
                }
            } else if (i == 1) {
                i2 = (rotation == 0 || rotation == 3) ? 1 : 9;
            }
            this.orientationLock = i2;
        }
        this.activity.setRequestedOrientation(this.orientationLock);
    }

    public void t() {
        this.destroyed = true;
        this.inactivityTimer.d();
        this.handler.removeCallbacksAndMessages(null);
    }

    public void u() {
        this.inactivityTimer.d();
        this.barcodeView.f();
    }

    public void v(int i, String[] strArr, int[] iArr) {
        if (i == cameraPermissionReqCode) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.barcodeView.g();
                return;
            }
            C();
            if (this.showDialogIfMissingCameraPermission) {
                l(this.missingCameraPermissionDialogMessage);
            } else {
                j();
            }
        }
    }

    public void w() {
        y();
        this.inactivityTimer.h();
    }

    public void x(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.orientationLock);
    }
}
