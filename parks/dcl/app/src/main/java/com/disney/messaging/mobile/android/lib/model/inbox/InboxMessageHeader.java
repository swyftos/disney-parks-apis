package com.disney.messaging.mobile.android.lib.model.inbox;

import android.text.format.DateUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
