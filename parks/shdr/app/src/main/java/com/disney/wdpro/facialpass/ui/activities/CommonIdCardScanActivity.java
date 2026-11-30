package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.facialpass.databinding.ActivityCommonIdCardScanBinding;
import com.disney.wdpro.facialpass.databinding.IncludePhotoScanBottomViewBinding;
import com.disney.wdpro.facialpass.databinding.IncludeScanViewTitleBinding;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.fort.andjni.JniLib0;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\"\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/CommonIdCardScanActivity;", "Lcom/disney/wdpro/facialpass/ui/activities/BaseCameraPreviewActivity;", "<init>", "()V", "binding", "Lcom/disney/wdpro/facialpass/databinding/ActivityCommonIdCardScanBinding;", "getBinding", "()Lcom/disney/wdpro/facialpass/databinding/ActivityCommonIdCardScanBinding;", "binding$delegate", "Lkotlin/Lazy;", "documentType", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initListeners", "onOcrResponseWithoutRealNameEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "initCameraPreview", "getDocumentType", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonIdCardScanActivity extends BaseCameraPreviewActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return CommonIdCardScanActivity.binding_delegate$lambda$0(this.f$0);
        }
    });
    private String documentType = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/CommonIdCardScanActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "documentType", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String documentType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(documentType, "documentType");
            Intent intent = new Intent(context, (Class<?>) CommonIdCardScanActivity.class);
            intent.putExtra("documentType", documentType);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ActivityCommonIdCardScanBinding binding_delegate$lambda$0(CommonIdCardScanActivity commonIdCardScanActivity) {
        ActivityCommonIdCardScanBinding activityCommonIdCardScanBindingInflate = ActivityCommonIdCardScanBinding.inflate(commonIdCardScanActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCommonIdCardScanBindingInflate, "inflate(...)");
        return activityCommonIdCardScanBindingInflate;
    }

    private final ActivityCommonIdCardScanBinding getBinding() {
        return (ActivityCommonIdCardScanBinding) this.binding.getValue();
    }

    private final void initListeners() {
        IncludePhotoScanBottomViewBinding includePhotoScanBottomViewBinding = getBinding().photoScanBottomView;
        includePhotoScanBottomViewBinding.captureImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonIdCardScanActivity.initListeners$lambda$4$lambda$1(this.f$0, view);
            }
        });
        includePhotoScanBottomViewBinding.scanCancelTextview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonIdCardScanActivity.initListeners$lambda$4$lambda$2(this.f$0, view);
            }
        });
        includePhotoScanBottomViewBinding.albumImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonIdCardScanActivity.initListeners$lambda$4$lambda$3(this.f$0, view);
            }
        });
        IncludeScanViewTitleBinding includeScanViewTitleBinding = getBinding().scanViewTitle;
        includeScanViewTitleBinding.scanBackImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonIdCardScanActivity.initListeners$lambda$7$lambda$5(this.f$0, view);
            }
        });
        includeScanViewTitleBinding.scanTipsImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.CommonIdCardScanActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonIdCardScanActivity.initListeners$lambda$7$lambda$6(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$4$lambda$1(CommonIdCardScanActivity commonIdCardScanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonIdCardScanActivity.takePicture();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$4$lambda$2(CommonIdCardScanActivity commonIdCardScanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonIdCardScanActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$4$lambda$3(CommonIdCardScanActivity commonIdCardScanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonIdCardScanActivity.checkAlbumPermission();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$7$lambda$5(CommonIdCardScanActivity commonIdCardScanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonIdCardScanActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$7$lambda$6(CommonIdCardScanActivity commonIdCardScanActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonIdCardScanActivity.getFacialIdCardGuideLineDialog().show(commonIdCardScanActivity.getSupportFragmentManager(), "");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.BaseScanActivity
    public String getDocumentType() {
        return this.documentType;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity
    public void initCameraPreview() {
        setCameraPreview(getBinding().cameraPreview);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 10001) {
            String stringExtra = data != null ? data.getStringExtra("documentType") : null;
            if (stringExtra != null && stringExtra.length() != 0) {
                Intent intent = new Intent();
                intent.putExtra("documentType", stringExtra);
                setResult(-1, intent);
            }
            finish();
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity, com.disney.wdpro.facialpass.ui.activities.BaseScanActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(CommonIdCardScanActivity.class, this, savedInstanceState, 14);
    }

    @Subscribe
    public final void onOcrResponseWithoutRealNameEvent(FacialPassManager.OcrResponseWithoutRealNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.processOcrResponseData(event);
    }
}
