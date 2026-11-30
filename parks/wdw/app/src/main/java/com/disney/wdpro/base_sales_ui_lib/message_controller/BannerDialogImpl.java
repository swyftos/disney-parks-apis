package com.disney.wdpro.base_sales_ui_lib.message_controller;

import androidx.fragment.app.r;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.google.common.base.s;

/* JADX INFO: loaded from: classes34.dex */
public class BannerDialogImpl implements MessageController {
    private p dialogFragment;
    private final r fragmentActivity;
    private MessageController.MessageListener messageListener;

    BannerDialogImpl(MessageControllerBuilder messageControllerBuilder) {
        this.dialogFragment = null;
        r fragmentActivity = messageControllerBuilder.getFragmentActivity();
        this.fragmentActivity = fragmentActivity;
        this.messageListener = messageControllerBuilder.getMessageListener();
        Banner.b bVarFrom = Banner.from(messageControllerBuilder.getMessage(), "ticket-sales-banner", fragmentActivity);
        bVarFrom.v().c(new p.d() { // from class: com.disney.wdpro.base_sales_ui_lib.message_controller.BannerDialogImpl.1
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
            bVarFrom.z();
        } else if (messageControllerBuilder.isRetry()) {
            bVarFrom.B();
        }
        if (messageControllerBuilder.isCancelable()) {
            bVarFrom.g();
        }
        this.dialogFragment = bVarFrom.f();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController
    public void dismiss(boolean z) {
        p pVar = this.dialogFragment;
        if (pVar != null) {
            this.messageListener = null;
            if (z) {
                pVar.dismissAllowingStateLoss();
            } else {
                pVar.dismiss();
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
