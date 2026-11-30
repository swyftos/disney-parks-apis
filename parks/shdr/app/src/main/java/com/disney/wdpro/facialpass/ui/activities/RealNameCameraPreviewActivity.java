package com.disney.wdpro.facialpass.ui.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.PassRegistrationSession;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.CameraBuilder;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.camera.CameraPreview;
import com.disney.wdpro.facialpass.camera.SmartCamera;
import com.disney.wdpro.facialpass.compression.DisneyCompressor;
import com.disney.wdpro.facialpass.compression.OnCompressListener;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.OcrRequest;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.RealNameCameraLensArea;
import com.disney.wdpro.facialpass.service.models.UserProfileData;
import com.disney.wdpro.facialpass.service.models.UserProfileResponse;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class RealNameCameraPreviewActivity extends FacialPassConfirmPanelActivity implements Camera.PreviewCallback, CameraPreview.StartPreviewListener, Camera.PictureCallback {
    protected static final int BANNER_AUTO_CANCEL_TIME = 3000;
    public static final int CAMERA_FOCUS_ANIMATION_RADIUS = 50;
    public static final int CAMERA_FOCUS_WEIGHT = 1000;
    protected static final int DEFAULT_PREVIEW_HEIGHT = 960;
    protected static final int DEFAULT_PREVIEW_WIDTH = 1280;
    private static final int IGNORE_PHOTO_SIZE = 100;
    private static final long MINIMUM_INTERVAL_BETWEEN_CLICKS = 1000;
    public static final int SYSTEM_CAMERA_LENS_RADIUS = 1000;
    public static final int SYSTEM_CAMERA_SCREEN_RADIUS = 2000;
    private OcrCallbackListener OcrCallback;
    private SmartCamera camera;
    private CameraPreview cameraPreview;
    private ImageView captureImageView;
    private String compressedImageFileName;
    private String compressedImageFilePath;
    private FacialPassManager facialPassManager;
    protected boolean isFromOptIn;
    protected boolean isFromOptOut;
    protected View loadingView;
    private ImageView outLineImageView;
    private RealNameOverlayView overlayView;
    private int photoQuality;
    private String profilePhotoTemporaryFileName;
    private String profilePhotoTemporaryFilePath;
    private View scanCancelTextView;
    private View scanRetakeTextView;
    private ImageView switchCameraImageView;
    private TextView titleTextView;
    private View uploadTextView;
    public PassRegistrationSession sessionInstance = PassRegistrationSession.getInstance();
    protected boolean facePhotoType = false;
    private DebouncedOnClickListener backEventListener = new DebouncedOnClickListener(1000) { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.6
        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View view) {
            RealNameCameraPreviewActivity.this.trackCancelAction();
            RealNameCameraPreviewActivity.this.finish();
        }
    };
    private Camera.AutoFocusCallback cameraFocusCallBack = new Camera.AutoFocusCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.7
        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                RealNameCameraPreviewActivity.this.overlayView.invalidate();
            }
        }
    };

    public interface OcrCallbackListener {
        void onPhotoRecognized(String str, String str2, UserProfileData userProfileData);
    }

    private Bitmap adjustScanBitmap(Bitmap bitmap) {
        RealNameCameraPreviewActivity realNameCameraPreviewActivity;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapAdjustPictureAngle = adjustPictureAngle(bitmap);
        float width = this.cameraPreview.getWidth() / this.cameraPreview.getHeight();
        float height = bitmapAdjustPictureAngle.getHeight() * width;
        float height2 = bitmapAdjustPictureAngle.getHeight();
        if (height > bitmapAdjustPictureAngle.getWidth()) {
            realNameCameraPreviewActivity = this;
            bitmapCreateBitmap = realNameCameraPreviewActivity.createBitmap(bitmapAdjustPictureAngle, 0, 0, bitmapAdjustPictureAngle.getWidth(), (int) (bitmapAdjustPictureAngle.getWidth() / width));
        } else if (this.camera.getCameraFacing() == 1) {
            int i = (int) height;
            realNameCameraPreviewActivity = this;
            bitmapCreateBitmap = realNameCameraPreviewActivity.createBitmap(bitmapAdjustPictureAngle, bitmapAdjustPictureAngle.getWidth() - i, 0, i, (int) height2);
        } else {
            realNameCameraPreviewActivity = this;
            bitmapCreateBitmap = realNameCameraPreviewActivity.createBitmap(bitmapAdjustPictureAngle, 0, 0, (int) height, (int) height2);
        }
        realNameCameraPreviewActivity.cameraPreview.getFacialCapturedView().setPreviewBitmap(bitmapCreateBitmap, realNameCameraPreviewActivity.cameraPreview.getWidth(), realNameCameraPreviewActivity.cameraPreview.getHeight());
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void compressImage(final String str, final String str2) {
        DisneyCompressor.with(this).load(ImageUtils.createFile(str, str2), str, str2).ignoreBySize(100).setImageQuality(this.photoQuality).setFocusAlpha(false).setCompressListener(new OnCompressListener() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.8
            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onError(Throwable th) {
            }

            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onStart() {
            }

            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onSuccess(File file) {
                RealNameCameraPreviewActivity.this.onCompressImageSuccess(str, str2);
            }
        }).compress();
    }

    private Bitmap getImageInFrame(byte[] bArr) {
        Bitmap bitmapAdjustScanBitmap = adjustScanBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length));
        RealNameOverlayView.OverlayHolder overlayHolder = getOverlayHolder();
        if (overlayHolder == null) {
            return bitmapAdjustScanBitmap;
        }
        Rect rect = overlayHolder.overlayRect;
        int i = rect.right - rect.left;
        int i2 = rect.bottom - rect.top;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapAdjustScanBitmap, overlayHolder.overlayWidth, overlayHolder.overlayHeight, true);
        bitmapAdjustScanBitmap.recycle();
        return (i <= 0 || i2 <= 0) ? bitmapCreateScaledBitmap : Bitmap.createBitmap(bitmapCreateScaledBitmap, rect.left, rect.top, i, i2);
    }

    private void getUserProfileFromOcr(String str, String str2) {
        setUIEnabled(false);
        this.compressedImageFilePath = str;
        this.compressedImageFileName = str2;
        OcrRequest ocrRequest = new OcrRequest(getDocumentType(), ImageUtils.getPhotoFileBytes(str, str2), getPassUserData());
        ocrRequest.setCountryCode(getCountryCode());
        this.facialPassManager.getUserProfileFromOcr(ocrRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleOcrExceptionError(int i) {
        if (i == 2004) {
            onPhotoRecognized(null);
            return;
        }
        if (i == 3007) {
            setUIEnabled(true);
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_ID_NUMBER, getString(R.string.error_occurred), getString(R.string.registe_passport_type_notice));
        } else if (i != 4008) {
            setUIEnabled(true);
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_ID_NUMBER, getString(R.string.error_occurred), getString(R.string.idcard_not_recognized));
        } else {
            setUIEnabled(true);
            showErrorBannerWithAnimation(FacialPassConstants.ERROR_CHECK_ID_NUMBER, getString(R.string.error_upload_title), getString(R.string.id_card_number_not_same));
        }
    }

    private void onPhotoRecognized(UserProfileData userProfileData) {
        OcrCallbackListener ocrCallbackListener = this.OcrCallback;
        if (ocrCallbackListener != null) {
            ocrCallbackListener.onPhotoRecognized(this.compressedImageFilePath, this.compressedImageFileName, userProfileData);
        }
    }

    private void processOcrError(String str, String str2) {
        setUIEnabled(true);
        MulanBanner.from(str2, FacialPassConstants.ERROR_GET_OCR_DATA, this).withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).withTitle(str).cancelable().show();
        restartPreview();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void restartPreview() {
        SmartCamera smartCamera = this.camera;
        if (smartCamera != null) {
            int cameraFacing = smartCamera.getCameraFacing();
            this.camera.release();
            this.camera = new CameraBuilder(this).setFacing(cameraFacing).setRequestedPreviewSize(DEFAULT_PREVIEW_WIDTH, DEFAULT_PREVIEW_HEIGHT).build();
            startPreview();
        }
    }

    private void setClickListeners() {
        long j = 1000;
        this.switchCameraImageView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNameCameraPreviewActivity.this.trackSwitchCameraAction();
                RealNameCameraPreviewActivity.this.switchCamera();
            }
        });
        this.captureImageView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.2
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                MulanBanner.dismissCurrentBanner();
                RealNameCameraPreviewActivity realNameCameraPreviewActivity = RealNameCameraPreviewActivity.this;
                realNameCameraPreviewActivity.takePicture(realNameCameraPreviewActivity);
            }
        });
        this.scanCancelTextView.setOnClickListener(this.backEventListener);
        this.scanRetakeTextView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.3
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNameCameraPreviewActivity.this.trackRetakePhotoAction();
                RealNameCameraPreviewActivity.this.trackTackProfilePhotoState();
                RealNameCameraPreviewActivity.this.retakePhoto();
            }
        });
        this.uploadTextView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.4
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                Preconditions.checkNotNull(RealNameCameraPreviewActivity.this.profilePhotoTemporaryFilePath, "profile path cannot be null.");
                Preconditions.checkNotNull(RealNameCameraPreviewActivity.this.profilePhotoTemporaryFileName, "profile name cannot be null.");
                RealNameCameraPreviewActivity.this.trackUploadPhotoAction();
                RealNameCameraPreviewActivity realNameCameraPreviewActivity = RealNameCameraPreviewActivity.this;
                realNameCameraPreviewActivity.uploadPhoto(realNameCameraPreviewActivity.profilePhotoTemporaryFilePath, RealNameCameraPreviewActivity.this.profilePhotoTemporaryFileName);
            }
        });
        this.overlayView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (RealNameCameraPreviewActivity.this.cameraPreview != null && RealNameCameraPreviewActivity.this.cameraPreview.getSmartCamera() != null && RealNameCameraPreviewActivity.this.cameraPreview.getSmartCamera().getCamera() != null) {
                    RealNameCameraPreviewActivity realNameCameraPreviewActivity = RealNameCameraPreviewActivity.this;
                    realNameCameraPreviewActivity.changeCameraFocus(realNameCameraPreviewActivity.cameraPreview, motionEvent, RealNameCameraPreviewActivity.this.overlayView, 50);
                }
                return false;
            }
        });
    }

    private void startPreview() {
        try {
            this.cameraPreview.start(this.camera);
            this.camera.setOnPreviewFrameCallback(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void switchCamera() {
        SmartCamera smartCamera = this.camera;
        if (smartCamera != null) {
            int switchedCameraFacing = smartCamera.getSwitchedCameraFacing();
            this.camera.release();
            this.camera = new CameraBuilder(this).setFacing(switchedCameraFacing).setRequestedPreviewSize(DEFAULT_PREVIEW_WIDTH, DEFAULT_PREVIEW_HEIGHT).build();
            startPreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePicture(Camera.PictureCallback pictureCallback) {
        SmartCamera smartCamera = this.camera;
        if (smartCamera != null) {
            smartCamera.takePicture(null, null, null, pictureCallback);
        }
    }

    public Bitmap adjustPictureAngle(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.setRotate(this.camera.getPreviewRotationAngle(), bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public void changeCameraFocus(CameraPreview cameraPreview, MotionEvent motionEvent, RealNameOverlayView realNameOverlayView, int i) {
        Preconditions.checkNotNull(cameraPreview.getSmartCamera().getCamera(), "camera cannot be null.");
        Camera camera = cameraPreview.getSmartCamera().getCamera();
        Camera.Parameters parameters = camera.getParameters();
        Camera.Area area = new Camera.Area(getCameraFocusAreaByTouchPoint(motionEvent, i), 1000);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (parameters.getMaxNumMeteringAreas() > 0) {
            arrayList.add(area);
            arrayList2.add(area);
        }
        parameters.setFocusMode("auto");
        parameters.setFocusAreas(arrayList2);
        parameters.setMeteringAreas(arrayList);
        try {
            camera.cancelAutoFocus();
            camera.setParameters(parameters);
            camera.autoFocus(this.cameraFocusCallBack);
        } catch (Exception e) {
            ExceptionHandler.normal(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean checkPermission(String... strArr) {
        if (strArr != null && strArr.length >= 1) {
            for (String str : strArr) {
                if (checkSelfPermission(str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Matrix matrix = new Matrix();
        if (this.camera.getCameraFacing() == 1) {
            matrix.postScale(-1.0f, 1.0f, bitmap.getWidth() / 2, 0.0f);
        }
        return Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix, true);
    }

    public Rect getCameraFocusAreaByTouchPoint(MotionEvent motionEvent, int i) {
        int x = ((int) ((motionEvent.getX() / this.overlayView.getWidth()) * 2000.0f)) - 1000;
        int y = ((int) ((motionEvent.getY() / this.overlayView.getHeight()) * 2000.0f)) - 1000;
        Rect rect = new Rect();
        rect.left = Math.max(x - i, -1000);
        rect.top = Math.max(y - i, -1000);
        rect.right = Math.min(x + i, 1000);
        rect.bottom = Math.min(y + i, 1000);
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Rect getCameraLensArea(RealNameCameraLensArea realNameCameraLensArea, int i) {
        this.overlayView.setPreviewType(i);
        return realNameCameraLensArea.getCameraLensArea(this, i);
    }

    protected String getCountryCode() {
        return null;
    }

    protected String getDocumentType() {
        return null;
    }

    public RealNameOverlayView.OverlayHolder getOverlayHolder() {
        return this.overlayView.getOverlayHolder();
    }

    protected PassUserInfo getPassUserData() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    protected void initViews() {
        RelativeLayout relativeLayout = (RelativeLayout) getLayoutInflater().inflate(R.layout.camera_preview_real_name_activity, (ViewGroup) null);
        this.titleTextView = (TextView) relativeLayout.findViewById(R.id.title_text_view);
        this.overlayView = (RealNameOverlayView) relativeLayout.findViewById(R.id.overlay);
        this.captureImageView = (ImageView) relativeLayout.findViewById(R.id.capture_image_view);
        this.outLineImageView = (ImageView) relativeLayout.findViewById(R.id.out_line_image_view);
        this.loadingView = relativeLayout.findViewById(R.id.loading_viewgroup);
        this.switchCameraImageView = (ImageView) relativeLayout.findViewById(R.id.switch_camera_image_view);
        this.cameraPreview = (CameraPreview) relativeLayout.findViewById(R.id.camera_preview);
        this.scanCancelTextView = relativeLayout.findViewById(R.id.scan_cancel_textview);
        this.scanRetakeTextView = relativeLayout.findViewById(R.id.scan_retake_textview);
        this.uploadTextView = relativeLayout.findViewById(R.id.upload_textview);
        addViewToContainer(relativeLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void onBackPressed() {
        super/*android.app.Activity*/.finish();
    }

    protected void onCompressImageSuccess(String str, String str2) {
        getUserProfileFromOcr(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(com.disney.wdpro.support.R.anim.pull_up_from_bottom, com.disney.wdpro.support.R.anim.do_nothing);
        if (!checkPermission(Permission.CAMERA)) {
            finish();
            return;
        }
        setClickListeners();
        this.cameraPreview.setStartPreviewListener(this);
        this.camera = new CameraBuilder(this).setRequestedPreviewSize(DEFAULT_PREVIEW_WIDTH, DEFAULT_PREVIEW_HEIGHT).build();
        this.facialPassManager = ((FacialPassComponentProvider) getApplication()).getFacialPassComponent().getFacialPassManager();
        if (this.facePhotoType) {
            this.outLineImageView.setVisibility(0);
        } else {
            this.overlayView.setText(R.string.scan_idcard_remind);
            this.outLineImageView.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        this.cameraPreview.removeFacialPreview();
        this.cameraPreview.release();
        setGuideRectCallback(null);
        setOcrCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.camera.CameraPreview.StartPreviewListener
    public void onFail() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        this.cameraPreview.stop();
        this.loadingView.setVisibility(8);
        setResult(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.hardware.Camera.PictureCallback
    public void onPictureTaken(byte[] bArr, Camera camera) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        Bitmap imageInFrame = getImageInFrame(bArr);
        String str = System.currentTimeMillis() + FacialPassConstants.PICTURE_FORMAT;
        String strSaveBitmap = ImageUtils.saveBitmap(this, imageInFrame, str, this.photoQuality);
        imageInFrame.recycle();
        if (strSaveBitmap != null) {
            trackUploadPhotoState();
            this.scanCancelTextView.setVisibility(8);
            this.scanRetakeTextView.setVisibility(0);
            this.captureImageView.setVisibility(4);
            this.uploadTextView.setVisibility(0);
            this.switchCameraImageView.setVisibility(8);
            this.outLineImageView.setVisibility(8);
            this.profilePhotoTemporaryFileName = str;
            this.profilePhotoTemporaryFilePath = strSaveBitmap;
            this.overlayView.setOutlinePictureStatus(false);
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        if (this.scanRetakeTextView.getVisibility() == 0) {
            this.cameraPreview.addFacialPreview();
        } else {
            this.cameraPreview.removeFacialPreview();
            restartPreview();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void processOcrResponseData(FacialPassManager.OcrResponseEvent ocrResponseEvent) {
        UserProfileResponse payload = ocrResponseEvent.getPayload();
        if (payload == null) {
            trackUploadFailed();
            processOcrError(getString(R.string.error_occurred), getString(R.string.banner_service_error_right_now));
        } else if (payload.isSuccess()) {
            onPhotoRecognized(payload.getData());
        } else {
            trackUploadFailed();
            handleOcrExceptionError(payload.getErrorCode());
        }
    }

    public void retakePhoto() {
        this.cameraPreview.removeFacialPreview();
        restartPreview();
        this.scanCancelTextView.setVisibility(0);
        this.scanRetakeTextView.setVisibility(8);
        this.captureImageView.setVisibility(0);
        this.uploadTextView.setVisibility(8);
        if (this.facePhotoType) {
            this.overlayView.setOutlinePictureStatus(false);
            this.switchCameraImageView.setVisibility(0);
            this.outLineImageView.setVisibility(0);
        } else {
            this.overlayView.setOutlinePictureStatus(true);
            this.switchCameraImageView.setVisibility(8);
            this.outLineImageView.setVisibility(8);
        }
    }

    public void setCameraFacing(int i) {
        SmartCamera smartCamera = this.camera;
        if (smartCamera != null) {
            smartCamera.setFacing(i);
        }
    }

    public void setGuideRectCallback(RealNameOverlayView.GuideRectCallback guideRectCallback) {
        RealNameOverlayView realNameOverlayView = this.overlayView;
        if (realNameOverlayView != null) {
            realNameOverlayView.setGuideRectCallback(guideRectCallback);
        }
    }

    public void setOcrCallback(OcrCallbackListener ocrCallbackListener) {
        this.OcrCallback = ocrCallbackListener;
    }

    public void setPhotoQuality(int i) {
        this.photoQuality = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setResult(String str, String str2, String str3, UserProfileData userProfileData) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(FacialPassConstants.EXTRA_PICTURE_PATH, str);
        intent.putExtra(FacialPassConstants.EXTRA_PICTURE_NAME, str2);
        intent.putExtra(FacialPassConstants.EXTRA_PHOTO_QUALITY, str3);
        if (userProfileData != null) {
            intent.putExtra(FacialPassConstants.EXTRA_USER_PROFILE, userProfileData);
            this.sessionInstance.setRestoreMiddleUserProfileData(userProfileData);
        }
        setResult(-1, intent);
        this.sessionInstance.setRestoreMiddleStartActivityResult(-1);
        finish();
    }

    protected void setTitle(String str) {
        this.titleTextView.setText(str);
    }

    public void setUIEnabled(boolean z) {
        this.loadingView.setVisibility(z ? 8 : 0);
        this.scanCancelTextView.setEnabled(z);
        this.scanRetakeTextView.setEnabled(z);
        this.uploadTextView.setEnabled(z);
        this.captureImageView.setEnabled(z);
        this.switchCameraImageView.setEnabled(z);
    }

    protected void setVisibility(int[] iArr, int i) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        for (int i2 : iArr) {
            View viewFindViewById = findViewById(i2);
            if (viewFindViewById != null && viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    protected void showErrorBannerWithAnimation(String str, String str2, String str3) {
        retakePhoto();
        MulanBanner.from(str3, str, this).withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).withTitle(str2).withBannerAnimation(com.disney.wdpro.support.R.style.banner_animation_fade).withBannerPositionY(getResources().getDimensionPixelSize(R.dimen.facial_pass_camera_toast_height)).setAutoCancelTimeWithCloseButton(3000).cancelable().show();
    }

    public void trackRetakePhotoAction() {
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_RETAKE_PHOTO, FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    public void trackSwitchCameraAction() {
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_SWITCH_CAMERA, FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }

    public void trackTackProfilePhotoState() {
        this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_TAKE_PROFILE_PHOTO, RealNameCameraPreviewActivity.class.getSimpleName(), new HashMap());
    }

    protected void trackUploadFailed() {
        Map<String, String> mapCreateVerifyIdCameraMap;
        if (this.isFromOptIn) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createFacialOptInCameraMap(), FacialPassConstants.ANALYTICS_VALUE_POPUP_UPLOAD_FAIL));
        } else {
            if (this.isFromOptOut) {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils2.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils2.withPopUpName(realNameFacialAnalyticsUtils2.createFacialOptOutCameraMap(), FacialPassConstants.ANALYTICS_VALUE_POPUP_UPLOAD_FAIL));
                return;
            }
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils3 = RealNameFacialAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            if (this.facePhotoType) {
                mapCreateVerifyIdCameraMap = getPassUserData().isChildType() ? realNameFacialAnalyticsUtils3.createVerifyFaceChildCameraMap() : realNameFacialAnalyticsUtils3.createVerifyFaceCameraMap();
            } else {
                mapCreateVerifyIdCameraMap = realNameFacialAnalyticsUtils3.createVerifyIdCameraMap();
            }
            realNameFacialAnalyticsUtils3.trackWithPopView(analyticsHelper, realNameFacialAnalyticsUtils3.withPopUpName(mapCreateVerifyIdCameraMap, FacialPassConstants.ANALYTICS_VALUE_POPUP_UPLOAD_FAIL));
        }
    }

    public void trackUploadPhotoAction() {
        Map<String, String> mapCreateVerifyIdCameraMap;
        if (this.isFromOptIn) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createFacialOptInCameraMap(), FacialPassConstants.ANALYTICS_VALUE_CONFIRM_PHOTO));
        } else {
            if (this.isFromOptOut) {
                RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
                realNameFacialAnalyticsUtils2.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils2.withCTAName(realNameFacialAnalyticsUtils2.createFacialOptOutCameraMap(), FacialPassConstants.ANALYTICS_VALUE_CONFIRM_PHOTO));
                return;
            }
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils3 = RealNameFacialAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            if (this.facePhotoType) {
                mapCreateVerifyIdCameraMap = getPassUserData().isChildType() ? realNameFacialAnalyticsUtils3.createVerifyFaceChildCameraMap() : realNameFacialAnalyticsUtils3.createVerifyFaceCameraMap();
            } else {
                mapCreateVerifyIdCameraMap = realNameFacialAnalyticsUtils3.createVerifyIdCameraMap();
            }
            realNameFacialAnalyticsUtils3.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils3.withCTAName(mapCreateVerifyIdCameraMap, FacialPassConstants.ANALYTICS_VALUE_CONFIRM_PHOTO));
        }
    }

    public void trackUploadPhotoState() {
        this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_UOLOAD_PHOTO, RealNameCameraPreviewActivity.class.getSimpleName(), new HashMap());
    }

    public void uploadPhoto(String str, String str2) {
        setUIEnabled(false);
        compressImage(str, str2);
    }
}
