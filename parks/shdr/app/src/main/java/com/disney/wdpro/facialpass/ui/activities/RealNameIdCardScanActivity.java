package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.RealNameCameraLensArea;
import com.disney.wdpro.facialpass.service.models.UserProfileData;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;
import com.google.common.base.Preconditions;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0014J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/RealNameIdCardScanActivity;", "Lcom/disney/wdpro/facialpass/ui/activities/RealNameCameraPreviewActivity;", "<init>", "()V", "documentType", "", "passUser", "Lcom/disney/wdpro/facialpass/service/models/PassUserInfo;", "photoQuality", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "getDocumentType", "getPassUserData", "onOcrResponseEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseEvent;", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RealNameIdCardScanActivity extends RealNameCameraPreviewActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IDCARD_CAMERA_LENS_HEIGHT_WEIGHT = 5;
    public static final int IDCARD_CAMERA_LENS_WIDTH_WEIGHT = 8;
    public static final float IDCARD_CAMERA_MARGIN_TOP_PROPORTION = 0.213f;
    public static final float IDCARD_CAMERA_OVERLAY_SCREEN_HEIGHT_PROPORTION = 0.348f;
    public static final float IDCARD_CAMERA_OVERLAY_SCREEN_WIDTH_PROPORTION = 0.8f;
    private String documentType;
    private PassUserInfo passUser;
    private int photoQuality;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/RealNameIdCardScanActivity$Companion;", "", "<init>", "()V", "IDCARD_CAMERA_MARGIN_TOP_PROPORTION", "", "IDCARD_CAMERA_OVERLAY_SCREEN_WIDTH_PROPORTION", "IDCARD_CAMERA_OVERLAY_SCREEN_HEIGHT_PROPORTION", "IDCARD_CAMERA_LENS_WIDTH_WEIGHT", "", "IDCARD_CAMERA_LENS_HEIGHT_WEIGHT", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "documentType", "", "passUser", "Lcom/disney/wdpro/facialpass/service/models/PassUserInfo;", "photoQuality", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String documentType, PassUserInfo passUser, int photoQuality) {
            Intrinsics.checkNotNullParameter(documentType, "documentType");
            Intrinsics.checkNotNullParameter(passUser, "passUser");
            Preconditions.checkNotNull(documentType, "documentType cannot be empty.", new Object[0]);
            Preconditions.checkNotNull(passUser, "passUser cannot be empty.", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) RealNameIdCardScanActivity.class);
            intent.putExtra(FacialPassConstants.EXTRA_DOCUMENT_TYPE, documentType);
            intent.putExtra(FacialPassConstants.EXTRA_PASS_USER, passUser);
            intent.putExtra(FacialPassConstants.EXTRA_PHOTO_QUALITY, photoQuality);
            return intent;
        }
    }

    public static final Intent createIntent(Context context, String str, PassUserInfo passUserInfo, int i) {
        return INSTANCE.createIntent(context, str, passUserInfo, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect onCreate$lambda$0(RealNameIdCardScanActivity realNameIdCardScanActivity) {
        return realNameIdCardScanActivity.getCameraLensArea(new RealNameCameraLensArea.CameraLensAreaBuilder().buildProviewHolder(realNameIdCardScanActivity.getOverlayHolder()).buildCameraDesignProportion(8, 5).buildScreenDesignProportion(0.8f, 0.348f).buildCameraDesignMarginTopProportion(0.213f).build(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(RealNameIdCardScanActivity realNameIdCardScanActivity, String str, String str2, UserProfileData userProfileData) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        realNameIdCardScanActivity.sessionInstance.setRestoreMiddleIdCardPhotoName(str2);
        realNameIdCardScanActivity.sessionInstance.setRestoreMiddleIdCardPhotoPath(str);
        realNameIdCardScanActivity.setResult(str, str2, "", userProfileData);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    protected String getDocumentType() {
        return this.documentType;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity
    /* JADX INFO: renamed from: getPassUserData, reason: from getter */
    protected PassUserInfo getPassUser() {
        return this.passUser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            this.documentType = intent.getStringExtra(FacialPassConstants.EXTRA_DOCUMENT_TYPE);
            this.passUser = (PassUserInfo) intent.getParcelableExtra(FacialPassConstants.EXTRA_PASS_USER);
            this.photoQuality = intent.getIntExtra(FacialPassConstants.EXTRA_PHOTO_QUALITY, 70);
        }
        setVisibility(new int[]{R.id.scan_cancel_textview, R.id.capture_image_view}, 0);
        setCameraFacing(0);
        setPhotoQuality(this.photoQuality);
        setGuideRectCallback(new RealNameOverlayView.GuideRectCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameIdCardScanActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.facialpass.ui.views.RealNameOverlayView.GuideRectCallback
            public final Rect getGuideRect() {
                return RealNameIdCardScanActivity.onCreate$lambda$0(this.f$0);
            }
        });
        setOcrCallback(new RealNameCameraPreviewActivity.OcrCallbackListener() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNameIdCardScanActivity$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity.OcrCallbackListener
            public final void onPhotoRecognized(String str, String str2, UserProfileData userProfileData) {
                RealNameIdCardScanActivity.onCreate$lambda$1(this.f$0, str, str2, userProfileData);
            }
        });
    }

    @Subscribe
    public final void onOcrResponseEvent(FacialPassManager.OcrResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.processOcrResponseData(event);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.RealNameCameraPreviewActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        this.analyticsHelper.trackStateWithSTEM(FacialAnalyticsUtils.ANALYTICS_STATE_SCAN_GOV_ID, RealNameIdCardScanActivity.class.getSimpleName(), new HashMap());
    }
}
