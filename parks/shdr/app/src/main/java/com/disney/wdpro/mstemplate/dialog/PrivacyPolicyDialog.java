package com.disney.wdpro.mstemplate.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.databinding.DialogBaseNoticeBinding;
import com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.support.acp.ACPUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u00020\u0001:\u0002&%B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "", "themeResId", "dialogType", "Lcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog$OnPrivacyClickListener;", "listener", "<init>", "(Landroid/content/Context;IILcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog$OnPrivacyClickListener;)V", "", "initData", "()V", "setPrivacyPolicy", "initViews", "initViewsListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "I", "Lcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog$OnPrivacyClickListener;", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "Lcom/disney/wdpro/mstemplate/databinding/DialogBaseNoticeBinding;", "binding$delegate", "Lkotlin/Lazy;", "getBinding", "()Lcom/disney/wdpro/mstemplate/databinding/DialogBaseNoticeBinding;", "binding", "Companion", "OnPrivacyClickListener", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacyPolicyDialog extends Dialog {

    @Inject
    public ACPUtils acpUtils;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding;
    private final Context context;
    private final int dialogType;
    private final OnPrivacyClickListener listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog$OnPrivacyClickListener;", "", "onButtonClick", "", "isAgree", "", "pageJumpToWeb", "clickTextContent", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnPrivacyClickListener {
        void onButtonClick(boolean isAgree);

        void pageJumpToWeb(String clickTextContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPolicyDialog(Context context, int i, int i2, OnPrivacyClickListener listener) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.dialogType = i2;
        this.listener = listener;
        this.binding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return PrivacyPolicyDialog.binding_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ PrivacyPolicyDialog(Context context, int i, int i2, OnPrivacyClickListener onPrivacyClickListener, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.style.dialog : i, (i3 & 4) != 0 ? 0 : i2, onPrivacyClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogBaseNoticeBinding binding_delegate$lambda$0(PrivacyPolicyDialog privacyPolicyDialog) {
        DialogBaseNoticeBinding dialogBaseNoticeBindingInflate = DialogBaseNoticeBinding.inflate(privacyPolicyDialog.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dialogBaseNoticeBindingInflate, "inflate(...)");
        return dialogBaseNoticeBindingInflate;
    }

    private final DialogBaseNoticeBinding getBinding() {
        return (DialogBaseNoticeBinding) this.binding.getValue();
    }

    private final void initData() {
        int i = this.dialogType;
        if (i == 0) {
            setPrivacyPolicy();
            return;
        }
        if (i == 1) {
            getBinding().dialogMessage.setText(this.context.getString(R.string.dialog_message_setting_permission));
            getBinding().dialogTitle.setText(this.context.getString(R.string.dialog_permission_request_title));
            getBinding().dialogPermissionContinueEditing.setText(this.context.getString(R.string.dialog_start_permission));
            getBinding().dialogPermissionExit.setText(this.context.getString(R.string.dialog_cancel));
            return;
        }
        if (i != 2) {
            return;
        }
        getBinding().dialogMessage.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCancelPopupText());
        getBinding().dialogMessage.setAlpha(0.81f);
        getBinding().dialogTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCancelPopupTilte());
        getBinding().dialogPermissionExit.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCancelPopupExitButtonText());
        getBinding().dialogPermissionContinueEditing.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCancelPopupContinueButtonText());
    }

    private final void initViews() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        getBinding().dialogMessageScrollview.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyPolicyDialog.initViews$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$2(PrivacyPolicyDialog privacyPolicyDialog) {
        ViewGroup.LayoutParams layoutParams = privacyPolicyDialog.getBinding().dialogMessageScrollview.getLayoutParams();
        int measuredHeight = privacyPolicyDialog.getBinding().dialogMessageScrollview.getMeasuredHeight();
        float fScreenHeight = (((int) (ExtendedKt.screenHeight(privacyPolicyDialog.context) * 0.8f)) - privacyPolicyDialog.context.getResources().getDimension(R.dimen.dimen_46dp)) - privacyPolicyDialog.context.getResources().getDimension(R.dimen.dimen_67dp);
        if (measuredHeight > fScreenHeight) {
            layoutParams.height = (int) fScreenHeight;
            privacyPolicyDialog.getBinding().dialogMessageScrollview.setLayoutParams(layoutParams);
        }
    }

    private final void initViewsListener() {
        ExtendedKt.clickWithTrigger$default(getBinding().dialogPermissionExit, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrivacyPolicyDialog.initViewsListener$lambda$3(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getBinding().dialogPermissionContinueEditing, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrivacyPolicyDialog.initViewsListener$lambda$4(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewsListener$lambda$3(PrivacyPolicyDialog privacyPolicyDialog, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        privacyPolicyDialog.listener.onButtonClick(false);
        privacyPolicyDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewsListener$lambda$4(PrivacyPolicyDialog privacyPolicyDialog, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        privacyPolicyDialog.listener.onButtonClick(true);
        privacyPolicyDialog.dismiss();
        return Unit.INSTANCE;
    }

    private final void setPrivacyPolicy() {
        String string = this.context.getString(R.string.dialog_permission_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        Matcher matcher = Pattern.compile("《.*?》").matcher(string);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            final String strGroup = matcher.group();
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog$setPrivacyPolicy$clickableSpan$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    NBSActionInstrumentation.onClickEventEnter(widget);
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    PrivacyPolicyDialog.OnPrivacyClickListener onPrivacyClickListener = this.this$0.listener;
                    String str = strGroup;
                    Intrinsics.checkNotNull(str);
                    onPrivacyClickListener.pageJumpToWeb(str);
                    SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setUnderlineText(false);
                }
            }, iStart, iEnd, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.context, R.color.color_0064F0)), iStart, iEnd, 33);
        }
        getBinding().dialogMessage.setMovementMethod(LinkMovementMethod.getInstance());
        getBinding().dialogMessage.setText(spannableStringBuilder);
        getBinding().dialogMessage.setHighlightColor(this.context.getResources().getColor(R.color.colorTranslucent, null));
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider");
        ((VideoTemplateComponentProvider) application).getVideoTemplateComponent().inject(this);
        setContentView(getBinding().getRoot());
        setCanceledOnTouchOutside(false);
        initViews();
        initData();
        initViewsListener();
    }
}
