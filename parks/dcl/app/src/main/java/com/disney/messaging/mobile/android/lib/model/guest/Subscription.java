package com.disney.messaging.mobile.android.lib.model.guest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
