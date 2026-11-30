package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.CameraPreviewHelper;
import com.disney.wdpro.facialpass.databinding.ActivityPicturePreviewWithAlbumBinding;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/PicturePreviewWithAlbumActivity;", "Lcom/disney/wdpro/facialpass/ui/activities/BaseScanActivity;", "<init>", "()V", "binding", "Lcom/disney/wdpro/facialpass/databinding/ActivityPicturePreviewWithAlbumBinding;", "getBinding", "()Lcom/disney/wdpro/facialpass/databinding/ActivityPicturePreviewWithAlbumBinding;", "binding$delegate", "Lkotlin/Lazy;", "includeTitleBarBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_PATH, "", PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_NAME, "galleryLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "getDocumentType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initBottomView", "initIntent", "onOcrResponseWithoutRealNameEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;", "initTitleBar", "loadPreviewImage", "file", "Ljava/io/File;", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PicturePreviewWithAlbumActivity extends BaseScanActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String INTENT_KEY_DOCUMENT_TYPE = "documentType";
    private static final String INTENT_KEY_FILE_NAME = "fileName";
    private static final String INTENT_KEY_FILE_PATH = "filePath";
    private static final String INTENT_KEY_TRANSFER_ALL_DATA = "transferAllData";
    private final ActivityResultLauncher galleryLauncher;
    private IncludeTitlebarLeftImageCenterTextBinding includeTitleBarBinding;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return PicturePreviewWithAlbumActivity.binding_delegate$lambda$0(this.f$0);
        }
    });
    private String filePath = "";
    private String fileName = "";

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/PicturePreviewWithAlbumActivity$Companion;", "", "<init>", "()V", "INTENT_KEY_FILE_PATH", "", "INTENT_KEY_FILE_NAME", "INTENT_KEY_DOCUMENT_TYPE", "INTENT_KEY_TRANSFER_ALL_DATA", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_PATH, PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_NAME, PicturePreviewWithAlbumActivity.INTENT_KEY_TRANSFER_ALL_DATA, "", "documentType", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String filePath, String fileName, boolean transferAllData, String documentType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(documentType, "documentType");
            Intent intent = new Intent(context, (Class<?>) PicturePreviewWithAlbumActivity.class);
            intent.putExtra(PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_PATH, filePath);
            intent.putExtra(PicturePreviewWithAlbumActivity.INTENT_KEY_FILE_NAME, fileName);
            intent.putExtra(PicturePreviewWithAlbumActivity.INTENT_KEY_TRANSFER_ALL_DATA, transferAllData);
            intent.putExtra("documentType", documentType);
            return intent;
        }
    }

    public PicturePreviewWithAlbumActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PicturePreviewWithAlbumActivity.galleryLauncher$lambda$3(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.galleryLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ActivityPicturePreviewWithAlbumBinding binding_delegate$lambda$0(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity) {
        ActivityPicturePreviewWithAlbumBinding activityPicturePreviewWithAlbumBindingInflate = ActivityPicturePreviewWithAlbumBinding.inflate(picturePreviewWithAlbumActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityPicturePreviewWithAlbumBindingInflate, "inflate(...)");
        return activityPicturePreviewWithAlbumBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void galleryLauncher$lambda$3(final PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intrinsics.checkNotNull(activityResult);
            CameraPreviewHelper.FileInfo pictureInfoByIntent = picturePreviewWithAlbumActivity.getPictureInfoByIntent(activityResult);
            String name = pictureInfoByIntent.getName();
            String path = pictureInfoByIntent.getPath();
            if (path == null || name == null) {
                return;
            }
            picturePreviewWithAlbumActivity.showLoadingView();
            picturePreviewWithAlbumActivity.compressImageWithCallback(path, name, new Function1() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PicturePreviewWithAlbumActivity.galleryLauncher$lambda$3$lambda$1(this.f$0, (File) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PicturePreviewWithAlbumActivity.galleryLauncher$lambda$3$lambda$2((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit galleryLauncher$lambda$3$lambda$1(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        picturePreviewWithAlbumActivity.loadPreviewImage(file);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit galleryLauncher$lambda$3$lambda$2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final ActivityPicturePreviewWithAlbumBinding getBinding() {
        return (ActivityPicturePreviewWithAlbumBinding) this.binding.getValue();
    }

    private final void initBottomView() {
        getBinding().manuallyFillWithButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PicturePreviewWithAlbumActivity.initBottomView$lambda$6(this.f$0, view);
            }
        });
        getBinding().reselectButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PicturePreviewWithAlbumActivity.initBottomView$lambda$7(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initBottomView$lambda$6(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        picturePreviewWithAlbumActivity.setResult(-1, new Intent());
        picturePreviewWithAlbumActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initBottomView$lambda$7(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        picturePreviewWithAlbumActivity.openAlbum(picturePreviewWithAlbumActivity.galleryLauncher);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initIntent() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(INTENT_KEY_FILE_PATH);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.filePath = stringExtra;
        String stringExtra2 = intent.getStringExtra(INTENT_KEY_FILE_NAME);
        this.fileName = stringExtra2 != null ? stringExtra2 : "";
        setTransferAllData(intent.getBooleanExtra(INTENT_KEY_TRANSFER_ALL_DATA, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTitleBar() {
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeTitleBarBinding;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeTitleBarBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PicturePreviewWithAlbumActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PicturePreviewWithAlbumActivity.initTitleBar$lambda$10$lambda$9(this.f$0, view);
            }
        });
        includeTitlebarLeftImageCenterTextBinding.titleCenterTextView.setText(getString(R.string.facial_scan_picture_preview_title));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initTitleBar$lambda$10$lambda$9(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        picturePreviewWithAlbumActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void loadPreviewImage(File file) {
        Glide.with(this).load(file).into(getBinding().cardPreviewImage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(PicturePreviewWithAlbumActivity picturePreviewWithAlbumActivity, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        picturePreviewWithAlbumActivity.loadPreviewImage(file);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.BaseScanActivity
    public String getDocumentType() {
        String stringExtra = getIntent().getStringExtra("documentType");
        return stringExtra == null ? "" : stringExtra;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.BaseScanActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(PicturePreviewWithAlbumActivity.class, this, savedInstanceState, 17);
    }

    @Subscribe
    public final void onOcrResponseWithoutRealNameEvent(FacialPassManager.OcrResponseWithoutRealNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.processOcrResponseData(event);
    }
}
