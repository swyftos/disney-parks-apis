package com.disney.hkdlreservation.camera;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.u1;
import com.disney.hkdlreservation.R;
import com.disney.hkdlreservation.analytics.AnalyticsConstants;
import com.disney.hkdlreservation.camera.listener.QRCodeFoundListener;
import com.disney.hkdlreservation.camera.view.QRCodeScanOverlay;
import com.disney.hkdlreservation.common.HKDLBaseViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.util.concurrent.p;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ReservationQRCodeScanActivity extends BaseCameraActivity {
    static Toolbar toolbar;
    private AppBarLayout appBarLayout;
    private p<ProcessCameraProvider> cameraProviderFuture;
    private ImageView closeBtn;
    private Context context;
    private TextView enterManualButton;
    private PreviewView previewView;
    private TextView qrScanHintText;
    private QRCodeScanOverlay scannerOverlay;
    private TextView toolBarTitle;
    private HKDLBaseViewModel viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    private void bindCameraPreview(ProcessCameraProvider processCameraProvider) {
        this.previewView.setImplementationMode(PreviewView.ImplementationMode.PERFORMANCE);
        UseCase useCaseBuild = new Preview.Builder().build();
        CameraSelector cameraSelectorBuild = new CameraSelector.Builder().requireLensFacing(1).build();
        useCaseBuild.setSurfaceProvider(this.previewView.getSurfaceProvider());
        final UseCase useCaseBuild2 = new ImageAnalysis.Builder().build();
        useCaseBuild2.setAnalyzer(androidx.core.content.a.getMainExecutor(this), new QRCodeImageAnalyzer(new QRCodeFoundListener() { // from class: com.disney.hkdlreservation.camera.ReservationQRCodeScanActivity.1
            @Override // com.disney.hkdlreservation.camera.listener.QRCodeFoundListener
            public void onQRCodeFound(String str) {
                useCaseBuild2.clearAnalyzer();
                Intent intent = new Intent();
                intent.putExtra("qrcode", str);
                intent.putExtra("isEnteredManually", false);
                ReservationQRCodeScanActivity.this.setResult(-1, intent);
                ReservationQRCodeScanActivity.this.finish();
            }

            @Override // com.disney.hkdlreservation.camera.listener.QRCodeFoundListener
            public void qrCodeNotFound() {
            }
        }));
        processCameraProvider.bindToLifecycle(this, cameraSelectorBuild, new UseCase[]{useCaseBuild2, useCaseBuild});
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) ReservationQRCodeScanActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$onCameraPermissionGranted$2() {
        try {
            bindCameraPreview((ProcessCameraProvider) this.cameraProviderFuture.get());
        } catch (InterruptedException | ExecutionException e) {
            Toast.makeText((Context) this, (CharSequence) ("Error starting camera " + e.getMessage()), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$setupCloseBtn$0(View view) {
        if (isDestroyed()) {
            return;
        }
        setResult(0);
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$setupEnterManualBtn$1(View view) {
        HashMap map = new HashMap();
        map.put(AnalyticsConstants.tag.PAGE_NAME, AnalyticsConstants.page.TICKET);
        this.viewModel.trackAction(AnalyticsConstants.category.QRCODE, AnalyticsConstants.action.ENTER_MANUALLY, map);
        Intent intent = new Intent();
        intent.putExtra("isEnteredManually", true);
        setResult(-1, intent);
        finish();
    }

    private void setAutomatedTestingTags() {
        this.enterManualButton.setContentDescription("res_btnManual");
    }

    private void setToolbar() {
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.header_container);
        Toolbar toolbarFindViewById = findViewById(R.id.qrscan_toolbar);
        toolbar = toolbarFindViewById;
        toolbarFindViewById.setBackgroundColor(0);
        toolbar.getBackground().setAlpha(0);
        appBarLayoutFindViewById.setVisibility(0);
        this.toolBarTitle.setText(this.viewModel.localize("popup_of_ticket_code_scanner.title"));
    }

    private void setupCloseBtn() {
        this.closeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlreservation.camera.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setupCloseBtn$0(view);
            }
        });
    }

    private void setupEnterManualBtn() {
        this.enterManualButton.setText(this.viewModel.localize("popup_of_ticket_code_scanner.enter_manually_button.label"));
        this.enterManualButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlreservation.camera.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setupEnterManualBtn$1(view);
            }
        });
    }

    private void setupHintLabel() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        this.qrScanHintText.setText(this.viewModel.localize("popup_of_ticket_code_scanner.description"));
        this.qrScanHintText.setPadding(0, (i2 * 575) / 812, 0, -((i2 * 291) / 812));
        this.qrScanHintText.setTextSize(12.0f);
        this.qrScanHintText.setGravity(1);
    }

    public int getLayoutResourceId() {
        return R.layout.reservation_qrcode_scan_activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlreservation.camera.BaseCameraActivity
    public void onCameraPermissionGranted() {
        p<ProcessCameraProvider> pVar = this.cameraProviderFuture;
        if (pVar == null) {
            return;
        }
        pVar.addListener(new Runnable() { // from class: com.disney.hkdlreservation.camera.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onCameraPermissionGranted$2();
            }
        }, androidx.core.content.a.getMainExecutor(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlreservation.camera.BaseCameraActivity
    protected void onCreate(Bundle bundle) {
        this.cameraProviderFuture = ProcessCameraProvider.getInstance(this);
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_from_right, android.R.anim.fade_out);
        this.context = this;
        this.viewModel = new u1(this).a(HKDLBaseViewModel.class);
        this.previewView = findViewById(R.id.activity_main_previewView);
        this.qrScanHintText = (TextView) findViewById(R.id.QRScanHintText);
        this.appBarLayout = findViewById(R.id.header_container);
        this.enterManualButton = (TextView) findViewById(R.id.EnterManualButton);
        this.toolBarTitle = (TextView) findViewById(R.id.qrcode_toolbar_title);
        this.closeBtn = (ImageView) findViewById(R.id.qrcode_toolbar_close);
        setupHintLabel();
        setupEnterManualBtn();
        setToolbar();
        setupCloseBtn();
        hideBottomNavigationBar();
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(this.appBarLayout, "elevation", 0.1f));
        this.appBarLayout.setStateListAnimator(stateListAnimator);
        this.viewModel.trackPage(AnalyticsConstants.page.TICKET);
        setAutomatedTestingTags();
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return super/*androidx.fragment.app.r*/.onCreateView(str, context, attributeSet);
    }
}
