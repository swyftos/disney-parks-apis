package com.disney.wdpro.facialpass.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.CameraPreviewHelper;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.facialpass.compression.DisneyCompressor;
import com.disney.wdpro.facialpass.compression.OnCompressListener;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.OcrRequest;
import com.disney.wdpro.facialpass.service.models.UserProfileRealNameInfo;
import com.disney.wdpro.facialpass.service.models.UserProfileWithoutRealNameData;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.google.gson.Gson;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0011\u0010\u000bJG\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u0012H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\"\u0010\u000bJ\u001d\u0010&\u001a\u00020\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0004¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0004¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0004¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\tH\u0004¢\u0006\u0004\b.\u0010\u0003R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u00109\u001a\u00020\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/BaseScanActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "", "getDocumentType", "()Ljava/lang/String;", "filePath", "fileName", "", "verifyPhotoFromServer", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initLoadingDialog", "compressImage", "Lkotlin/Function1;", "Ljava/io/File;", "onSuccess", "", "onError", "compressImageWithCallback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;", "event", "processOcrResponseData", "(Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;)V", "", "isOcrScanSuccess", "(Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$OcrResponseWithoutRealNameEvent;)Z", "errorTitle", "errorMessage", "processOcrError", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "galleryLauncher", "openAlbum", "(Landroidx/activity/result/ActivityResultLauncher;)V", "Landroidx/activity/result/ActivityResult;", "result", "Lcom/disney/wdpro/facialpass/Utils/CameraPreviewHelper$FileInfo;", "getPictureInfoByIntent", "(Landroidx/activity/result/ActivityResult;)Lcom/disney/wdpro/facialpass/Utils/CameraPreviewHelper$FileInfo;", "showLoadingView", "hideLoadingView", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager;", "facialPassManager", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager;", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "getDialog", "()Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "setDialog", "(Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;)V", "transferAllData", "Z", "getTransferAllData", "()Z", "setTransferAllData", "(Z)V", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseScanActivity extends BaseActivity {
    private static final int IGNORE_PHOTO_SIZE = 100;
    public static final int REQUEST_CODE_SCAN = 10001;
    protected MulanLoadingDialog dialog;
    private FacialPassManager facialPassManager;
    private boolean transferAllData = true;
    private static int photoQuality = 70;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compressImage$lambda$1(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compressImage$lambda$2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    protected final void compressImage(String filePath, String fileName) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        compressImageWithCallback(filePath, fileName, new Function1() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseScanActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseScanActivity.compressImage$lambda$1((File) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseScanActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseScanActivity.compressImage$lambda$2((Throwable) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void compressImageWithCallback(final String filePath, final String fileName, final Function1 onSuccess, final Function1 onError) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        DisneyCompressor.with(this).load(ImageUtils.createFile(filePath, fileName), filePath, fileName).ignoreBySize(100).setImageQuality(photoQuality).setFocusAlpha(false).setCompressListener(new OnCompressListener() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseScanActivity.compressImageWithCallback.1
            /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context, com.disney.wdpro.facialpass.ui.activities.BaseScanActivity] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onError.invoke(e);
                this.hideLoadingView();
                ?? r4 = this;
                String string = r4.getString(R.string.error_occurred);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this.getString(R.string.banner_service_error_right_now);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                r4.processOcrError(string, string2);
            }

            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onStart() {
            }

            @Override // com.disney.wdpro.facialpass.compression.OnCompressListener
            public void onSuccess(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                onSuccess.invoke(file);
                this.verifyPhotoFromServer(filePath, fileName);
            }
        }).compress();
    }

    protected final MulanLoadingDialog getDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        if (mulanLoadingDialog != null) {
            return mulanLoadingDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialog");
        return null;
    }

    public abstract String getDocumentType();

    /* JADX WARN: Multi-variable type inference failed */
    protected final CameraPreviewHelper.FileInfo getPictureInfoByIntent(ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        Uri data2 = data != null ? data.getData() : null;
        return data2 != null ? CameraPreviewHelper.INSTANCE.getFileInfo(data2, this) : new CameraPreviewHelper.FileInfo(null, null);
    }

    protected final boolean getTransferAllData() {
        return this.transferAllData;
    }

    protected final void hideLoadingView() {
        if (getDialog().isShowing()) {
            getDialog().dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void initLoadingDialog() {
        setDialog(new MulanLoadingDialog(this, com.disney.wdpro.support.R.style.MulanLoadingDialog));
        getDialog().setCancelable(true);
        getDialog().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.facialpass.ui.activities.BaseScanActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        });
        LoadingAnimationUtil.INSTANCE.showLoadingPage(getDialog());
        showLoadingView();
    }

    protected final boolean isOcrScanSuccess(FacialPassManager.OcrResponseWithoutRealNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return (!event.isSuccess() || event.getPayload() == null || event.getPayload().getData() == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        this.facialPassManager = ((FacialPassComponentProvider) application).getFacialPassComponent().getFacialPassManager();
    }

    protected final void openAlbum(ActivityResultLauncher galleryLauncher) {
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        galleryLauncher.launch(intent);
    }

    protected final void processOcrError(String errorTitle, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        MulanBanner.from(errorMessage, FacialPassConstants.ERROR_GET_OCR_DATA, this).withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).withTitle(errorTitle).cancelable().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void processOcrResponseData(FacialPassManager.OcrResponseWithoutRealNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideLoadingView();
        if (!isOcrScanSuccess(event)) {
            String string = getString(R.string.scan_error_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.scan_error_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            processOcrError(string, string2);
            return;
        }
        UserProfileWithoutRealNameData data = event.getPayload().getData();
        String json = new Gson().toJson(new UserProfileRealNameInfo(data != null ? data.getInfo() : null, null, 0, 6, null));
        Intent intent = new Intent();
        intent.putExtra("documentType", json);
        setResult(-1, intent);
        finish();
    }

    protected final void setDialog(MulanLoadingDialog mulanLoadingDialog) {
        Intrinsics.checkNotNullParameter(mulanLoadingDialog, "<set-?>");
        this.dialog = mulanLoadingDialog;
    }

    protected final void setTransferAllData(boolean z) {
        this.transferAllData = z;
    }

    protected final void showLoadingView() {
        if (getDialog().isShowing()) {
            return;
        }
        getDialog().show();
    }

    protected final void verifyPhotoFromServer(String filePath, String fileName) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        OcrRequest ocrRequest = new OcrRequest(getDocumentType(), ImageUtils.getPhotoFileBytes(filePath, fileName), this.transferAllData);
        FacialPassManager facialPassManager = this.facialPassManager;
        if (facialPassManager != null) {
            facialPassManager.getUserProfileFromOcrWithoutRealName(ocrRequest);
        }
    }
}
