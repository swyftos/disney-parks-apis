package com.disney.wdpro.support.dialog;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.google.common.collect.Maps;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyAlertDialog {
    private AnalyticsHelper analyticsHelper;
    private Builder builder;

    private DisneyAlertDialog(Builder builder) {
        this.builder = builder;
        this.analyticsHelper = builder.alertBuilder.getContext().getApplicationContext().getCommonsComponent().getAnalyticsHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AlertDialog show() {
        this.analyticsHelper.trackAction("User Alert", new Map.Entry[]{Maps.immutableEntry("alert.message", this.builder.message), Maps.immutableEntry("alert.title", this.builder.title)});
        AlertDialog alertDialogShow = this.builder.alertBuilder.show();
        alertDialogShow.setCanceledOnTouchOutside(this.builder.canceledOnTouchOutside);
        return alertDialogShow;
    }

    public static class Builder {
        private AlertDialog.Builder alertBuilder;
        private boolean canceledOnTouchOutside = true;
        private String message;
        private String title;

        public Builder(Context context) {
            this.alertBuilder = new AlertDialog.Builder(context);
        }

        public Builder(Context context, int themeResId) {
            this.alertBuilder = new AlertDialog.Builder(context, themeResId);
        }

        public Builder setTitle(int titleId) {
            this.alertBuilder.setTitle(titleId);
            this.title = this.alertBuilder.getContext().getText(titleId).toString();
            return this;
        }

        public Builder setTitle(CharSequence title) {
            this.alertBuilder.setTitle(title);
            this.title = title.toString();
            return this;
        }

        public Builder setMessage(int messageId) {
            this.alertBuilder.setMessage(messageId);
            this.message = this.alertBuilder.getContext().getText(messageId).toString();
            return this;
        }

        public Builder setMessage(CharSequence message) {
            this.alertBuilder.setMessage(message);
            this.message = message.toString();
            return this;
        }

        public Builder setPositiveButton(int textId, final DialogInterface.OnClickListener listener) {
            this.alertBuilder.setPositiveButton(textId, listener);
            return this;
        }

        public Builder setNegativeButton(CharSequence text, final DialogInterface.OnClickListener listener) {
            this.alertBuilder.setNegativeButton(text, listener);
            return this;
        }

        public Builder setPositiveButton(CharSequence text, final DialogInterface.OnClickListener listener) {
            this.alertBuilder.setPositiveButton(text, listener);
            return this;
        }

        public Builder setCanceledOnTouchOutside(boolean canceledOnTouchOutside) {
            this.canceledOnTouchOutside = canceledOnTouchOutside;
            return this;
        }

        public AlertDialog show() {
            return new DisneyAlertDialog(this).show();
        }
    }
}
