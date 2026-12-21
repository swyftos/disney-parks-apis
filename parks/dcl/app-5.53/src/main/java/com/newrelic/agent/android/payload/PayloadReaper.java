package com.newrelic.agent.android.payload;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class PayloadReaper implements Callable<PayloadSender> {
    final PayloadSender.CompletionHandler handler;
    final PayloadSender sender;

    public PayloadReaper(PayloadSender payloadSender, PayloadSender.CompletionHandler completionHandler) {
        if (payloadSender == null) {
            throw new NullPointerException("Must provide payload sender!");
        }
        this.sender = payloadSender;
        this.handler = completionHandler;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        try {
            PayloadSender payloadSenderCall = this.sender.call();
            PayloadSender.CompletionHandler completionHandler = this.handler;
            if (completionHandler == null) {
                return payloadSenderCall;
            }
            completionHandler.onResponse(payloadSenderCall);
            return payloadSenderCall;
        } catch (Exception e) {
            PayloadSender.CompletionHandler completionHandler2 = this.handler;
            if (completionHandler2 == null) {
                return null;
            }
            completionHandler2.onException(this.sender, e);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PayloadReaper) {
            return this.sender.payload.equals(((PayloadReaper) obj).sender.payload);
        }
        return false;
    }

    public String getUuid() {
        return this.sender.getPayload().getUuid();
    }
}
