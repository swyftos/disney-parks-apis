package com.disney.wdpro.facialpass.ui.activities;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.CameraBuilder;
import com.disney.wdpro.facialpass.Utils.CameraPreviewHelper;
import com.disney.wdpro.facialpass.Utils.FacialUrlManager;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.facialpass.camera.CameraPreview;
import com.disney.wdpro.facialpass.camera.SmartCamera;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.RealNameCameraLensArea;
import com.disney.wdpro.facialpass.ui.views.FacialCapturedView;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;
import com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 [2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001[B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010.\u001a\u00020\u001eH&J\u0012\u0010/\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020\u001eH\u0002J\b\u00103\u001a\u00020\u001eH\u0004J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\u001eH\u0002J\u0010\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u000209H\u0014J\u001a\u0010:\u001a\u00020\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010;\u001a\u00020<H\u0004J\u0010\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020<H\u0004J\b\u0010>\u001a\u00020\u001eH\u0004J\u0010\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020<H\u0004J\b\u0010A\u001a\u00020\u001eH\u0004J\b\u0010B\u001a\u00020\u001eH\u0002J\b\u0010C\u001a\u00020\u001eH\u0002J\b\u0010D\u001a\u00020\u001eH\u0002J\u001a\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020<H\u0002J\b\u0010J\u001a\u00020\u001eH\u0002J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u00020L2\b\u0010P\u001a\u0004\u0018\u00010LH\u0002J\u0010\u0010Q\u001a\u00020<2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010R\u001a\u00020<2\u0006\u0010;\u001a\u00020<H\u0002J\u001c\u0010S\u001a\u00020\u001e2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u001c\u0010V\u001a\u00020\u001e2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010W\u001a\u00020\u001eH\u0014J\b\u0010X\u001a\u00020\u001eH\u0014J\b\u0010Y\u001a\u00020\u001eH\u0014J\b\u0010Z\u001a\u00020\u001eH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/BaseCameraPreviewActivity;", "Lcom/disney/wdpro/facialpass/ui/activities/BaseScanActivity;", "Landroid/hardware/Camera$PreviewCallback;", "Landroid/hardware/Camera$PictureCallback;", "Lcom/disney/wdpro/facialpass/camera/CameraPreview$StartPreviewListener;", "<init>", "()V", "smartCamera", "Lcom/disney/wdpro/facialpass/camera/SmartCamera;", "overlayView", "Lcom/disney/wdpro/facialpass/ui/views/RealNameOverlayView;", "systemSetting", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "facialIdCardGuideLineDialog", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog;", "getFacialIdCardGuideLineDialog", "()Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog;", "setFacialIdCardGuideLineDialog", "(Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialGuideLineDialog;)V", "facialPassEnvironment", "Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", "getFacialPassEnvironment", "()Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", "setFacialPassEnvironment", "(Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;)V", "galleryLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "goPicturePreViewpage", "", "path", "", "name", "cameraPreview", "Lcom/disney/wdpro/facialpass/camera/CameraPreview;", "getCameraPreview", "()Lcom/disney/wdpro/facialpass/camera/CameraPreview;", "setCameraPreview", "(Lcom/disney/wdpro/facialpass/camera/CameraPreview;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "initCameraPreview", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initDialog", "initGuideLine", "getGuideLineType", "Lcom/disney/wdpro/facialpass/Utils/FacialUrlManager$Type;", "initAgreementDialog", "processOcrResponseData", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;", "setGuideRectCallback", "cardType", "", "getScanTitle", "checkAlbumPermission", "setCameraFacing", "facing", "takePicture", "retakePhoto", "restartPreview", "startPreview", "getCameraLensArea", "Landroid/graphics/Rect;", "cameraLensArea", "Lcom/disney/wdpro/facialpass/service/models/RealNameCameraLensArea;", "previewType", "iniCamera", "getImageInFrame", "Landroid/graphics/Bitmap;", "data", "", "adjustScanBitmap", "bitmap", "getScanSubTitle", "getGuidelineTitle", "onPreviewFrame", UIProperty.action_type_camera, "Landroid/hardware/Camera;", "onPictureTaken", "onResume", "onPause", "onDestroy", "onFail", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCameraPreviewActivity extends BaseScanActivity implements Camera.PreviewCallback, Camera.PictureCallback, CameraPreview.StartPreviewListener {
    private static final int DEFAULT_PREVIEW_HEIGHT = 960;
    private static final int DEFAULT_PREVIEW_WIDTH = 1280;

    @Inject
    public ACPUtils acpUtils;
    private CameraPreview cameraPreview;
    protected FacialGuideLineDialog facialIdCardGuideLineDialog;

    @Inject
    public FacialPassEnvironment facialPassEnvironment;
    private final ActivityResultLauncher galleryLauncher;
    private RealNameOverlayView overlayView;
    private SmartCamera smartCamera;
    private SystemSetting systemSetting;
    private static int photoQuality = 70;

    public BaseCameraPreviewActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BaseCameraPreviewActivity.galleryLauncher$lambda$0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.galleryLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Bitmap adjustScanBitmap(Bitmap bitmap) {
        CameraPreview cameraPreview;
        if (bitmap == null) {
            throw new IllegalArgumentException("Bitmap cannot be null");
        }
        CameraPreview cameraPreview2 = this.cameraPreview;
        if ((cameraPreview2 != null && cameraPreview2.getWidth() == 0) || ((cameraPreview = this.cameraPreview) != null && cameraPreview.getHeight() == 0)) {
            throw new IllegalStateException("Camera preview dimensions must not be zero");
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        CameraPreviewHelper cameraPreviewHelper = CameraPreviewHelper.INSTANCE;
        ref$ObjectRef.element = cameraPreviewHelper.adjustPictureAngle(bitmap, this.smartCamera);
        CameraPreview cameraPreview3 = this.cameraPreview;
        Float fValueOf = cameraPreview3 != null ? Float.valueOf(cameraPreview3.getWidth()) : null;
        Intrinsics.checkNotNull(fValueOf);
        float fFloatValue = fValueOf.floatValue();
        CameraPreview cameraPreview4 = this.cameraPreview;
        Float fValueOf2 = cameraPreview4 != null ? Float.valueOf(cameraPreview4.getHeight()) : null;
        Intrinsics.checkNotNull(fValueOf2);
        float fFloatValue2 = fFloatValue / fValueOf2.floatValue();
        float height = ((Bitmap) ref$ObjectRef.element).getHeight() * fFloatValue2;
        float height2 = ((Bitmap) ref$ObjectRef.element).getHeight();
        if (height > ((Bitmap) ref$ObjectRef.element).getWidth()) {
            ref$ObjectRef.element = cameraPreviewHelper.createCroppedBitmap((Bitmap) ref$ObjectRef.element, 0, 0, ((Bitmap) ref$ObjectRef.element).getWidth(), (int) (((Bitmap) ref$ObjectRef.element).getWidth() / fFloatValue2));
        } else {
            SmartCamera smartCamera = this.smartCamera;
            ref$ObjectRef.element = cameraPreviewHelper.createCroppedBitmap((Bitmap) ref$ObjectRef.element, (smartCamera == null || smartCamera.getCameraFacing() != 1) ? 0 : ((Bitmap) ref$ObjectRef.element).getWidth() - ((int) height), 0, (int) height, (int) height2);
        }
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BaseCameraPreviewActivity.adjustScanBitmap$lambda$7(this.f$0, ref$ObjectRef);
            }
        });
        return (Bitmap) ref$ObjectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void adjustScanBitmap$lambda$7(BaseCameraPreviewActivity baseCameraPreviewActivity, Ref$ObjectRef ref$ObjectRef) {
        FacialCapturedView facialCapturedView;
        CameraPreview cameraPreview = baseCameraPreviewActivity.cameraPreview;
        if (cameraPreview == null || (facialCapturedView = cameraPreview.getFacialCapturedView()) == null) {
            return;
        }
        Bitmap bitmap = (Bitmap) ref$ObjectRef.element;
        CameraPreview cameraPreview2 = baseCameraPreviewActivity.cameraPreview;
        Integer numValueOf = cameraPreview2 != null ? Integer.valueOf(cameraPreview2.getWidth()) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        CameraPreview cameraPreview3 = baseCameraPreviewActivity.cameraPreview;
        Integer numValueOf2 = cameraPreview3 != null ? Integer.valueOf(cameraPreview3.getHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        facialCapturedView.setPreviewBitmap(bitmap, iIntValue, numValueOf2.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAlbumPermission$lambda$3(BaseCameraPreviewActivity baseCameraPreviewActivity, List list) {
        baseCameraPreviewActivity.openAlbum(baseCameraPreviewActivity.galleryLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void checkAlbumPermission$lambda$4(BaseCameraPreviewActivity baseCameraPreviewActivity, List list) {
        if (AndPermission.hasAlwaysDeniedPermission(baseCameraPreviewActivity.getBaseContext(), (List<String>) list)) {
            SystemSetting systemSetting = baseCameraPreviewActivity.systemSetting;
            if (systemSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("systemSetting");
                systemSetting = null;
            }
            String privacyAlbumAlertText = baseCameraPreviewActivity.getAcpUtils().getPrivacyAlbumAlertText();
            if (privacyAlbumAlertText == null) {
                privacyAlbumAlertText = baseCameraPreviewActivity.getString(R.string.album_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
            }
            String privacyAlbumAlertMessage = baseCameraPreviewActivity.getAcpUtils().getPrivacyAlbumAlertMessage();
            if (privacyAlbumAlertMessage == null) {
                privacyAlbumAlertMessage = baseCameraPreviewActivity.getString(R.string.album_permissions_setting);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertMessage, "getString(...)");
            }
            systemSetting.showSetting(privacyAlbumAlertText, privacyAlbumAlertMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void galleryLauncher$lambda$0(BaseCameraPreviewActivity baseCameraPreviewActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intrinsics.checkNotNull(activityResult);
            CameraPreviewHelper.FileInfo pictureInfoByIntent = baseCameraPreviewActivity.getPictureInfoByIntent(activityResult);
            String strComponent1 = pictureInfoByIntent.getName();
            String strComponent2 = pictureInfoByIntent.getPath();
            if (strComponent2 == null || strComponent1 == null) {
                return;
            }
            baseCameraPreviewActivity.goPicturePreViewpage(strComponent2, strComponent1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Rect getCameraLensArea(RealNameCameraLensArea cameraLensArea, int previewType) {
        RealNameOverlayView realNameOverlayView = this.overlayView;
        if (realNameOverlayView != null) {
            realNameOverlayView.setPreviewType(previewType);
        }
        return cameraLensArea.getCameraLensArea(this, previewType);
    }

    private final FacialUrlManager.Type getGuideLineType() {
        String documentType = getDocumentType();
        if (!Intrinsics.areEqual(documentType, "IDENTIFY_CARD") && Intrinsics.areEqual(documentType, "PASSPORT")) {
            return FacialUrlManager.Type.COMMON_PASSPORT;
        }
        return FacialUrlManager.Type.COMMON_ID_PHOTO;
    }

    private final int getGuidelineTitle(int cardType) {
        if (cardType == 0) {
            return com.disney.wdpro.facialpass.R.string.scan_idcard_remind_title;
        }
        if (cardType != 1) {
            return 0;
        }
        return com.disney.wdpro.facialpass.R.string.scan_passport_remind_title;
    }

    private final Bitmap getImageInFrame(byte[] data) {
        RealNameOverlayView.OverlayHolder overlayHolder;
        Bitmap bitmapAdjustScanBitmap = adjustScanBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(data, 0, data.length));
        RealNameOverlayView realNameOverlayView = this.overlayView;
        if (realNameOverlayView == null || (overlayHolder = realNameOverlayView.getOverlayHolder()) == null) {
            return bitmapAdjustScanBitmap;
        }
        Rect rect = overlayHolder.overlayRect;
        int i = rect.right - rect.left;
        int i2 = rect.bottom - rect.top;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapAdjustScanBitmap, overlayHolder.overlayWidth, overlayHolder.overlayHeight, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        bitmapAdjustScanBitmap.recycle();
        if (i <= 0 || i2 <= 0) {
            return bitmapCreateScaledBitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, rect.left, rect.top, i, i2);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    private final int getScanSubTitle(int cardType) {
        if (cardType == 0) {
            return com.disney.wdpro.facialpass.R.string.scan_idcard_remind;
        }
        if (cardType != 1) {
            return 0;
        }
        return com.disney.wdpro.facialpass.R.string.scan_passport_remind;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void goPicturePreViewpage(String path, String name) {
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(PicturePreviewWithAlbumActivity.INSTANCE.createIntent(this, path, name, getTransferAllData(), getDocumentType())).withRequestCode(10001).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        navigate("", intentNavigationEntryBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void iniCamera() {
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview != null) {
            cameraPreview.setStartPreviewListener(this);
        }
        this.smartCamera = new CameraBuilder(this).setRequestedPreviewSize(DEFAULT_PREVIEW_WIDTH, DEFAULT_PREVIEW_HEIGHT).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAgreementDialog() {
        new MulanStyleDialog.Builder(this).setMulanTitle(getString(com.disney.wdpro.facialpass.R.string.facial_scan_confirm_title)).setMulanHasHtmlText(false).setMulanMessage(getString(com.disney.wdpro.facialpass.R.string.facial_scan_confirm_content)).setPositiveButton(getString(com.disney.wdpro.facialpass.R.string.facial_scan_confirm_agree)).setNegativeButton(getString(com.disney.wdpro.facialpass.R.string.facial_scan_confirm_not_agree)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity.initAgreementDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
                BaseCameraPreviewActivity.this.setTransferAllData(false);
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                BaseCameraPreviewActivity.this.setTransferAllData(true);
            }
        }).show();
    }

    private final void initDialog() {
        initLoadingDialog();
        initAgreementDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void restartPreview() {
        SmartCamera smartCamera = this.smartCamera;
        Integer numValueOf = smartCamera != null ? Integer.valueOf(smartCamera.getCameraFacing()) : null;
        SmartCamera smartCamera2 = this.smartCamera;
        if (smartCamera2 != null) {
            smartCamera2.release();
        }
        CameraBuilder cameraBuilder = new CameraBuilder(this);
        if (numValueOf != null) {
            cameraBuilder.setFacing(numValueOf.intValue());
        }
        cameraBuilder.setRequestedPreviewSize(DEFAULT_PREVIEW_WIDTH, DEFAULT_PREVIEW_HEIGHT);
        this.smartCamera = cameraBuilder.build();
        startPreview();
    }

    private final void retakePhoto() {
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview != null) {
            cameraPreview.removeFacialPreview();
        }
        restartPreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect setGuideRectCallback$lambda$2(RealNameOverlayView realNameOverlayView, int i, BaseCameraPreviewActivity baseCameraPreviewActivity) {
        RealNameCameraLensArea.CameraLensAreaBuilder cameraLensAreaBuilderBuildProviewHolder = new RealNameCameraLensArea.CameraLensAreaBuilder().buildProviewHolder(realNameOverlayView.getOverlayHolder());
        CameraPreviewHelper cameraPreviewHelper = CameraPreviewHelper.INSTANCE;
        RealNameCameraLensArea realNameCameraLensAreaBuild = cameraLensAreaBuilderBuildProviewHolder.buildCameraDesignProportion(cameraPreviewHelper.getCameraDesignLength(i, true), cameraPreviewHelper.getCameraDesignLength(i, false)).buildScreenDesignProportion(cameraPreviewHelper.getScreenDesignLength(i, true), cameraPreviewHelper.getScreenDesignLength(i, false)).buildCameraDesignMarginTopProportion(cameraPreviewHelper.getCameraDesignMarginTop(i)).build();
        Intrinsics.checkNotNull(realNameCameraLensAreaBuild);
        return baseCameraPreviewActivity.getCameraLensArea(realNameCameraLensAreaBuild, i);
    }

    private final void startPreview() {
        try {
            CameraPreview cameraPreview = this.cameraPreview;
            if (cameraPreview != null) {
                cameraPreview.start(this.smartCamera);
            }
            SmartCamera smartCamera = this.smartCamera;
            if (smartCamera != null) {
                smartCamera.setOnPreviewFrameCallback(this);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void checkAlbumPermission() {
        String privacyAlbumAlertText = getAcpUtils().getPrivacyAlbumAlertText();
        if (privacyAlbumAlertText == null) {
            privacyAlbumAlertText = getString(R.string.album_permissions);
            Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
        }
        String privacyAlbumAlertMessage = getAcpUtils().getPrivacyAlbumAlertMessage();
        if (privacyAlbumAlertMessage == null) {
            privacyAlbumAlertMessage = getString(R.string.album_permissions_msg);
            Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertMessage, "getString(...)");
        }
        PermissionModel permissionModel = new PermissionModel(privacyAlbumAlertText, privacyAlbumAlertMessage);
        if (AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(this, new StandardChecker())) {
            openAlbum(this.galleryLauncher);
        } else if (PermissionUtils.storageGranted(this, new StandardChecker())) {
            openAlbum(this.galleryLauncher);
        } else {
            AndPermission.with((Activity) this).permission(AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE).setPermissionChecker(new StandardChecker()).onGranted(new Action() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    BaseCameraPreviewActivity.checkAlbumPermission$lambda$3(this.f$0, list);
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$$ExternalSyntheticLambda3
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    BaseCameraPreviewActivity.checkAlbumPermission$lambda$4(this.f$0, list);
                }
            }).displayTipDialog(permissionModel).start();
        }
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    protected final CameraPreview getCameraPreview() {
        return this.cameraPreview;
    }

    protected final FacialGuideLineDialog getFacialIdCardGuideLineDialog() {
        FacialGuideLineDialog facialGuideLineDialog = this.facialIdCardGuideLineDialog;
        if (facialGuideLineDialog != null) {
            return facialGuideLineDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facialIdCardGuideLineDialog");
        return null;
    }

    public final FacialPassEnvironment getFacialPassEnvironment() {
        FacialPassEnvironment facialPassEnvironment = this.facialPassEnvironment;
        if (facialPassEnvironment != null) {
            return facialPassEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facialPassEnvironment");
        return null;
    }

    protected final int getScanTitle(int cardType) {
        if (cardType == 0) {
            return com.disney.wdpro.facialpass.R.string.facial_scan_id_card_view_title;
        }
        if (cardType != 1) {
            return 0;
        }
        return com.disney.wdpro.facialpass.R.string.facial_scan_passport_view_title;
    }

    public abstract void initCameraPreview();

    /* JADX WARN: Multi-variable type inference failed */
    protected final void initGuideLine() {
        setFacialIdCardGuideLineDialog(new FacialGuideLineDialog(FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(getGuideLineType(), getFacialPassEnvironment())));
        final FacialGuideLineDialog facialIdCardGuideLineDialog = getFacialIdCardGuideLineDialog();
        facialIdCardGuideLineDialog.changeRadio(0.55f);
        String string = getApplication().getString(getGuidelineTitle(FacialPassConstants.CardPreviewType.getIndex(getDocumentType())));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        facialIdCardGuideLineDialog.setTitleText(string);
        String string2 = getApplication().getString(com.disney.wdpro.facialpass.R.string.facial_scan_guideline_button_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        facialIdCardGuideLineDialog.setButtonText(string2);
        facialIdCardGuideLineDialog.setOnStartCameraListener(new FacialGuideLineDialog.OnStartCameraListener() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$initGuideLine$1$1
            @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialGuideLineDialog.OnStartCameraListener
            public void onStartCamera() {
                facialIdCardGuideLineDialog.dismiss();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.BaseScanActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        ((FacialPassComponentProvider) application).getFacialPassComponent().inject(this);
        if (!PermissionUtils.cameraGranted(this, new DoubleChecker())) {
            finish();
            return;
        }
        this.systemSetting = new SystemSetting(this);
        initDialog();
        hideLoadingView();
        initCameraPreview();
        iniCamera();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview != null) {
            cameraPreview.removeFacialPreview();
        }
        CameraPreview cameraPreview2 = this.cameraPreview;
        if (cameraPreview2 != null) {
            cameraPreview2.release();
        }
        RealNameOverlayView realNameOverlayView = this.overlayView;
        if (realNameOverlayView != null) {
            realNameOverlayView.setGuideRectCallback(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.camera.CameraPreview.StartPreviewListener
    public void onFail() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview != null) {
            cameraPreview.stop();
        }
    }

    @Override // android.hardware.Camera.PictureCallback
    public void onPictureTaken(byte[] data, Camera camera) {
        if (data != null) {
            if (data.length == 0) {
                data = null;
            }
            if (data != null) {
                try {
                    if (camera == null) {
                        throw new IllegalArgumentException("Camera parameter cannot be null");
                    }
                    Bitmap imageInFrame = getImageInFrame(data);
                    String str = System.currentTimeMillis() + Constants.STRIP_LINE + UUID.randomUUID() + FacialPassConstants.PICTURE_FORMAT;
                    CameraPreview cameraPreview = this.cameraPreview;
                    String strSaveBitmap = ImageUtils.saveBitmap(cameraPreview != null ? cameraPreview.getContext() : null, imageInFrame, str, photoQuality);
                    if (strSaveBitmap != null) {
                        compressImage(strSaveBitmap, str);
                    }
                    imageInFrame.recycle();
                } catch (Exception e) {
                    hideLoadingView();
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] data, Camera camera) {
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        retakePhoto();
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.BaseScanActivity
    protected void processOcrResponseData(FacialPassManager.OcrResponseWithoutRealNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.processOcrResponseData(event);
        if (isOcrScanSuccess(event)) {
            return;
        }
        restartPreview();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    protected final void setCameraFacing(int facing) {
        SmartCamera smartCamera = this.smartCamera;
        if (smartCamera != null) {
            smartCamera.setFacing(facing);
        }
    }

    protected final void setCameraPreview(CameraPreview cameraPreview) {
        this.cameraPreview = cameraPreview;
    }

    protected final void setFacialIdCardGuideLineDialog(FacialGuideLineDialog facialGuideLineDialog) {
        Intrinsics.checkNotNullParameter(facialGuideLineDialog, "<set-?>");
        this.facialIdCardGuideLineDialog = facialGuideLineDialog;
    }

    public final void setFacialPassEnvironment(FacialPassEnvironment facialPassEnvironment) {
        Intrinsics.checkNotNullParameter(facialPassEnvironment, "<set-?>");
        this.facialPassEnvironment = facialPassEnvironment;
    }

    protected final void setGuideRectCallback(final RealNameOverlayView overlayView, final int cardType) {
        this.overlayView = overlayView;
        if (overlayView != null) {
            overlayView.setText(getScanSubTitle(cardType));
        }
        if (overlayView != null) {
            overlayView.setGuideRectCallback(new RealNameOverlayView.GuideRectCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity$$ExternalSyntheticLambda4
                @Override // com.disney.wdpro.facialpass.ui.views.RealNameOverlayView.GuideRectCallback
                public final Rect getGuideRect() {
                    return BaseCameraPreviewActivity.setGuideRectCallback$lambda$2(overlayView, cardType, this);
                }
            });
        }
    }

    protected final void takePicture() {
        showLoadingView();
        SmartCamera smartCamera = this.smartCamera;
        if (smartCamera != null) {
            smartCamera.takePicture(null, null, null, this);
        }
    }
}
