package com.disney.flutter.scanning.scanning_lib;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpro.scanner.zxing.client.CaptureFragment;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.zxing.Result;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CameraActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0014J\b\u0010\u0014\u001a\u00020\u000bH\u0002R\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/flutter/scanning/scanning_lib/CameraActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "getRequestPermissionLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "sendMessageToFlutter", MessagingConstants.Inbox.UIKeys.MESSAGE, "onSupportNavigateUp", "", "onBackPressed", "onResume", "initCameraFragment", "scanning_lib_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class CameraActivity extends AppCompatActivity implements TraceFieldInterface {
    public Trace _nr_trace;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public CameraActivity() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult((ActivityResultContract) new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.disney.flutter.scanning.scanning_lib.CameraActivity$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                CameraActivity.requestPermissionLauncher$lambda$0(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public final ActivityResultLauncher<String> getRequestPermissionLauncher() {
        return this.requestPermissionLauncher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(CameraActivity cameraActivity, boolean z) {
        if (z) {
            cameraActivity.initCameraFragment();
        } else {
            cameraActivity.finish();
        }
    }

    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("CameraActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CameraActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CameraActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        setContentView(R.layout.activity_camera);
        MaterialToolbar materialToolbarFindViewById = findViewById(R.id.my_toolbar);
        Intrinsics.checkNotNull(materialToolbarFindViewById, "null cannot be cast to non-null type com.google.android.material.appbar.MaterialToolbar");
        MaterialToolbar materialToolbar = materialToolbarFindViewById;
        View viewFindViewById = findViewById(R.id.toolbar_title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hint_text);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText(intent.getStringExtra("lookingMediaMessage"));
        String stringExtra = intent.getStringExtra("secondaryColor");
        textView.setTextColor(Color.parseColor(stringExtra != null ? StringsKt.replace$default(stringExtra, "ff", "#", false, 4, (Object) null) : null));
        textView.setText(intent.getStringExtra("appBarTitle"));
        String stringExtra2 = intent.getStringExtra("primaryColor");
        materialToolbar.setNavigationIconTint(Color.parseColor(stringExtra2 != null ? StringsKt.replace$default(stringExtra2, "ff", "#", false, 4, (Object) null) : null));
        String stringExtra3 = intent.getStringExtra("appBarColor");
        materialToolbar.setBackgroundColor(Color.parseColor(stringExtra3 != null ? StringsKt.replace$default(stringExtra3, "ff", "#", false, 4, (Object) null) : null));
        setSupportActionBar((Toolbar) materialToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setHomeActionContentDescription("back button");
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.setDisplayShowTitleEnabled(false);
        }
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMessageToFlutter(String message) {
        Intent intent = new Intent("CAMERA_RESULT");
        intent.putExtra("vid", message);
        sendBroadcast(intent);
        finish();
    }

    public boolean onSupportNavigateUp() {
        sendMessageToFlutter("QR_DISMISSED_BY_USER");
        return true;
    }

    public void onBackPressed() {
        sendMessageToFlutter("QR_DISMISSED_BY_USER");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super.onResume();
        String[] strArr = {"android.permission.CAMERA"};
        if (ContextCompat.checkSelfPermission((Context) this, "android.permission.CAMERA") == 0) {
            initCameraFragment();
        } else {
            this.requestPermissionLauncher.launch(strArr[0]);
        }
    }

    private final void initCameraFragment() {
        Bundle bundle;
        CaptureFragment captureFragmentNewInstance = CaptureFragment.newInstance();
        if (captureFragmentNewInstance == null || (bundle = captureFragmentNewInstance.getArguments()) == null) {
            bundle = new Bundle();
        }
        if (captureFragmentNewInstance != null) {
            bundle.putBoolean(Constants.KEY_DECODE_DATA_MATRIX, true);
            bundle.putBoolean(Constants.KEY_DECODE_QR, true);
            bundle.putBoolean(Constants.KEY_DECODE_PDF417, true);
            bundle.putBoolean(Constants.KEY_DECODE_1D_INDUSTRIAL, true);
            bundle.putBoolean(Constants.QR_CODE_MODE, true);
            bundle.putSerializable(Constants.KEY_FRONT_LIGHT_MODE, FrontLightMode.OFF.toString());
            captureFragmentNewInstance.setArguments(bundle);
        }
        captureFragmentNewInstance.setScanCallback(new ScanCallback() { // from class: com.disney.flutter.scanning.scanning_lib.CameraActivity.initCameraFragment.2
            @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
            public void onScanSuccess(Result scanResult, Bitmap barcode) {
                System.out.print(scanResult);
                CameraActivity.this.sendMessageToFlutter(scanResult != null ? scanResult.getText() : null);
            }

            @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
            public void onScanError(Throwable e) {
                System.out.print((Object) ("ERROR: " + (e != null ? e.getMessage() : null)));
            }

            @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
            public void onScanTimeOut() {
                System.out.print((Object) "TIME OUT");
            }
        });
        getSupportFragmentManager().beginTransaction().add(R.id.camera_fragment, captureFragmentNewInstance).commit();
    }
}
