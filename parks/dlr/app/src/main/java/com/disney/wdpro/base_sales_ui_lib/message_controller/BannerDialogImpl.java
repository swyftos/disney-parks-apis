package com.disney.wdpro.base_sales_ui_lib.message_controller;

import androidx.fragment.app.r;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BannerDialogImpl implements MessageController {
    private ErrorBannerFragment dialogFragment;
    private final r fragmentActivity;
    private MessageController.MessageListener messageListener;

    BannerDialogImpl(MessageControllerBuilder messageControllerBuilder) {
        this.dialogFragment = null;
        r fragmentActivity = messageControllerBuilder.getFragmentActivity();
        this.fragmentActivity = fragmentActivity;
        this.messageListener = messageControllerBuilder.getMessageListener();
        c.b bVarI = c.i(messageControllerBuilder.getMessage(), "ticket-sales-banner", fragmentActivity);
        bVarI.v().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.base_sales_ui_lib.message_controller.BannerDialogImpl.1
            public void onErrorBannerDismiss(String str) {
                if (BannerDialogImpl.this.messageListener != null) {
                    BannerDialogImpl.this.messageListener.onNegativeButtonClick();
                }
                BannerDialogImpl.this.dismiss(false);
            }

            public void onErrorBannerRetry(String str) {
                if (BannerDialogImpl.this.messageListener != null) {
                    BannerDialogImpl.this.messageListener.onPositiveButtonClick();
                }
                BannerDialogImpl.this.dismiss(false);
            }
        });
        if (messageControllerBuilder.isTransactional()) {
            bVarI.z();
        } else if (messageControllerBuilder.isRetry()) {
            bVarI.B();
        }
        if (messageControllerBuilder.isCancelable()) {
            bVarI.g();
        }
        this.dialogFragment = bVarI.f();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController
    public void dismiss(boolean z) {
        ErrorBannerFragment errorBannerFragment = this.dialogFragment;
        if (errorBannerFragment != null) {
            this.messageListener = null;
            if (z) {
                errorBannerFragment.dismissAllowingStateLoss();
            } else {
                errorBannerFragment.dismiss();
            }
            this.dialogFragment = null;
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController
    public void show() {
        s.t(this.dialogFragment, "dialogFragment == null");
        this.dialogFragment.show(this.fragmentActivity.getSupportFragmentManager(), "ticket-sales-banner");
    }
}
