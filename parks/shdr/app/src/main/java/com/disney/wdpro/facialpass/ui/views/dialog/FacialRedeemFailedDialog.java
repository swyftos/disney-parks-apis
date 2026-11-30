package com.disney.wdpro.facialpass.ui.views.dialog;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.databinding.DialogFacialRedeemFailedBinding;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialRedeemFailedDialog;", "Landroidx/fragment/app/DialogFragment;", "title", "", "content", "confirmationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getConfirmationId", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/DialogFacialRedeemFailedBinding;", "onButtonClick", "Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialRedeemFailedDialog$OnButtonClick;", "setOnButtonClickListener", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "initDialogWindow", "dialog", "initListener", "initView", "setUrlSpan", "builder", "Landroid/text/SpannableStringBuilder;", "urlSpan", "Landroid/text/style/URLSpan;", "completeDeepLinkUrl", "deeplinkContent", "OnButtonClick", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialRedeemFailedDialog extends DialogFragment {
    private final String confirmationId;
    private final String content;
    private OnButtonClick onButtonClick;
    private final String title;
    private DialogFacialRedeemFailedBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/dialog/FacialRedeemFailedDialog$OnButtonClick;", "", "onPositiveButtonClick", "", "onNegativeButtonClick", "onHrefClick", "url", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnButtonClick {
        void onHrefClick(String url);

        void onNegativeButtonClick();

        void onPositiveButtonClick();
    }

    public FacialRedeemFailedDialog(String title, String content, String confirmationId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        this.title = title;
        this.content = content;
        this.confirmationId = confirmationId;
    }

    private final String completeDeepLinkUrl(String deeplinkContent) {
        return StringsKt.replace$default(deeplinkContent, "mytickets", "mytickets/" + this.confirmationId, false, 4, (Object) null);
    }

    private final void initDialogWindow(Dialog dialog) {
        int i = dialog.getContext().getResources().getDisplayMetrics().widthPixels;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDipToPx = i - densityUtils.dipToPx(context, 56.0f);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(iDipToPx, -2);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.transparent);
        }
        Window window3 = dialog.getWindow();
        WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
        if (attributes != null) {
            attributes.gravity = 17;
        }
    }

    private final void initListener() {
        Button button;
        Button button2;
        DialogFacialRedeemFailedBinding dialogFacialRedeemFailedBinding = this.viewBinding;
        if (dialogFacialRedeemFailedBinding != null && (button2 = dialogFacialRedeemFailedBinding.positiveButton) != null) {
            ViewExtensionKt.setDebouncedOnClickListener$default(button2, 0L, new Function0() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return FacialRedeemFailedDialog.initListener$lambda$2(this.f$0);
                }
            }, 1, null);
        }
        DialogFacialRedeemFailedBinding dialogFacialRedeemFailedBinding2 = this.viewBinding;
        if (dialogFacialRedeemFailedBinding2 == null || (button = dialogFacialRedeemFailedBinding2.negativeButton) == null) {
            return;
        }
        ViewExtensionKt.setDebouncedOnClickListener$default(button, 0L, new Function0() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return FacialRedeemFailedDialog.initListener$lambda$4(this.f$0);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$2(FacialRedeemFailedDialog facialRedeemFailedDialog) {
        OnButtonClick onButtonClick = facialRedeemFailedDialog.onButtonClick;
        if (onButtonClick != null) {
            onButtonClick.onPositiveButtonClick();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$4(FacialRedeemFailedDialog facialRedeemFailedDialog) {
        OnButtonClick onButtonClick = facialRedeemFailedDialog.onButtonClick;
        if (onButtonClick != null) {
            onButtonClick.onNegativeButtonClick();
        }
        return Unit.INSTANCE;
    }

    private final void initView() {
        TextView textView;
        TextView textView2;
        DialogFacialRedeemFailedBinding dialogFacialRedeemFailedBinding = this.viewBinding;
        if (dialogFacialRedeemFailedBinding != null && (textView2 = dialogFacialRedeemFailedBinding.dialogTitleTextView) != null) {
            textView2.setText(this.title);
        }
        DialogFacialRedeemFailedBinding dialogFacialRedeemFailedBinding2 = this.viewBinding;
        if (dialogFacialRedeemFailedBinding2 == null || (textView = dialogFacialRedeemFailedBinding2.dialogContentTextView) == null) {
            return;
        }
        Spanned spannedFromHtml = Html.fromHtml(completeDeepLinkUrl(this.content), 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        Object[] spans = spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (Object obj : spans) {
            URLSpan uRLSpan = (URLSpan) obj;
            Intrinsics.checkNotNull(uRLSpan);
            setUrlSpan(spannableStringBuilder, uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ViewUtils.getInstance().removeUnderlines(textView, textView.getResources().getColor(com.disney.wdpro.support.R.color.disney_blue));
    }

    private final void setUrlSpan(SpannableStringBuilder builder, final URLSpan urlSpan) {
        int spanStart = builder.getSpanStart(urlSpan);
        int spanEnd = builder.getSpanEnd(urlSpan);
        int spanFlags = builder.getSpanFlags(urlSpan);
        builder.removeSpan(urlSpan);
        builder.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.facialpass.ui.views.dialog.FacialRedeemFailedDialog$setUrlSpan$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                String url = urlSpan.getURL();
                FacialRedeemFailedDialog.OnButtonClick onButtonClick = this.onButtonClick;
                if (onButtonClick != null) {
                    Intrinsics.checkNotNull(url);
                    onButtonClick.onHrefClick(url);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(ContextCompat.getColor(this.getContext(), com.disney.wdpro.support.R.color.disney_blue));
                ds.setUnderlineText(false);
            }
        }, spanStart, spanEnd, spanFlags);
    }

    public final String getConfirmationId() {
        return this.confirmationId;
    }

    public final String getContent() {
        return this.content;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        DialogFacialRedeemFailedBinding dialogFacialRedeemFailedBindingInflate = DialogFacialRedeemFailedBinding.inflate(getLayoutInflater());
        this.viewBinding = dialogFacialRedeemFailedBindingInflate;
        Intrinsics.checkNotNull(dialogFacialRedeemFailedBindingInflate);
        dialog.setContentView(dialogFacialRedeemFailedBindingInflate.getRoot());
        setCancelable(false);
        initDialogWindow(dialog);
        initView();
        initListener();
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    public final void setOnButtonClickListener(OnButtonClick onButtonClick) {
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        this.onButtonClick = onButtonClick;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
