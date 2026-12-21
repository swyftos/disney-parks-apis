package com.disney.messaging.mobile.android.lib.model.inbox;

import android.text.format.DateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxMessageHeader {
    private String dateReceived;
    private Flags flags;
    private String id;
    private String sender;
    private String subject;

    public String getId() {
        return this.id;
    }

    public String getSender() {
        return this.sender;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getDateReceived() {
        return this.dateReceived;
    }

    public CharSequence getRelativeTimeSpan() {
        String dateReceived = getDateReceived();
        if (dateReceived != null) {
            return DateUtils.getRelativeTimeSpanString(Long.parseLong(dateReceived));
        }
        return null;
    }

    public boolean isRead() {
        return this.flags.isRead();
    }

    public void markAsRead() {
        this.flags.setRead(true);
    }

    public void markAsUnread() {
        this.flags.setRead(false);
    }

    public void markAs(boolean z) {
        if (z) {
            markAsRead();
        } else {
            markAsUnread();
        }
    }
}
