package com.disney.wdpro.support.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0005'()*+B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u001c\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002J.\u0010 \u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\u0014H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog;", "", "builder", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Builder;", "<init>", "(Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Builder;)V", "getBuilder", "()Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Builder;", "dialogTitle", "Landroid/widget/TextView;", "dialogContent", "cancelText", "closeButton", "Landroid/widget/Button;", "positiveButton", "context", "Landroid/content/Context;", "dialog", "Landroid/app/Dialog;", "isShowing", "", "show", "", "setButtonClickListener", "setButtonText", UIProperty.type_button, "text", "", "setCancelText", "textView", "setDialogContent", "showDialogTitle", "setLayoutAttributes", "heightScale", "", "dimAmount", "isDynamicHeight", "calculateDynamicHeight", "", "Companion", "ClickButtonListener", "NetworkIntercept", "ClickLinkListener", "Builder", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulanBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile MulanBottomDialog instance;
    private final Builder builder;
    private TextView cancelText;
    private Button closeButton;
    private Context context;
    private Dialog dialog;
    private TextView dialogContent;
    private TextView dialogTitle;
    private Button positiveButton;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010J\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020EJ\u0010\u0010M\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u000e\u0010N\u001a\u00020\u00002\u0006\u00108\u001a\u000200J\u0010\u0010O\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010P\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010\tJ\u0010\u0010R\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010\tJ\u0010\u0010S\u001a\u00020\u00002\b\u0010T\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010V\u001a\u000200J\u000e\u0010W\u001a\u00020\u00002\u0006\u00104\u001a\u000200J\u0010\u0010X\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010Y\u001a\u00020\u00002\b\u0010T\u001a\u0004\u0018\u00010*J\u000e\u0010Z\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<J\u000e\u0010[\u001a\u00020\u00002\u0006\u00106\u001a\u000200J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010A\u001a\u00020<J\u0006\u0010]\u001a\u00020^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\u001a\u00106\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\u001a\u00108\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00101\"\u0004\b:\u00103R\u001a\u0010;\u001a\u00020<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R\u001a\u0010D\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006_"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Builder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "spanMessage", "Landroid/text/SpannableString;", "getSpanMessage", "()Landroid/text/SpannableString;", "setSpanMessage", "(Landroid/text/SpannableString;)V", "positiveButtonText", "getPositiveButtonText", "setPositiveButtonText", "cancelText", "getCancelText", "setCancelText", "buttonClickListener", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickButtonListener;", "getButtonClickListener", "()Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickButtonListener;", "setButtonClickListener", "(Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickButtonListener;)V", "network", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog$NetworkIntercept;", "getNetwork", "()Lcom/disney/wdpro/support/dialog/MulanBottomDialog$NetworkIntercept;", "setNetwork", "(Lcom/disney/wdpro/support/dialog/MulanBottomDialog$NetworkIntercept;)V", "linkClickListener", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickLinkListener;", "getLinkClickListener", "()Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickLinkListener;", "setLinkClickListener", "(Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickLinkListener;)V", "isCancelOutSide", "", "()Z", "setCancelOutSide", "(Z)V", "isCancelable", "setCancelable", "isDynamicHeight", "setDynamicHeight", "hasHtmlText", "getHasHtmlText", "setHasHtmlText", "heightScale", "", "getHeightScale", "()F", "setHeightScale", "(F)V", "dimAmount", "getDimAmount", "setDimAmount", "closeBtnVisibility", "", "getCloseBtnVisibility", "()I", "setCloseBtnVisibility", "(I)V", "setMulanTitle", "setCloseButtonVisibility", "visibility", "setMulanMessage", "setMulanHasHtmlText", "setMulanSpanMessage", "setPositiveButton", "text", "setMulanCancelText", "setMulanButtonClickListener", "listener", "setMulanCancelableOutSide", "isCancelableOutSide", "setMulanCancelable", "setNetworkIntercept", "setClickLinkListener", "setMulanHeightScale", "setMulanDynamicHeight", "setMulanDialogDimAmount", "show", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private ClickButtonListener buttonClickListener;
        private String cancelText;
        private int closeBtnVisibility;
        private final Context context;
        private float dimAmount;
        private boolean hasHtmlText;
        private float heightScale;
        private boolean isCancelOutSide;
        private boolean isCancelable;
        private boolean isDynamicHeight;
        private ClickLinkListener linkClickListener;
        private String message;
        private NetworkIntercept network;
        private String positiveButtonText;
        private SpannableString spanMessage;
        private String title;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.hasHtmlText = true;
            this.closeBtnVisibility = 8;
        }

        public final ClickButtonListener getButtonClickListener() {
            return this.buttonClickListener;
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final int getCloseBtnVisibility() {
            return this.closeBtnVisibility;
        }

        public final Context getContext() {
            return this.context;
        }

        public final float getDimAmount() {
            return this.dimAmount;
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

        public final NetworkIntercept getNetwork() {
            return this.network;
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

        /* JADX INFO: renamed from: isCancelOutSide, reason: from getter */
        public final boolean getIsCancelOutSide() {
            return this.isCancelOutSide;
        }

        /* JADX INFO: renamed from: isCancelable, reason: from getter */
        public final boolean getIsCancelable() {
            return this.isCancelable;
        }

        /* JADX INFO: renamed from: isDynamicHeight, reason: from getter */
        public final boolean getIsDynamicHeight() {
            return this.isDynamicHeight;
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

        public final void setCloseBtnVisibility(int i) {
            this.closeBtnVisibility = i;
        }

        public final Builder setCloseButtonVisibility(int visibility) {
            this.closeBtnVisibility = visibility;
            return this;
        }

        public final void setDimAmount(float f) {
            this.dimAmount = f;
        }

        public final void setDynamicHeight(boolean z) {
            this.isDynamicHeight = z;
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

        public final Builder setMulanDialogDimAmount(float dimAmount) {
            this.dimAmount = dimAmount;
            return this;
        }

        public final Builder setMulanDynamicHeight(boolean isDynamicHeight) {
            this.isDynamicHeight = isDynamicHeight;
            return this;
        }

        public final Builder setMulanHasHtmlText(boolean hasHtmlText) {
            this.hasHtmlText = hasHtmlText;
            return this;
        }

        public final Builder setMulanHeightScale(float heightScale) {
            this.heightScale = heightScale;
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

        public final void setNetwork(NetworkIntercept networkIntercept) {
            this.network = networkIntercept;
        }

        public final Builder setNetworkIntercept(NetworkIntercept network) {
            this.network = network;
            return this;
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
            MulanBottomDialog.INSTANCE.getInstance(this).show();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickButtonListener;", "", "onPositiveButtonClick", "", "onCancelTextClick", "onCloseButtonClick", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickButtonListener {
        void onCancelTextClick();

        void onCloseButtonClick();

        void onPositiveButtonClick();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog$ClickLinkListener;", "", "onLinkClick", "", "url", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickLinkListener {
        void onLinkClick(String url);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog;", "getInstance", "builder", "Lcom/disney/wdpro/support/dialog/MulanBottomDialog$Builder;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MulanBottomDialog getInstance(Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            MulanBottomDialog mulanBottomDialog = MulanBottomDialog.instance;
            if (mulanBottomDialog != null && mulanBottomDialog.isShowing()) {
                MulanBottomDialog mulanBottomDialog2 = MulanBottomDialog.instance;
                Intrinsics.checkNotNull(mulanBottomDialog2);
                return mulanBottomDialog2;
            }
            MulanBottomDialog.instance = new MulanBottomDialog(builder, null);
            MulanBottomDialog mulanBottomDialog3 = MulanBottomDialog.instance;
            Intrinsics.checkNotNull(mulanBottomDialog3);
            return mulanBottomDialog3;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/MulanBottomDialog$NetworkIntercept;", "", "checkNetworkAvailable", "", "displayNetworkDisablePopup", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface NetworkIntercept {
        boolean checkNetworkAvailable();

        void displayNetworkDisablePopup();
    }

    private MulanBottomDialog(Builder builder) {
        this.builder = builder;
    }

    public /* synthetic */ MulanBottomDialog(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final int calculateDynamicHeight(Dialog dialog) {
        View decorView;
        Context context = this.context;
        TextView textView = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics.heightPixels;
        double d = i;
        int i2 = (int) (0.36d * d);
        int i3 = (int) (d * 0.72d);
        Window window = dialog.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            textView = (TextView) decorView.findViewById(R.id.dialogContent);
        }
        if (textView == null) {
            return i / 2;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = textView.getMeasuredHeight();
        if (measuredHeight < i2) {
            return i2;
        }
        if (measuredHeight > i3) {
            return i3;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = DensityUtils.INSTANCE.dipToPx(this.builder.getContext(), 20.0f);
        textView.setLayoutParams(layoutParams2);
        return -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isShowing() {
        Dialog dialog = this.dialog;
        if (dialog == null) {
            return false;
        }
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog = null;
        }
        return dialog.isShowing();
    }

    private final void setButtonClickListener(final Dialog dialog) {
        Button button = this.positiveButton;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanBottomDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanBottomDialog.setButtonClickListener$lambda$0(this.f$0, dialog, view);
            }
        });
        TextView textView = this.cancelText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelText");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanBottomDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanBottomDialog.setButtonClickListener$lambda$1(this.f$0, dialog, view);
            }
        });
        Button button3 = this.closeButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.MulanBottomDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MulanBottomDialog.setButtonClickListener$lambda$2(dialog, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$0(MulanBottomDialog mulanBottomDialog, Dialog dialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (mulanBottomDialog.builder.getNetwork() != null) {
            NetworkIntercept network = mulanBottomDialog.builder.getNetwork();
            Intrinsics.checkNotNull(network);
            if (network.checkNetworkAvailable()) {
                dialog.dismiss();
                if (mulanBottomDialog.builder.getButtonClickListener() != null) {
                    ClickButtonListener buttonClickListener = mulanBottomDialog.builder.getButtonClickListener();
                    Intrinsics.checkNotNull(buttonClickListener);
                    buttonClickListener.onPositiveButtonClick();
                }
            } else {
                NetworkIntercept network2 = mulanBottomDialog.builder.getNetwork();
                Intrinsics.checkNotNull(network2);
                network2.displayNetworkDisablePopup();
            }
        } else {
            dialog.dismiss();
            if (mulanBottomDialog.builder.getButtonClickListener() != null) {
                ClickButtonListener buttonClickListener2 = mulanBottomDialog.builder.getButtonClickListener();
                Intrinsics.checkNotNull(buttonClickListener2);
                buttonClickListener2.onPositiveButtonClick();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$1(MulanBottomDialog mulanBottomDialog, Dialog dialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (mulanBottomDialog.builder.getNetwork() != null) {
            NetworkIntercept network = mulanBottomDialog.builder.getNetwork();
            Intrinsics.checkNotNull(network);
            if (network.checkNetworkAvailable()) {
                dialog.dismiss();
                if (mulanBottomDialog.builder.getButtonClickListener() != null) {
                    ClickButtonListener buttonClickListener = mulanBottomDialog.builder.getButtonClickListener();
                    Intrinsics.checkNotNull(buttonClickListener);
                    buttonClickListener.onCancelTextClick();
                }
            } else {
                NetworkIntercept network2 = mulanBottomDialog.builder.getNetwork();
                Intrinsics.checkNotNull(network2);
                network2.displayNetworkDisablePopup();
            }
        } else {
            dialog.dismiss();
            if (mulanBottomDialog.builder.getButtonClickListener() != null) {
                ClickButtonListener buttonClickListener2 = mulanBottomDialog.builder.getButtonClickListener();
                Intrinsics.checkNotNull(buttonClickListener2);
                buttonClickListener2.onCancelTextClick();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$2(Dialog dialog, MulanBottomDialog mulanBottomDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        dialog.dismiss();
        if (mulanBottomDialog.builder.getButtonClickListener() != null) {
            ClickButtonListener buttonClickListener = mulanBottomDialog.builder.getButtonClickListener();
            Intrinsics.checkNotNull(buttonClickListener);
            buttonClickListener.onCloseButtonClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setButtonText(Button button, String text) {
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
                spanMessage.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.dialog.MulanBottomDialog$setDialogContent$1$1$1
                    @Override // android.text.style.ClickableSpan
                    @SensorsDataInstrumented
                    public void onClick(View widget) {
                        NBSActionInstrumentation.onClickEventEnter(widget);
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        MulanBottomDialog.ClickLinkListener linkClickListener = this.this$0.getBuilder().getLinkClickListener();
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
        TextView textView = this.dialogContent;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView = null;
        }
        textView.setText(this.builder.getMessage() == null ? this.builder.getSpanMessage() : this.builder.getHasHtmlText() ? Html.fromHtml(this.builder.getMessage()) : this.builder.getMessage());
        TextView textView3 = this.dialogContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            textView3 = null;
        }
        if (TextUtils.isEmpty(textView3.getText())) {
            TextView textView4 = this.dialogContent;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
            } else {
                textView2 = textView4;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView5 = this.dialogContent;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContent");
        } else {
            textView2 = textView5;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void setLayoutAttributes(Dialog dialog, float heightScale, float dimAmount, boolean isDynamicHeight) {
        int iCalculateDynamicHeight;
        Window window = dialog.getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        if (isDynamicHeight) {
            iCalculateDynamicHeight = calculateDynamicHeight(dialog);
        } else {
            Context context = null;
            if (heightScale > 0.0f) {
                Context context2 = this.context;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                iCalculateDynamicHeight = (int) (context.getResources().getDisplayMetrics().heightPixels * heightScale);
            } else {
                Context context3 = this.context;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context3;
                }
                iCalculateDynamicHeight = context.getResources().getDisplayMetrics().heightPixels / 2;
            }
        }
        attributes.height = iCalculateDynamicHeight;
        attributes.gravity = 80;
        attributes.dimAmount = dimAmount;
        window.setAttributes(attributes);
    }

    static /* synthetic */ void setLayoutAttributes$default(MulanBottomDialog mulanBottomDialog, Dialog dialog, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        mulanBottomDialog.setLayoutAttributes(dialog, f, f2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show() {
        if (isShowing()) {
            return;
        }
        this.context = this.builder.getContext();
        Context context = this.context;
        Dialog dialog = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.dialog = new Dialog(context, R.style.mulan_bottom_dialog);
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        View viewInflate = View.inflate(context2, R.layout.dialog_bottom_mulan_style, null);
        View viewFindViewById = viewInflate.findViewById(R.id.positiveButton);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.Button");
        this.positiveButton = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dialogTitle);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dialogContent);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.dialogContent = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.cancelText);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.cancelText = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.closeBtn);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.Button");
        this.closeButton = (Button) viewFindViewById5;
        showDialogTitle();
        setDialogContent();
        Button button = this.closeButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            button = null;
        }
        button.setVisibility(this.builder.getCloseBtnVisibility());
        Button button2 = this.positiveButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveButton");
            button2 = null;
        }
        setButtonText(button2, this.builder.getPositiveButtonText());
        TextView textView = this.cancelText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelText");
            textView = null;
        }
        setCancelText(textView, this.builder.getCancelText());
        Dialog dialog2 = this.dialog;
        if (dialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog2 = null;
        }
        dialog2.setContentView(viewInflate);
        Dialog dialog3 = this.dialog;
        if (dialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog3 = null;
        }
        dialog3.setCanceledOnTouchOutside(this.builder.getIsCancelOutSide());
        Dialog dialog4 = this.dialog;
        if (dialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog4 = null;
        }
        dialog4.setCancelable(this.builder.getIsCancelable());
        Dialog dialog5 = this.dialog;
        if (dialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog5 = null;
        }
        setLayoutAttributes(dialog5, this.builder.getHeightScale(), this.builder.getDimAmount(), this.builder.getIsDynamicHeight());
        Dialog dialog6 = this.dialog;
        if (dialog6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog6 = null;
        }
        setButtonClickListener(dialog6);
        Dialog dialog7 = this.dialog;
        if (dialog7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            dialog = dialog7;
        }
        dialog.show();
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
