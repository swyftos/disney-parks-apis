package com.disney.messaging.mobile.android.lib.model.guest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Subscription {
    private boolean enabled;
    private String recipientListId;
    private long subscriptionDate;

    public String getRecipientListId() {
        return this.recipientListId;
    }

    public void setRecipientListId(String str) {
        this.recipientListId = str;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setSubscriptionDate(long j) {
        this.subscriptionDate = j;
    }
}
