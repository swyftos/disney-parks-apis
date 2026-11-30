package com.disney.wdpro.base_sales_ui_lib.message_controller;

import androidx.fragment.app.r;
import com.google.common.base.s;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class MessageControllerBuilder {
    private r fragmentActivity;
    private String message;
    private MessageController.MessageListener messageListener;
    private String negativeButtonName;
    private String positiveButtonName;
    private String title;
    private boolean isTransactional = false;
    private boolean isRetry = false;
    private boolean isCancelable = true;

    public MessageController build() throws IllegalArgumentException {
        boolean z = true;
        s.e(!y.b(this.message), "message == null or empty");
        s.e(!y.b(this.positiveButtonName), "positiveButtonName == null or empty");
        if (this.isRetry && this.isTransactional) {
            z = false;
        }
        s.e(z, "isRetry and isTransactional can not be true at a time");
        s.t(this.fragmentActivity, "fragmentActivity == null");
        return createMessageController();
    }

    protected abstract MessageController createMessageController();

    r getFragmentActivity() {
        return this.fragmentActivity;
    }

    String getMessage() {
        return this.message;
    }

    MessageController.MessageListener getMessageListener() {
        return this.messageListener;
    }

    String getNegativeButtonName() {
        return this.negativeButtonName;
    }

    String getPositiveButtonName() {
        return this.positiveButtonName;
    }

    String getTitle() {
        return this.title;
    }

    boolean isCancelable() {
        return this.isCancelable;
    }

    boolean isRetry() {
        return this.isRetry;
    }

    boolean isTransactional() {
        return this.isTransactional;
    }

    public MessageControllerBuilder setCancelable(boolean z) {
        this.isCancelable = z;
        return this;
    }

    public MessageControllerBuilder setMessage(String str) {
        this.message = str;
        return this;
    }

    public MessageControllerBuilder setMessageListener(MessageController.MessageListener messageListener) {
        this.messageListener = messageListener;
        return this;
    }

    public MessageControllerBuilder setNegativeButtonName(String str) {
        if (str != null) {
            this.negativeButtonName = str;
        }
        return this;
    }

    public MessageControllerBuilder setPositiveButtonName(String str) {
        if (str != null) {
            this.positiveButtonName = str;
        }
        return this;
    }

    public MessageControllerBuilder setRetry(boolean z) {
        this.isRetry = z;
        return this;
    }

    public MessageControllerBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public MessageControllerBuilder setTransactional(boolean z) {
        this.isTransactional = z;
        return this;
    }

    public MessageControllerBuilder withFragmentActivity(r rVar) {
        this.fragmentActivity = rVar;
        return this;
    }
}
