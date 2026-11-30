package com.disney.wdpro.support.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyRoundedCornerAlertDialog {
    private Builder builder;
    private TextView dialogContent;
    private TextView dialogTitle;
    private TextView negativeButton;
    private TextView positiveButton;
    private LinearLayout rootView;

    public static class Builder {
        private ClickButtonListener buttonClickListener;
        private Context context;
        private boolean isLock;
        private boolean isNotDismissDialogForNegativeButton;
        private String message;
        private String negativeButtonText;
        private String positiveButtonText;
        private SpannableString spanMessage;
        private String title;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder(Context context, int i) {
            this.context = context;
        }

        public Builder setButtonClickListener(ClickButtonListener clickButtonListener) {
            this.buttonClickListener = clickButtonListener;
            return this;
        }

        public Builder setIsLockDialog(boolean z) {
            this.isLock = this.isLock;
            return this;
        }

        public Builder setIsNotDismissDialogForNegativeButton(boolean z) {
            this.isNotDismissDialogForNegativeButton = z;
            return this;
        }

        public Builder setMessage(String str) {
            this.message = str;
            return this;
        }

        public Builder setNegativeButton(String str) {
            this.negativeButtonText = str;
            return this;
        }

        public Builder setPositiveButton(String str) {
            this.positiveButtonText = str;
            return this;
        }

        public Builder setSpanMessage(SpannableString spannableString) {
            this.spanMessage = spannableString;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public void show() {
            new DisneyRoundedCornerAlertDialog(this).show();
        }
    }

    public interface ClickButtonListener {
        void onNegativeButtonClick();

        void onPositiveButtonClick();
    }

    private DisneyRoundedCornerAlertDialog(Builder builder) {
        this.builder = builder;
    }

    private void setButtonClickListener(final Dialog dialog) {
        this.negativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (!DisneyRoundedCornerAlertDialog.this.builder.isNotDismissDialogForNegativeButton) {
                    dialog.dismiss();
                }
                if (DisneyRoundedCornerAlertDialog.this.builder.buttonClickListener != null) {
                    DisneyRoundedCornerAlertDialog.this.builder.buttonClickListener.onNegativeButtonClick();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.positiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                dialog.dismiss();
                if (DisneyRoundedCornerAlertDialog.this.builder.buttonClickListener != null) {
                    DisneyRoundedCornerAlertDialog.this.builder.buttonClickListener.onPositiveButtonClick();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    private void setButtonText(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(str);
        AccessibilityUtil.setAccessibilityDelegate(textView, Button.class.getName());
    }

    private void setDialogContent() {
        this.dialogContent.setText(this.builder.message == null ? this.builder.spanMessage : Html.fromHtml(this.builder.message));
        this.dialogContent.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void setLayoutAttributes(Context context, Dialog dialog) {
        final Window window = dialog.getWindow();
        final WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.9f);
        attributes.height = -2;
        final int i = (int) (context.getResources().getDisplayMetrics().heightPixels * 0.8f);
        attributes.gravity = 17;
        this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                DisneyRoundedCornerAlertDialog.this.rootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int height = DisneyRoundedCornerAlertDialog.this.rootView.getHeight();
                int i2 = i;
                if (height > i2) {
                    attributes.height = i2;
                }
                window.setAttributes(attributes);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        Context context = this.builder.context;
        Dialog dialog = new Dialog(context, R.style.mulan_dialog);
        View viewInflate = View.inflate(context, R.layout.rounded_corner_dialog, null);
        this.negativeButton = (TextView) viewInflate.findViewById(R.id.left_button);
        this.positiveButton = (TextView) viewInflate.findViewById(R.id.right_button);
        this.dialogTitle = (TextView) viewInflate.findViewById(R.id.dialog_title);
        this.dialogContent = (TextView) viewInflate.findViewById(R.id.dialog_content);
        this.rootView = (LinearLayout) viewInflate.findViewById(R.id.dialog_root);
        showDialogTitle();
        setDialogContent();
        setButtonText(this.negativeButton, this.builder.negativeButtonText);
        setButtonText(this.positiveButton, this.builder.positiveButtonText);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(this.builder.isLock);
        setLayoutAttributes(context, dialog);
        setButtonClickListener(dialog);
        dialog.show();
    }

    private void showDialogTitle() {
        if (TextUtils.isEmpty(this.builder.title)) {
            this.dialogTitle.setVisibility(8);
        } else {
            this.dialogTitle.setVisibility(0);
            this.dialogTitle.setText(this.builder.title);
        }
    }
}
