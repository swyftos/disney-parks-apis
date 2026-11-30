package com.disney.wdpro.support.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.DensityUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0004\"#$%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J$\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001c\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0012H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanStyleDialog;", "", "builder", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;", "<init>", "(Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;)V", "getBuilder", "()Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;", "dialogTitle", "Landroid/widget/TextView;", "dialogContent", "cancelText", "positiveButton", "Landroid/widget/Button;", "negativeButton", "show", "", "showDialog", "Landroid/app/Dialog;", "setButtonClickListener", "dialog", "setButtonText", UIProperty.type_button, "text", "", "isAllCaps", "", "setCancelText", "textView", "setDialogContent", "showDialogTitle", "setLayoutAttributes", "context", "Landroid/content/Context;", "Companion", "ClickButtonListener", "ClickLinkListener", "Builder", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulanStyleDialog {
    public static final float INCOGNITO_MODE_TNC_HEIGHT_SCALE = 0.4f;
    private final Builder builder;
    private TextView cancelText;
    private TextView dialogContent;
    private TextView dialogTitle;
    private Button negativeButton;
    private Button positiveButton;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\"\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010L\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010M\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u000e\u0010N\u001a\u00020\u00002\u0006\u0010O\u001a\u00020?J\u000e\u0010P\u001a\u00020\u00002\u0006\u00109\u001a\u00020-J\u0010\u0010Q\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010R\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\tJ\u0010\u0010T\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\tJ\u0010\u0010U\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\tJ\u0010\u0010V\u001a\u00020\u00002\b\u0010W\u001a\u0004\u0018\u00010!J\u000e\u0010X\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020-J\u000e\u0010Z\u001a\u00020\u00002\u0006\u00101\u001a\u00020-J\u000e\u0010[\u001a\u00020\u00002\u0006\u0010<\u001a\u00020-J\u0010\u0010\\\u001a\u00020\u00002\b\u0010W\u001a\u0004\u0018\u00010'J\u000e\u0010]\u001a\u00020\u00002\u0006\u0010^\u001a\u00020?J\u000e\u0010_\u001a\u00020\u00002\u0006\u0010`\u001a\u00020-J\u000e\u00107\u001a\u00020\u00002\u0006\u00103\u001a\u000204J\u0006\u0010a\u001a\u00020bJ\u0006\u0010c\u001a\u00020dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010.\"\u0004\b;\u00100R\u001a\u0010<\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010.\"\u0004\b=\u00100R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010.\"\u0004\bE\u00100R\u001e\u0010F\u001a\u0004\u0018\u00010?X\u0086\u000e¢\u0006\u0010\n\u0002\u0010K\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006e"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "spanMessage", "Landroid/text/SpannableString;", "getSpanMessage", "()Landroid/text/SpannableString;", "setSpanMessage", "(Landroid/text/SpannableString;)V", "positiveButtonText", "getPositiveButtonText", "setPositiveButtonText", "negativeButtonText", "getNegativeButtonText", "setNegativeButtonText", "cancelText", "getCancelText", "setCancelText", "buttonClickListener", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "getButtonClickListener", "()Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "setButtonClickListener", "(Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;)V", "linkClickListener", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickLinkListener;", "getLinkClickListener", "()Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickLinkListener;", "setLinkClickListener", "(Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickLinkListener;)V", "isCancelOutSide", "", "()Z", "setCancelOutSide", "(Z)V", "isCancelable", "setCancelable", "autoLinkMask", "", "getAutoLinkMask", "()I", "setAutoLinkMask", "(I)V", "hasHtmlText", "getHasHtmlText", "setHasHtmlText", "isNotDismissDialogForNegativeButton", "setNotDismissDialogForNegativeButton", "heightScale", "", "getHeightScale", "()F", "setHeightScale", "(F)V", "isAllCapsProperty", "setAllCapsProperty", "contentBottomMargin", "getContentBottomMargin", "()Ljava/lang/Float;", "setContentBottomMargin", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "setMulanTitle", "setMulanMessage", "setMulanContentBottomMargin", UIProperty.margin, "setMulanHasHtmlText", "setMulanSpanMessage", "setPositiveButton", "text", "setNegativeButton", "setMulanCancelText", "setMulanButtonClickListener", "listener", "setMulanCancelableOutSide", "isCancelableOutSide", "setMulanCancelable", "setMulanIsNotDismissDialogForNegativeButton", "setClickLinkListener", "setMulanHeightScale", "heightScaleY", "setAllCaps", "isAllCaps", "show", "", "showDialog", "Landroid/app/Dialog;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private int autoLinkMask;
        private ClickButtonListener buttonClickListener;
        private String cancelText;
        private Float contentBottomMargin;
        private final Context context;
        private boolean hasHtmlText;
        private float heightScale;
        private boolean isAllCapsProperty;
        private boolean isCancelOutSide;
        private boolean isCancelable;
        private boolean isNotDismissDialogForNegativeButton;
        private ClickLinkListener linkClickListener;
        private String message;
        private String negativeButtonText;
        private String positiveButtonText;
        private SpannableString spanMessage;
        private String title;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.autoLinkMask = -1;
            this.hasHtmlText = true;
            this.heightScale = 1.0f;
        }

        public final int getAutoLinkMask() {
            return this.autoLinkMask;
        }

        public final ClickButtonListener getButtonClickListener() {
            return this.buttonClickListener;
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final Float getContentBottomMargin() {
            return this.contentBottomMargin;
        }

        public final Context getContext() {
            return this.context;
        }

        public final boolean getHasHtmlText() {
            return this.hasHtmlText;
        }

        public final float getHeightScale() {
            return this.heightScale;
        }

        public final ClickLinkListener getLinkClickListener() {
            return this.linkClickListener;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getNegativeButtonText() {
            return this.negativeButtonText;
        }

        public final String getPositiveButtonText() {
            return this.positiveButtonText;
        }

        public final SpannableString getSpanMessage() {
            return this.spanMessage;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isAllCapsProperty, reason: from getter */
        public final boolean getIsAllCapsProperty() {
            return this.isAllCapsProperty;
        }

        /* JADX INFO: renamed from: isCancelOutSide, reason: from getter */
        public final boolean getIsCancelOutSide() {
            return this.isCancelOutSide;
        }

        /* JADX INFO: renamed from: isCancelable, reason: from getter */
        public final boolean getIsCancelable() {
            return this.isCancelable;
        }

        /* JADX INFO: renamed from: isNotDismissDialogForNegativeButton, reason: from getter */
        public final boolean getIsNotDismissDialogForNegativeButton() {
            return this.isNotDismissDialogForNegativeButton;
        }

        public final Builder setAllCaps(boolean isAllCaps) {
            this.isAllCapsProperty = isAllCaps;
            return this;
        }

        public final void setAllCapsProperty(boolean z) {
            this.isAllCapsProperty = z;
        }

        public final Builder setAutoLinkMask(int autoLinkMask) {
            this.autoLinkMask = autoLinkMask;
            return this;
        }

        /* JADX INFO: renamed from: setAutoLinkMask, reason: collision with other method in class */
        public final void m2854setAutoLinkMask(int i) {
            this.autoLinkMask = i;
        }

        public final void setButtonClickListener(ClickButtonListener clickButtonListener) {
            this.buttonClickListener = clickButtonListener;
        }

        public final void setCancelOutSide(boolean z) {
            this.isCancelOutSide = z;
        }

        public final void setCancelText(String str) {
            this.cancelText = str;
        }

        public final void setCancelable(boolean z) {
            this.isCancelable = z;
        }

        public final Builder setClickLinkListener(ClickLinkListener listener) {
            this.linkClickListener = listener;
            return this;
        }

        public final void setContentBottomMargin(Float f) {
            this.contentBottomMargin = f;
        }

        public final void setHasHtmlText(boolean z) {
            this.hasHtmlText = z;
        }

        public final void setHeightScale(float f) {
            this.heightScale = f;
        }

        public final void setLinkClickListener(ClickLinkListener clickLinkListener) {
            this.linkClickListener = clickLinkListener;
        }

        public final void setMessage(String str) {
            this.message = str;
        }

        public final Builder setMulanButtonClickListener(ClickButtonListener listener) {
            this.buttonClickListener = listener;
            return this;
        }

        public final Builder setMulanCancelText(String text) {
            this.cancelText = text;
            return this;
        }

        public final Builder setMulanCancelable(boolean isCancelable) {
            this.isCancelable = isCancelable;
            return this;
        }

        public final Builder setMulanCancelableOutSide(boolean isCancelableOutSide) {
            this.isCancelOutSide = isCancelableOutSide;
            return this;
        }

        public final Builder setMulanContentBottomMargin(float margin) {
            this.contentBottomMargin = Float.valueOf(margin);
            return this;
        }

        public final Builder setMulanHasHtmlText(boolean hasHtmlText) {
            this.hasHtmlText = hasHtmlText;
            return this;
        }

        public final Builder setMulanHeightScale(float heightScaleY) {
            this.heightScale = heightScaleY;
            return this;
        }

        public final Builder setMulanIsNotDismissDialogForNegativeButton(boolean isNotDismissDialogForNegativeButton) {
            this.isNotDismissDialogForNegativeButton = isNotDismissDialogForNegativeButton;
            return this;
        }

        public final Builder setMulanMessage(String message) {
            this.message = message;
            return this;
        }

        public final Builder setMulanSpanMessage(SpannableString spanMessage) {
            this.spanMessage = spanMessage;
            return this;
        }

        public final Builder setMulanTitle(String title) {
            this.title = title;
            return this;
        }

        public final Builder setNegativeButton(String text) {
            this.negativeButtonText = text;
            return this;
        }

        public final void setNegativeButtonText(String str) {
            this.negativeButtonText = str;
        }

        public final void setNotDismissDialogForNegativeButton(boolean z) {
            this.isNotDismissDialogForNegativeButton = z;
        }

        public final Builder setPositiveButton(String text) {
            this.positiveButtonText = text;
            return this;
        }

        public final void setPositiveButtonText(String str) {
            this.positiveButtonText = str;
        }

        public final void setSpanMessage(SpannableString spannableString) {
            this.spanMessage = spannableString;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final void show() {
            new MulanStyleDialog(this).show();
        }

        public final Dialog showDialog() {
            return new MulanStyleDialog(this).showDialog();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "", "onPositiveButtonClick", "", "onNegativeButtonClick", "onCancelTextClick", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickButtonListener {
        void onCancelTextClick();

        void onNegativeButtonClick();

        void onPositiveButtonClick();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickLinkListener;", "", "onLinkClick", "", "url", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickLinkListener {
        void onLinkClick(String url);
    }

    public MulanStyleDialog(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    private final void setButtonClickListener(final Dialog dialog) {
        Button button = this.positiveButton;
        TextView textView = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanStyleDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanStyleDialog.setButtonClickListener$lambda$0(dialog, this, view);
            }
        });
        Button button2 = this.negativeButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("negativeButton");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanStyleDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanStyleDialog.setButtonClickListener$lambda$1(this.f$0, dialog, view);
            }
        });
        TextView textView2 = this.cancelText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelText");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanStyleDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanStyleDialog.setButtonClickListener$lambda$2(dialog, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$0(Dialog dialog, MulanStyleDialog mulanStyleDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        dialog.dismiss();
        if (mulanStyleDialog.builder.getButtonClickListener() != null) {
            ClickButtonListener buttonClickListener = mulanStyleDialog.builder.getButtonClickListener();
            Intrinsics.checkNotNull(buttonClickListener);
            buttonClickListener.onPositiveButtonClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$1(MulanStyleDialog mulanStyleDialog, Dialog dialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!mulanStyleDialog.builder.getIsNotDismissDialogForNegativeButton()) {
            dialog.dismiss();
        }
        if (mulanStyleDialog.builder.getButtonClickListener() != null) {
            ClickButtonListener buttonClickListener = mulanStyleDialog.builder.getButtonClickListener();
            Intrinsics.checkNotNull(buttonClickListener);
            buttonClickListener.onNegativeButtonClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$2(Dialog dialog, MulanStyleDialog mulanStyleDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        dialog.dismiss();
        if (mulanStyleDialog.builder.getButtonClickListener() != null) {
            ClickButtonListener buttonClickListener = mulanStyleDialog.builder.getButtonClickListener();
            Intrinsics.checkNotNull(buttonClickListener);
            buttonClickListener.onCancelTextClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setButtonText(Button button, String text, boolean isAllCaps) {
        if (button != null) {
            button.setAllCaps(isAllCaps);
        }
        if (TextUtils.isEmpty(text)) {
            Intrinsics.checkNotNull(button);
            button.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(button);
            button.setVisibility(0);
            button.setText(text);
        }
    }

    private final void setCancelText(TextView textView, String text) {
        if (TextUtils.isEmpty(text)) {
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            textView.setText(text);
        }
    }

    private final void setDialogContent() {
        SpannableString spanMessage = this.builder.getSpanMessage();
        if (spanMessage != null) {
            Object[] spans = spanMessage.getSpans(0, spanMessage.length(), URLSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (Object obj : spans) {
                final URLSpan uRLSpan = (URLSpan) obj;
                spanMessage.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.dialog.MulanStyleDialog$setDialogContent$1$1$1
                    @Override // android.text.style.ClickableSpan
                    @SensorsDataInstrumented
                    public void onClick(View widget) {
                        NBSActionInstrumentation.onClickEventEnter(widget);
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        MulanStyleDialog.ClickLinkListener linkClickListener = this.this$0.getBuilder().getLinkClickListener();
                        if (linkClickListener != null) {
                            String url = uRLSpan.getURL();
                            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                            linkClickListener.onLinkClick(url);
                        }
                        SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }, spanMessage.getSpanStart(uRLSpan), spanMessage.getSpanEnd(uRLSpan), 33);
                spanMessage.removeSpan(uRLSpan);
            }
        }
        TextView textView = null;
        if (this.builder.getAutoLinkMask() == -1) {
            TextView textView2 = this.dialogContent;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
                textView2 = null;
            }
            textView2.setAutoLinkMask(7);
        } else {
            TextView textView3 = this.dialogContent;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
                textView3 = null;
            }
            textView3.setAutoLinkMask(this.builder.getAutoLinkMask());
        }
        TextView textView4 = this.dialogContent;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView4 = null;
        }
        textView4.setText(this.builder.getMessage() == null ? this.builder.getSpanMessage() : this.builder.getHasHtmlText() ? Html.fromHtml(this.builder.getMessage()) : this.builder.getMessage());
        TextView textView5 = this.dialogContent;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView5 = null;
        }
        if (TextUtils.isEmpty(textView5.getText())) {
            TextView textView6 = this.dialogContent;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            } else {
                textView = textView6;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView7 = this.dialogContent;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView7 = null;
        }
        textView7.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView8 = this.dialogContent;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
        } else {
            textView = textView8;
        }
        textView.post(new Runnable() { // from class: com.disney.wdpro.support.dialog.MulanStyleDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MulanStyleDialog.setDialogContent$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    public static final void setDialogContent$lambda$5(MulanStyleDialog mulanStyleDialog) {
        int iDipToPx;
        Float contentBottomMargin = mulanStyleDialog.builder.getContentBottomMargin();
        TextView textView = null;
        if (contentBottomMargin != null && contentBottomMargin.floatValue() > 0.0f) {
            iDipToPx = DensityUtils.INSTANCE.dipToPx(mulanStyleDialog.builder.getContext(), contentBottomMargin.floatValue());
        } else if (TextUtils.isEmpty(mulanStyleDialog.builder.getMessage()) && TextUtils.isEmpty(mulanStyleDialog.builder.getSpanMessage())) {
            iDipToPx = DensityUtils.INSTANCE.dipToPx(mulanStyleDialog.builder.getContext(), 40.0f);
        } else {
            TextView textView2 = mulanStyleDialog.dialogContent;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
                textView2 = null;
            }
            if (textView2.getLineCount() > 1) {
                iDipToPx = DensityUtils.INSTANCE.dipToPx(mulanStyleDialog.builder.getContext(), 20.0f);
            } else {
                iDipToPx = DensityUtils.INSTANCE.dipToPx(mulanStyleDialog.builder.getContext(), 40.0f);
            }
        }
        TextView textView3 = mulanStyleDialog.dialogContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = iDipToPx;
        TextView textView4 = mulanStyleDialog.dialogContent;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
        } else {
            textView = textView4;
        }
        textView.setLayoutParams(layoutParams2);
    }

    private final void setLayoutAttributes(Context context, Dialog dialog) {
        Window window = dialog.getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.9f);
        attributes.height = (this.builder.getHeightScale() <= 0.0f || this.builder.getHeightScale() >= 1.0f) ? -2 : (int) (context.getResources().getDisplayMetrics().heightPixels * this.builder.getHeightScale());
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show() {
        Context context = this.builder.getContext();
        Dialog dialog = new Dialog(context, R.style.mulan_dialog);
        TextView textView = null;
        View viewInflate = View.inflate(context, R.layout.dialog_mulan_style, null);
        View viewFindViewById = viewInflate.findViewById(R.id.positiveButton);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.Button");
        this.positiveButton = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.negativeButton);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.Button");
        this.negativeButton = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dialogTitle);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.dialogContent);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogContent = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.cancelText);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.cancelText = (TextView) viewFindViewById5;
        showDialogTitle();
        setDialogContent();
        Button button = this.negativeButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("negativeButton");
            button = null;
        }
        setButtonText(button, this.builder.getNegativeButtonText(), this.builder.getIsAllCapsProperty());
        Button button2 = this.positiveButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveButton");
            button2 = null;
        }
        setButtonText(button2, this.builder.getPositiveButtonText(), this.builder.getIsAllCapsProperty());
        TextView textView2 = this.cancelText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelText");
        } else {
            textView = textView2;
        }
        setCancelText(textView, this.builder.getCancelText());
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(this.builder.getIsCancelOutSide());
        dialog.setCancelable(this.builder.getIsCancelable());
        setLayoutAttributes(context, dialog);
        setButtonClickListener(dialog);
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Dialog showDialog() {
        Context context = this.builder.getContext();
        Dialog dialog = new Dialog(context, R.style.mulan_dialog);
        TextView textView = null;
        View viewInflate = View.inflate(context, R.layout.dialog_mulan_style, null);
        View viewFindViewById = viewInflate.findViewById(R.id.positiveButton);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.Button");
        this.positiveButton = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.negativeButton);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.Button");
        this.negativeButton = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dialogTitle);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.dialogContent);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogContent = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.cancelText);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.cancelText = (TextView) viewFindViewById5;
        showDialogTitle();
        setDialogContent();
        Button button = this.negativeButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("negativeButton");
            button = null;
        }
        setButtonText(button, this.builder.getNegativeButtonText(), this.builder.getIsAllCapsProperty());
        Button button2 = this.positiveButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveButton");
            button2 = null;
        }
        setButtonText(button2, this.builder.getPositiveButtonText(), this.builder.getIsAllCapsProperty());
        TextView textView2 = this.cancelText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelText");
        } else {
            textView = textView2;
        }
        setCancelText(textView, this.builder.getCancelText());
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(this.builder.getIsCancelOutSide());
        dialog.setCancelable(this.builder.getIsCancelable());
        setLayoutAttributes(context, dialog);
        setButtonClickListener(dialog);
        dialog.show();
        return dialog;
    }

    private final void showDialogTitle() {
        TextView textView = null;
        if (TextUtils.isEmpty(this.builder.getTitle())) {
            TextView textView2 = this.dialogTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitle");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView3 = this.dialogTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.dialogTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogTitle");
        } else {
            textView = textView4;
        }
        textView.setText(this.builder.getTitle());
    }

    public final Builder getBuilder() {
        return this.builder;
    }
}
