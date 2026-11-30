package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.models.LoadPdfModel;
import com.disney.wdpro.support.models.LoadPdfType;
import com.disney.wdpro.support.util.PdfDownloader;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.File;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u0018\u0010\u0015\u001a\b\u0018\u00010\u0016R\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0002J\u0014\u0010\u001c\u001a\u00020\u000f2\n\u0010\u001d\u001a\u00060\u0016R\u00020\u000bH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/activities/LoadPdfActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "backIcon", "Landroid/widget/ImageView;", "backView", "Landroid/view/View;", "mulanLoadingDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "pdfView", "Lcom/github/barteksc/pdfviewer/PDFView;", "defaultPdfFileName", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initLoadingDialog", "loadPDF", "getConfigurator", "Lcom/github/barteksc/pdfviewer/PDFView$Configurator;", "loadPdfModel", "Lcom/disney/wdpro/support/models/LoadPdfModel;", "loadNetworkPdfLinkUrl", "pdfUrl", "fileTag", "showPdfView", "configurator", "showLoadFailBanner", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadPdfActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LOAD_PDF_MODEL_KEY = "load_pdf_model_key";
    private ImageView backIcon;
    private View backView;
    private String defaultPdfFileName = "pdf_file.pdf";
    private MulanLoadingDialog mulanLoadingDialog;
    private PDFView pdfView;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/activities/LoadPdfActivity$Companion;", "", "<init>", "()V", "LOAD_PDF_MODEL_KEY", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pdfModel", "Lcom/disney/wdpro/support/models/LoadPdfModel;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, LoadPdfModel pdfModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pdfModel, "pdfModel");
            Intent intent = new Intent(context, (Class<?>) LoadPdfActivity.class);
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

    private final PDFView.Configurator getConfigurator(LoadPdfModel loadPdfModel) {
        PDFView pDFView = null;
        LoadPdfType loadPdfType = loadPdfModel != null ? loadPdfModel.getLoadPdfType() : null;
        switch (loadPdfType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[loadPdfType.ordinal()]) {
            case 1:
                loadNetworkPdfLinkUrl(loadPdfModel.getPdfStr(), loadPdfModel.getPdfFileTag());
                return null;
            case 2:
                PDFView pDFView2 = this.pdfView;
                if (pDFView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView2;
                }
                return pDFView.fromAsset(loadPdfModel.getPdfStr());
            case 3:
                PDFView pDFView3 = this.pdfView;
                if (pDFView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView3;
                }
                return pDFView.fromFile(loadPdfModel.getPdfFile());
            case 4:
                PDFView pDFView4 = this.pdfView;
                if (pDFView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView4;
                }
                return pDFView.fromUri(loadPdfModel.getPdfUri());
            case 5:
                PDFView pDFView5 = this.pdfView;
                if (pDFView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView5;
                }
                return pDFView.fromBytes(loadPdfModel.getPdfBytes());
            case 6:
                PDFView pDFView6 = this.pdfView;
                if (pDFView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView6;
                }
                return pDFView.fromStream(loadPdfModel.getPdfStream());
            case 7:
                PDFView pDFView7 = this.pdfView;
                if (pDFView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfView");
                } else {
                    pDFView = pDFView7;
                }
                return pDFView.fromSource(loadPdfModel.getPdfDocSource());
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
        this.mulanLoadingDialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.mulanLoadingDialog;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.show();
    }

    private final void initView() {
        this.pdfView = (PDFView) findViewById(R.id.pdfView);
        this.backView = findViewById(R.id.backView);
        this.backIcon = (ImageView) findViewById(R.id.backIcon);
        View view = this.backView;
        ImageView imageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backView");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoadPdfActivity.initView$lambda$0(this.f$0, view2);
            }
        });
        ImageView imageView2 = this.backIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoadPdfActivity.initView$lambda$1(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(LoadPdfActivity loadPdfActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        loadPdfActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$1(LoadPdfActivity loadPdfActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        loadPdfActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadNetworkPdfLinkUrl(String pdfUrl, String fileTag) {
        String strBuildPdfFileName;
        if (TextUtils.isEmpty(fileTag)) {
            strBuildPdfFileName = this.defaultPdfFileName;
        } else {
            PdfDownloader pdfDownloader = PdfDownloader.INSTANCE;
            Intrinsics.checkNotNull(fileTag);
            strBuildPdfFileName = pdfDownloader.buildPdfFileName(fileTag);
        }
        PdfDownloader pdfDownloader2 = PdfDownloader.INSTANCE;
        pdfDownloader2.downloadPdf(pdfUrl, pdfDownloader2.buildPdfFile(this, strBuildPdfFileName), new Function1() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadPdfActivity.loadNetworkPdfLinkUrl$lambda$3(this.f$0, (File) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadPdfActivity.loadNetworkPdfLinkUrl$lambda$4(this.f$0, (Exception) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadNetworkPdfLinkUrl$lambda$3(LoadPdfActivity loadPdfActivity, File pdfFile) {
        Intrinsics.checkNotNullParameter(pdfFile, "pdfFile");
        PDFView pDFView = loadPdfActivity.pdfView;
        if (pDFView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pdfView");
            pDFView = null;
        }
        PDFView.Configurator configuratorFromFile = pDFView.fromFile(pdfFile);
        Intrinsics.checkNotNullExpressionValue(configuratorFromFile, "fromFile(...)");
        loadPdfActivity.showPdfView(configuratorFromFile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadNetworkPdfLinkUrl$lambda$4(LoadPdfActivity loadPdfActivity, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MulanLoadingDialog mulanLoadingDialog = loadPdfActivity.mulanLoadingDialog;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        mulanLoadingDialog.dismiss();
        loadPdfActivity.showLoadFailBanner();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadPDF() {
        Serializable serializableExtra = getIntent().getSerializableExtra("load_pdf_model_key");
        PDFView.Configurator configurator = getConfigurator(serializableExtra instanceof LoadPdfModel ? (LoadPdfModel) serializableExtra : null);
        if (configurator != null) {
            showPdfView(configurator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLoadFailBanner() {
        MulanBanner.showBannerWithAutoClose(getString(R.string.network_error_message), this, 3000).setBannerType(MulanBanner.BannerType.NONE_ICON).show();
    }

    private final void showPdfView(PDFView.Configurator configurator) {
        configurator.defaultPage(0).enableAnnotationRendering(true).onLoad(new OnLoadCompleteListener() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda0
            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void loadComplete(int i) {
                LoadPdfActivity.showPdfView$lambda$5(this.f$0, i);
            }
        }).onError(new OnErrorListener() { // from class: com.disney.wdpro.support.activities.LoadPdfActivity$$ExternalSyntheticLambda1
            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void onError(Throwable th) {
                LoadPdfActivity.showPdfView$lambda$6(this.f$0, th);
            }
        }).load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPdfView$lambda$5(LoadPdfActivity loadPdfActivity, int i) {
        MulanLoadingDialog mulanLoadingDialog = loadPdfActivity.mulanLoadingDialog;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        mulanLoadingDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPdfView$lambda$6(LoadPdfActivity loadPdfActivity, Throwable th) {
        MulanLoadingDialog mulanLoadingDialog = loadPdfActivity.mulanLoadingDialog;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanLoadingDialog");
            mulanLoadingDialog = null;
        }
        mulanLoadingDialog.dismiss();
        loadPdfActivity.showLoadFailBanner();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_load_layout);
        initView();
        initLoadingDialog();
        loadPDF();
    }
}
