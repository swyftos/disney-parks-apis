package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.FileProvider;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.databinding.ActivityDisneyLoadPdfLayoutBinding;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.models.LoadPdfModel;
import com.disney.wdpro.support.models.LoadPdfType;
import com.disney.wdpro.support.util.NetworkStateUtils;
import com.disney.wdpro.support.util.PdfDownloader;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.fort.andjni.JniLib0;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.File;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\fH\u0002J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0019\u001a\b\u0018\u00010\u001aR\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001c\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010!\u001a\u00020\f2\n\u0010\"\u001a\u00060\u001aR\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\fH\u0002J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0%2\u0006\u0010&\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/activities/DisneyLoadPdfActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "bindingView", "Lcom/disney/wdpro/support/databinding/ActivityDisneyLoadPdfLayoutBinding;", "mulanLoadingDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "defaultPdfFileName", "", "pdfTitle", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initLoadingDialog", "showDialog", "dismissDialog", "loadPDF", "sharePdfFile", "pdfFile", "Ljava/io/File;", "getPdfFileUri", "Landroid/net/Uri;", "getConfigurator", "Lcom/github/barteksc/pdfviewer/PDFView$Configurator;", "Lcom/github/barteksc/pdfviewer/PDFView;", "loadPdfModel", "Lcom/disney/wdpro/support/models/LoadPdfModel;", "loadNetworkPdfLinkUrl", "pdfUrl", "fileTag", "showPdfView", "configurator", "showLoadFailBanner", "extractPdfAndTitle", "Lkotlin/Pair;", "encodedUrl", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DisneyLoadPdfActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LOAD_PDF_MODEL_KEY = "load_pdf_model_key";
    private ActivityDisneyLoadPdfLayoutBinding bindingView;
    private MulanLoadingDialog mulanLoadingDialog;
    private String defaultPdfFileName = "pdf_file.pdf";
    private String pdfTitle = "";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/activities/DisneyLoadPdfActivity$Companion;", "", "<init>", "()V", "LOAD_PDF_MODEL_KEY", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pdfModel", "Lcom/disney/wdpro/support/models/LoadPdfModel;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, LoadPdfModel pdfModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pdfModel, "pdfModel");
            Intent intent = new Intent(context, (Class<?>) DisneyLoadPdfActivity.class);
            intent.putExtra("load_pdf_model_key", pdfModel);
            return intent;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadPdfType.values().length];
            try {
                iArr[LoadPdfType.linkUrl.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadPdfType.Asset.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadPdfType.File.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoadPdfType.Uri.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoadPdfType.Bytes.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LoadPdfType.Stream.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LoadPdfType.Source.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.mulanLoadingDialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.mulanLoadingDialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    private final Pair extractPdfAndTitle(String encodedUrl) throws UnsupportedEncodingException {
        String strSubstring;
        String strSubstring2;
        String strDecode = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNull(strDecode);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strDecode, '?', 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strDecode, '=', iIndexOf$default + 1, false, 4, (Object) null);
        if (iIndexOf$default != -1) {
            strSubstring = strDecode.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = strDecode;
        }
        if (iIndexOf$default2 != -1) {
            strSubstring2 = strDecode.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        } else {
            strSubstring2 = "";
        }
        return new Pair(strSubstring, strSubstring2);
    }

    private final PDFView.Configurator getConfigurator(LoadPdfModel loadPdfModel) throws UnsupportedEncodingException {
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding = null;
        LoadPdfType loadPdfType = loadPdfModel != null ? loadPdfModel.getLoadPdfType() : null;
        switch (loadPdfType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[loadPdfType.ordinal()]) {
            case 1:
                String pdfStr = loadPdfModel.getPdfStr();
                Intrinsics.checkNotNull(pdfStr);
                Pair pairExtractPdfAndTitle = extractPdfAndTitle(pdfStr);
                String str = (String) pairExtractPdfAndTitle.component1();
                String str2 = (String) pairExtractPdfAndTitle.component2();
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding2 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    activityDisneyLoadPdfLayoutBinding2 = null;
                }
                activityDisneyLoadPdfLayoutBinding2.shareIv.setVisibility(0);
                if (TextUtils.isEmpty(str2)) {
                    ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding3 = this.bindingView;
                    if (activityDisneyLoadPdfLayoutBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                        activityDisneyLoadPdfLayoutBinding3 = null;
                    }
                    activityDisneyLoadPdfLayoutBinding3.titleTv.setVisibility(8);
                } else {
                    ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding4 = this.bindingView;
                    if (activityDisneyLoadPdfLayoutBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                        activityDisneyLoadPdfLayoutBinding4 = null;
                    }
                    activityDisneyLoadPdfLayoutBinding4.titleTv.setText(str2);
                    this.pdfTitle = str2;
                    ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding5 = this.bindingView;
                    if (activityDisneyLoadPdfLayoutBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                        activityDisneyLoadPdfLayoutBinding5 = null;
                    }
                    activityDisneyLoadPdfLayoutBinding5.titleTv.setVisibility(0);
                }
                loadNetworkPdfLinkUrl(str, loadPdfModel.getPdfFileTag());
                return null;
            case 2:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding6 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding6;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromAsset(loadPdfModel.getPdfStr());
            case 3:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding7 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding7;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromFile(loadPdfModel.getPdfFile());
            case 4:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding8 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding8;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromUri(loadPdfModel.getPdfUri());
            case 5:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding9 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding9;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromBytes(loadPdfModel.getPdfBytes());
            case 6:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding10 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding10;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromStream(loadPdfModel.getPdfStream());
            case 7:
                ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding11 = this.bindingView;
                if (activityDisneyLoadPdfLayoutBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding11;
                }
                return activityDisneyLoadPdfLayoutBinding.pdfView.fromSource(loadPdfModel.getPdfDocSource());
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Uri getPdfFileUri(File pdfFile) {
        Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".v2.fileprovider", pdfFile);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
        this.mulanLoadingDialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.mulanLoadingDialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.mulanLoadingDialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
        } else {
            mulanLoadingDialog3 = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
    }

    private final void initView() {
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding = this.bindingView;
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding2 = null;
        if (activityDisneyLoadPdfLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            activityDisneyLoadPdfLayoutBinding = null;
        }
        activityDisneyLoadPdfLayoutBinding.backIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DisneyLoadPdfActivity.initView$lambda$0(this.f$0, view);
            }
        });
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding3 = this.bindingView;
        if (activityDisneyLoadPdfLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            activityDisneyLoadPdfLayoutBinding3 = null;
        }
        activityDisneyLoadPdfLayoutBinding3.shareIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DisneyLoadPdfActivity.initView$lambda$1(this.f$0, view);
            }
        });
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding4 = this.bindingView;
        if (activityDisneyLoadPdfLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            activityDisneyLoadPdfLayoutBinding2 = activityDisneyLoadPdfLayoutBinding4;
        }
        activityDisneyLoadPdfLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return DisneyLoadPdfActivity.initView$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(DisneyLoadPdfActivity disneyLoadPdfActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        disneyLoadPdfActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$1(DisneyLoadPdfActivity disneyLoadPdfActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        disneyLoadPdfActivity.sharePdfFile(PdfDownloader.INSTANCE.buildPdfFile(disneyLoadPdfActivity, disneyLoadPdfActivity.defaultPdfFileName));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(DisneyLoadPdfActivity disneyLoadPdfActivity) throws UnsupportedEncodingException {
        disneyLoadPdfActivity.loadPDF();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadNetworkPdfLinkUrl(String pdfUrl, String fileTag) {
        String strBuildPdfFileName;
        if (!NetworkStateUtils.INSTANCE.checkNetworkAvailable(this)) {
            showLoadFailBanner();
            return;
        }
        if (fileTag != null && fileTag.length() != 0) {
            strBuildPdfFileName = PdfDownloader.INSTANCE.buildPdfFileName(fileTag);
        } else if (this.pdfTitle.length() > 0) {
            strBuildPdfFileName = this.pdfTitle + ".pdf";
        } else {
            strBuildPdfFileName = this.defaultPdfFileName;
        }
        this.defaultPdfFileName = strBuildPdfFileName;
        PdfDownloader pdfDownloader = PdfDownloader.INSTANCE;
        pdfDownloader.downloadPdf(pdfUrl, pdfDownloader.buildPdfFile(this, strBuildPdfFileName), new Function1() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyLoadPdfActivity.loadNetworkPdfLinkUrl$lambda$6(this.f$0, (File) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyLoadPdfActivity.loadNetworkPdfLinkUrl$lambda$7(this.f$0, (Exception) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadNetworkPdfLinkUrl$lambda$6(DisneyLoadPdfActivity disneyLoadPdfActivity, File pdfFile) {
        Intrinsics.checkNotNullParameter(pdfFile, "pdfFile");
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding = disneyLoadPdfActivity.bindingView;
        if (activityDisneyLoadPdfLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            activityDisneyLoadPdfLayoutBinding = null;
        }
        PDFView.Configurator configuratorFromFile = activityDisneyLoadPdfLayoutBinding.pdfView.fromFile(pdfFile);
        Intrinsics.checkNotNullExpressionValue(configuratorFromFile, "fromFile(...)");
        disneyLoadPdfActivity.showPdfView(configuratorFromFile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadNetworkPdfLinkUrl$lambda$7(DisneyLoadPdfActivity disneyLoadPdfActivity, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        disneyLoadPdfActivity.showLoadFailBanner();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadPDF() throws UnsupportedEncodingException {
        showDialog();
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding = this.bindingView;
        if (activityDisneyLoadPdfLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            activityDisneyLoadPdfLayoutBinding = null;
        }
        activityDisneyLoadPdfLayoutBinding.loadFailedLayout.setVisibility(8);
        Serializable serializableExtra = getIntent().getSerializableExtra("load_pdf_model_key");
        PDFView.Configurator configurator = getConfigurator(serializableExtra instanceof LoadPdfModel ? (LoadPdfModel) serializableExtra : null);
        if (configurator != null) {
            showPdfView(configurator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sharePdfFile(File pdfFile) {
        try {
            Uri pdfFileUri = getPdfFileUri(pdfFile);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", pdfFileUri);
            intent.setType("application/pdf");
            intent.addFlags(1);
            Intent intentCreateChooser = Intent.createChooser(intent, "share PDF file");
            List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intentCreateChooser, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                grantUriPermission(it.next().activityInfo.packageName, pdfFileUri, 1);
            }
            startActivity(intentCreateChooser);
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.mulanLoadingDialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanLoadingDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showLoadFailBanner() {
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                DisneyLoadPdfActivity.showLoadFailBanner$lambda$10(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoadFailBanner$lambda$10(DisneyLoadPdfActivity disneyLoadPdfActivity) {
        MulanLoadingDialog mulanLoadingDialog = disneyLoadPdfActivity.mulanLoadingDialog;
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        mulanLoadingDialog.dismiss();
        ActivityDisneyLoadPdfLayoutBinding activityDisneyLoadPdfLayoutBinding2 = disneyLoadPdfActivity.bindingView;
        if (activityDisneyLoadPdfLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            activityDisneyLoadPdfLayoutBinding = activityDisneyLoadPdfLayoutBinding2;
        }
        activityDisneyLoadPdfLayoutBinding.loadFailedLayout.setVisibility(0);
    }

    private final void showPdfView(PDFView.Configurator configurator) {
        configurator.defaultPage(0).enableAnnotationRendering(true).onLoad(new OnLoadCompleteListener() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda6
            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void loadComplete(int i) {
                DisneyLoadPdfActivity.showPdfView$lambda$8(this.f$0, i);
            }
        }).onError(new OnErrorListener() { // from class: com.disney.wdpro.support.activities.DisneyLoadPdfActivity$$ExternalSyntheticLambda7
            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void onError(Throwable th) {
                this.f$0.showLoadFailBanner();
            }
        }).load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPdfView$lambda$8(DisneyLoadPdfActivity disneyLoadPdfActivity, int i) {
        MulanLoadingDialog mulanLoadingDialog = disneyLoadPdfActivity.mulanLoadingDialog;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        mulanLoadingDialog.dismiss();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(DisneyLoadPdfActivity.class, this, savedInstanceState, 53);
    }
}
