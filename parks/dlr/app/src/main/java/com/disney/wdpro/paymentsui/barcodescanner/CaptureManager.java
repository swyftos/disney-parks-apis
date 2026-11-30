package com.disney.wdpro.paymentsui.barcodescanner;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.app.ActivityCompat;
import com.disney.wdpro.j;
import com.disney.wdpro.paymentsui.barcodescanner.client.BeepManager;
import com.disney.wdpro.paymentsui.barcodescanner.client.DpayBarcodeIntents;
import com.disney.wdpro.paymentsui.barcodescanner.client.InactivityTimer;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.google.zxing.s;
import com.google.zxing.t;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class CaptureManager {
    private static final String SAVED_ORIENTATION_LOCK = "SAVED_ORIENTATION_LOCK";
    private static final String TAG = "CaptureManager";
    private static int cameraPermissionReqCode = 250;
    private Activity activity;
    private boolean askedPermission;
    private DecoratedBarcodeView barcodeView;
    private BeepManager beepManager;
    private Handler handler;
    private InactivityTimer inactivityTimer;
    private final CameraPreview.StateListener stateListener;
    private int orientationLock = -1;
    private boolean returnBarcodeImagePath = false;
    private boolean showDialogIfMissingCameraPermission = true;
    private String missingCameraPermissionDialogMessage = "";
    private boolean destroyed = false;
    private boolean finishWhenClosed = false;
    private BarcodeCallback callback = new AnonymousClass1();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.barcodescanner.CaptureManager$1, reason: invalid class name */
    class AnonymousClass1 implements BarcodeCallback {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$barcodeResult$0(BarcodeResult barcodeResult) {
            CaptureManager.this.returnResult(barcodeResult);
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.BarcodeCallback
        public void barcodeResult(final BarcodeResult barcodeResult) {
            CaptureManager.this.barcodeView.pause();
            CaptureManager.this.beepManager.playBeepSoundAndVibrate();
            CaptureManager.this.handler.post(new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$barcodeResult$0(barcodeResult);
                }
            });
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.BarcodeCallback
        public void possibleResultPoints(List<t> list) {
        }
    }

    public CaptureManager(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        CameraPreview.StateListener stateListener = new CameraPreview.StateListener() { // from class: com.disney.wdpro.paymentsui.barcodescanner.CaptureManager.2
            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void cameraClosed() {
                if (CaptureManager.this.finishWhenClosed) {
                    LogInstrumentation.d(CaptureManager.TAG, "Camera closed; finishing activity");
                    CaptureManager.this.finish();
                }
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void cameraError(Exception exc) {
                CaptureManager.this.displayFrameworkBugMessageAndExit(PaymentCopyTextKt.paymentCopy("zxingMsgCameraFrameworkBug"));
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewSized() {
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewStarted() {
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewStopped() {
            }
        };
        this.stateListener = stateListener;
        this.askedPermission = false;
        this.activity = activity;
        this.barcodeView = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().addStateListener(stateListener);
        this.handler = new Handler();
        this.inactivityTimer = new InactivityTimer(activity, new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        });
        this.beepManager = new BeepManager(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish() {
        this.activity.finish();
    }

    private String getBarcodeImagePath(BarcodeResult barcodeResult) {
        if (!this.returnBarcodeImagePath) {
            return null;
        }
        Bitmap bitmap = barcodeResult.getBitmap();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.activity.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e) {
            LogInstrumentation.w(TAG, "Unable to create temporary file and store bitmap! " + e);
            return null;
        }
    }

    public static int getCameraPermissionReqCode() {
        return cameraPermissionReqCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayFrameworkBugMessageAndExit$1(DialogInterface dialogInterface, int i) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayFrameworkBugMessageAndExit$2(DialogInterface dialogInterface) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        LogInstrumentation.d(TAG, "Finishing due to inactivity");
        finish();
    }

    @TargetApi(23)
    private void openCameraWithPermission() {
        if (androidx.core.content.a.checkSelfPermission(this.activity, "android.permission.CAMERA") == 0) {
            this.barcodeView.resume();
        } else {
            if (this.askedPermission) {
                return;
            }
            ActivityCompat.requestPermissions(this.activity, new String[]{"android.permission.CAMERA"}, cameraPermissionReqCode);
            this.askedPermission = true;
        }
    }

    public static Intent resultIntent(BarcodeResult barcodeResult, String str) {
        Intent intent = new Intent(DpayBarcodeIntents.Scan.ACTION);
        intent.addFlags(524288);
        intent.putExtra(DpayBarcodeIntents.Scan.RESULT, barcodeResult.toString());
        intent.putExtra(DpayBarcodeIntents.Scan.RESULT_FORMAT, barcodeResult.getBarcodeFormat().toString());
        byte[] rawBytes = barcodeResult.getRawBytes();
        if (rawBytes != null && rawBytes.length > 0) {
            intent.putExtra(DpayBarcodeIntents.Scan.RESULT_BYTES, rawBytes);
        }
        Map<s, Object> resultMetadata = barcodeResult.getResultMetadata();
        if (resultMetadata != null) {
            s sVar = s.UPC_EAN_EXTENSION;
            if (resultMetadata.containsKey(sVar)) {
                intent.putExtra(DpayBarcodeIntents.Scan.RESULT_UPC_EAN_EXTENSION, resultMetadata.get(sVar).toString());
            }
            Number number = (Number) resultMetadata.get(s.ORIENTATION);
            if (number != null) {
                intent.putExtra(DpayBarcodeIntents.Scan.RESULT_ORIENTATION, number.intValue());
            }
            String str2 = (String) resultMetadata.get(s.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra(DpayBarcodeIntents.Scan.RESULT_ERROR_CORRECTION_LEVEL, str2);
            }
            Iterable iterable = (Iterable) resultMetadata.get(s.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i = 0;
                while (it.hasNext()) {
                    intent.putExtra(DpayBarcodeIntents.Scan.RESULT_BYTE_SEGMENTS_PREFIX + i, (byte[]) it.next());
                    i++;
                }
            }
        }
        if (str != null) {
            intent.putExtra(DpayBarcodeIntents.Scan.RESULT_BARCODE_IMAGE_PATH, str);
        }
        return intent;
    }

    public static void setCameraPermissionReqCode(int i) {
        cameraPermissionReqCode = i;
    }

    private void setMissingCameraPermissionResult() {
        Intent intent = new Intent(DpayBarcodeIntents.Scan.ACTION);
        intent.putExtra(DpayBarcodeIntents.Scan.MISSING_CAMERA_PERMISSION, true);
        this.activity.setResult(0, intent);
    }

    protected void closeAndFinish() {
        if (this.barcodeView.getBarcodeView().isCameraClosed()) {
            finish();
        } else {
            this.finishWhenClosed = true;
        }
        this.barcodeView.pause();
        this.inactivityTimer.cancel();
    }

    public void decode() {
        this.barcodeView.decodeSingle(this.callback);
    }

    protected void displayFrameworkBugMessageAndExit(String str) {
        if (this.activity.isFinishing() || this.destroyed || this.finishWhenClosed) {
            return;
        }
        if (str.isEmpty()) {
            str = PaymentCopyTextKt.paymentCopy("zxingMsgCameraFrameworkBug");
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
        builder.setTitle(this.activity.getString(j.app_name));
        builder.setMessage(str);
        builder.setPositiveButton(j.dialog_button_ok, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.barcodescanner.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$displayFrameworkBugMessageAndExit$1(dialogInterface, i);
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.paymentsui.barcodescanner.c
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.lambda$displayFrameworkBugMessageAndExit$2(dialogInterface);
            }
        });
        builder.show();
    }

    public void initializeFromIntent(Intent intent, Bundle bundle) {
        this.activity.getWindow().addFlags(128);
        if (bundle != null) {
            this.orientationLock = bundle.getInt(SAVED_ORIENTATION_LOCK, -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra(DpayBarcodeIntents.Scan.ORIENTATION_LOCKED, true)) {
                lockOrientation();
            }
            if (DpayBarcodeIntents.Scan.ACTION.equals(intent.getAction())) {
                this.barcodeView.initializeFromIntent(intent);
            }
            if (!intent.getBooleanExtra(DpayBarcodeIntents.Scan.BEEP_ENABLED, true)) {
                this.beepManager.setBeepEnabled(false);
            }
            if (intent.hasExtra(DpayBarcodeIntents.Scan.SHOW_MISSING_CAMERA_PERMISSION_DIALOG)) {
                setShowMissingCameraPermissionDialog(intent.getBooleanExtra(DpayBarcodeIntents.Scan.SHOW_MISSING_CAMERA_PERMISSION_DIALOG, true), intent.getStringExtra(DpayBarcodeIntents.Scan.MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE));
            }
            if (intent.hasExtra(DpayBarcodeIntents.Scan.TIMEOUT)) {
                this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.returnResultTimeout();
                    }
                }, intent.getLongExtra(DpayBarcodeIntents.Scan.TIMEOUT, 0L));
            }
            if (intent.getBooleanExtra(DpayBarcodeIntents.Scan.BARCODE_IMAGE_ENABLED, false)) {
                this.returnBarcodeImagePath = true;
            }
        }
    }

    protected void lockOrientation() {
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

    public void onDestroy() {
        this.destroyed = true;
        this.inactivityTimer.cancel();
        this.handler.removeCallbacksAndMessages(null);
    }

    public void onPause() {
        this.inactivityTimer.cancel();
        this.barcodeView.pauseAndWait();
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == cameraPermissionReqCode) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.barcodeView.resume();
                return;
            }
            setMissingCameraPermissionResult();
            if (this.showDialogIfMissingCameraPermission) {
                displayFrameworkBugMessageAndExit(this.missingCameraPermissionDialogMessage);
            } else {
                closeAndFinish();
            }
        }
    }

    public void onResume() {
        openCameraWithPermission();
        this.inactivityTimer.start();
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(SAVED_ORIENTATION_LOCK, this.orientationLock);
    }

    protected void returnResult(BarcodeResult barcodeResult) {
        this.activity.setResult(-1, resultIntent(barcodeResult, getBarcodeImagePath(barcodeResult)));
        closeAndFinish();
    }

    protected void returnResultTimeout() {
        Intent intent = new Intent(DpayBarcodeIntents.Scan.ACTION);
        intent.putExtra(DpayBarcodeIntents.Scan.TIMEOUT, true);
        this.activity.setResult(0, intent);
        closeAndFinish();
    }

    public void setShowMissingCameraPermissionDialog(boolean z) {
        setShowMissingCameraPermissionDialog(z, "");
    }

    public void setShowMissingCameraPermissionDialog(boolean z, String str) {
        this.showDialogIfMissingCameraPermission = z;
        if (str == null) {
            str = "";
        }
        this.missingCameraPermissionDialogMessage = str;
    }
}
