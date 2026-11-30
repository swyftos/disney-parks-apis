package com.disney.wdpro.eservices_ui.resort.pdf;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.base.ViewModelBaseActivity;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.databinding.ActivityPdfRenderBinding;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.ui.pdfview.PdfViewerAttacher;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.views.GlueTextView;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0019\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0014¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0014¢\u0006\u0004\b.\u0010\u0004R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfRenderActivity;", "Lcom/disney/wdpro/eservices_ui/commons/base/ViewModelBaseActivity;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "state", "handleState", "(Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;)V", "", "enabledPreviousButton", "enabledNextButton", "hideOrShowButtons", "(ZZ)V", "showErrorPage", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;", MMEConstants.CUSTOM_INFO_LOG, "handleEvents", "(Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;)V", "showLoader", "hideLoader", "Landroid/graphics/Bitmap;", "pdf", "showPdf", "(Landroid/graphics/Bitmap;)V", "hideButtons", "showButtons", "disablePreviousButton", "enablePreviousButton", "disableNextButton", "enableNextButton", "showError", "hideError", "hideImage", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel;", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityPdfRenderBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityPdfRenderBinding;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PdfRenderActivity extends ViewModelBaseActivity<PdfMapViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_PDF_URL = "extra_pdf_url";

    @Nullable
    private ActivityPdfRenderBinding binding;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfRenderActivity$Companion;", "", "<init>", "()V", "EXTRA_PDF_URL", "", "createIntentToOpenPDF", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentToOpenPDF(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) PdfRenderActivity.class);
            intent.putExtra(PdfRenderActivity.EXTRA_PDF_URL, DeepLinkUriParserUtils.getPdfUrlFromUri(uri));
            return intent;
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ PdfMapViewModel access$getViewModel(PdfRenderActivity pdfRenderActivity) {
        return (PdfMapViewModel) pdfRenderActivity.getViewModel();
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentToOpenPDF(@NotNull Context context, @NotNull Uri uri) {
        return INSTANCE.createIntentToOpenPDF(context, uri);
    }

    private final void disableNextButton() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (glueTextView = activityPdfRenderBinding.nextPageButton) == null) {
            return;
        }
        glueTextView.setEnabled(false);
    }

    private final void disablePreviousButton() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (glueTextView = activityPdfRenderBinding.backPageButton) == null) {
            return;
        }
        glueTextView.setEnabled(false);
    }

    private final void enableNextButton() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (glueTextView = activityPdfRenderBinding.nextPageButton) == null) {
            return;
        }
        glueTextView.setEnabled(true);
    }

    private final void enablePreviousButton() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (glueTextView = activityPdfRenderBinding.backPageButton) == null) {
            return;
        }
        glueTextView.setEnabled(true);
    }

    private final void handleEvents(PdfMapViewModel.Events event) {
        if (event instanceof PdfMapViewModel.Events.OnPreviousPageButtonPressed) {
            disablePreviousButton();
        } else if (event instanceof PdfMapViewModel.Events.OnNextPageButtonPressed) {
            disableNextButton();
        }
    }

    private final void handleState(PdfMapViewModel.State state) {
        if (state instanceof PdfMapViewModel.State.Loading) {
            hideImage();
            hideError();
            showLoader();
            return;
        }
        if (state instanceof PdfMapViewModel.State.Error) {
            showErrorPage();
            return;
        }
        if (!(state instanceof PdfMapViewModel.State.PreparedPDF)) {
            if (state instanceof PdfMapViewModel.State.ShowPDF) {
                hideLoader();
                PdfMapViewModel.State.ShowPDF showPDF = (PdfMapViewModel.State.ShowPDF) state;
                hideOrShowButtons(showPDF.getEnabledPreviousButton(), showPDF.getEnabledNextButton());
                showPdf(showPDF.getRenderedPage());
                return;
            }
            return;
        }
        int pageCount = ((PdfMapViewModel.State.PreparedPDF) state).getPageCount();
        if (pageCount == 0) {
            showErrorPage();
        } else if (pageCount != 1) {
            showButtons();
        } else {
            hideButtons();
        }
    }

    private final void hideButtons() {
        GlueTextView glueTextView;
        GlueTextView glueTextView2;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding != null && (glueTextView2 = activityPdfRenderBinding.backPageButton) != null) {
            glueTextView2.setVisibility(8);
        }
        ActivityPdfRenderBinding activityPdfRenderBinding2 = this.binding;
        if (activityPdfRenderBinding2 == null || (glueTextView = activityPdfRenderBinding2.nextPageButton) == null) {
            return;
        }
        glueTextView.setVisibility(8);
    }

    private final void hideError() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (glueTextView = activityPdfRenderBinding.pdfErrorText) == null) {
            return;
        }
        glueTextView.setVisibility(8);
    }

    private final void hideImage() {
        ImageView imageView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (imageView = activityPdfRenderBinding.pdfView) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    private final void hideLoader() {
        VistaRadialLoader vistaRadialLoader;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (vistaRadialLoader = activityPdfRenderBinding.pdfLoader) == null) {
            return;
        }
        vistaRadialLoader.stop();
        vistaRadialLoader.setVisibility(8);
    }

    private final void hideOrShowButtons(boolean enabledPreviousButton, boolean enabledNextButton) {
        if (enabledPreviousButton) {
            enablePreviousButton();
        } else {
            disablePreviousButton();
        }
        if (enabledNextButton) {
            enableNextButton();
        } else {
            disableNextButton();
        }
    }

    private final void loadObservers() {
        ((PdfMapViewModel) getViewModel()).getPdfMapStatesLiveData().removeObservers(this);
        ((PdfMapViewModel) getViewModel()).getPdfMapStatesLiveData().observe(this, new PdfRenderActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.pdf.c
            public final Object invoke(Object obj) {
                return PdfRenderActivity.loadObservers$lambda$0(this.a, (PdfMapViewModel.State) obj);
            }
        }));
        ((PdfMapViewModel) getViewModel()).getPdfMapEventsLiveData().removeObservers(this);
        ((PdfMapViewModel) getViewModel()).getPdfMapEventsLiveData().observe(this, new PdfRenderActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.pdf.d
            public final Object invoke(Object obj) {
                return PdfRenderActivity.loadObservers$lambda$1(this.a, (PdfMapViewModel.Events) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(PdfRenderActivity pdfRenderActivity, PdfMapViewModel.State state) {
        pdfRenderActivity.handleState(state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(PdfRenderActivity pdfRenderActivity, PdfMapViewModel.Events events) {
        pdfRenderActivity.handleEvents(events);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$0(PdfRenderActivity pdfRenderActivity, View view) {
        ((PdfMapViewModel) pdfRenderActivity.getViewModel()).onPreviousPageButtonPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$0(PdfRenderActivity pdfRenderActivity, View view) {
        ((PdfMapViewModel) pdfRenderActivity.getViewModel()).onNextPageButtonPressed();
    }

    private final void showButtons() {
        GlueTextView glueTextView;
        GlueTextView glueTextView2;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding != null && (glueTextView2 = activityPdfRenderBinding.backPageButton) != null) {
            glueTextView2.setVisibility(0);
        }
        ActivityPdfRenderBinding activityPdfRenderBinding2 = this.binding;
        if (activityPdfRenderBinding2 == null || (glueTextView = activityPdfRenderBinding2.nextPageButton) == null) {
            return;
        }
        glueTextView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showError() {
        GlueTextView glueTextView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding != null && (glueTextView = activityPdfRenderBinding.pdfErrorText) != null) {
            glueTextView.setVisibility(0);
        }
        new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_message)), PdfRenderActivity.class.getSimpleName(), this).B().g().c(new p.d() { // from class: com.disney.wdpro.eservices_ui.resort.pdf.PdfRenderActivity.showError.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                PdfRenderActivity.access$getViewModel(PdfRenderActivity.this).onRetryButtonPressed();
            }
        }).C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_with_retry_title))).w(Banner.a.ERROR).y();
    }

    private final void showErrorPage() {
        hideLoader();
        hideButtons();
        hideImage();
        showError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLoader() {
        VistaRadialLoader vistaRadialLoader;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (vistaRadialLoader = activityPdfRenderBinding.pdfLoader) == null) {
            return;
        }
        vistaRadialLoader.i(new g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortPdfRenderScreen", PdfRenderActivity.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        vistaRadialLoader.setVisibility(0);
        vistaRadialLoader.u();
    }

    private final void showPdf(Bitmap pdf) {
        ImageView imageView;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding == null || (imageView = activityPdfRenderBinding.pdfView) == null) {
            return;
        }
        imageView.setImageBitmap(pdf);
        imageView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectThis() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        GlueTextView glueTextView;
        ImageView imageView;
        GlueTextView glueTextView2;
        super.onCreate(savedInstanceState);
        ActivityPdfRenderBinding activityPdfRenderBindingInflate = ActivityPdfRenderBinding.inflate(getLayoutInflater());
        this.binding = activityPdfRenderBindingInflate;
        setContentView(activityPdfRenderBindingInflate != null ? activityPdfRenderBindingInflate.getRoot() : null);
        loadObservers();
        ((PdfMapViewModel) getViewModel()).setViewAndUrl(getIntent().getStringExtra(EXTRA_PDF_URL));
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding != null && (glueTextView2 = activityPdfRenderBinding.backPageButton) != null) {
            glueTextView2.setText(ConversionUtilsKt.iconToHex(GlueTextUtilKt.asEServicesGlueText(getString(R.string.previous_page_icon))));
            glueTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.pdf.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PdfRenderActivity.onCreate$lambda$0$0(this.a, view);
                }
            });
        }
        ActivityPdfRenderBinding activityPdfRenderBinding2 = this.binding;
        if (activityPdfRenderBinding2 != null && (imageView = activityPdfRenderBinding2.pdfView) != null) {
            new PdfViewerAttacher(imageView);
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
        ActivityPdfRenderBinding activityPdfRenderBinding3 = this.binding;
        if (activityPdfRenderBinding3 == null || (glueTextView = activityPdfRenderBinding3.nextPageButton) == null) {
            return;
        }
        glueTextView.setText(ConversionUtilsKt.iconToHex(GlueTextUtilKt.asEServicesGlueText(getString(R.string.next_page_icon))));
        glueTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.pdf.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfRenderActivity.onCreate$lambda$2$0(this.a, view);
            }
        });
    }

    protected void onDestroy() {
        VistaRadialLoader vistaRadialLoader;
        ActivityPdfRenderBinding activityPdfRenderBinding = this.binding;
        if (activityPdfRenderBinding != null && (vistaRadialLoader = activityPdfRenderBinding.pdfLoader) != null) {
            vistaRadialLoader.stop();
        }
        ((PdfMapViewModel) getViewModel()).onDestroyed();
        this.binding = null;
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        PdfMapViewModel pdfMapViewModel = (PdfMapViewModel) getViewModel();
        File filesDir = getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        pdfMapViewModel.onResumed(filesDir);
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public PdfMapViewModel m349getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (PdfMapViewModel) v1.f(this, factory).a(PdfMapViewModel.class);
    }
}
