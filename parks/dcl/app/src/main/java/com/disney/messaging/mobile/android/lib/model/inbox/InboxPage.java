package com.disney.messaging.mobile.android.lib.model.inbox;

import com.disney.messaging.mobile.android.lib.model.Paginable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class InboxPage implements Paginable<InboxMessageHeader> {
    private boolean hasMoreRecords;
    private List<InboxMessageHeader> records;

    @Override // com.disney.messaging.mobile.android.lib.model.Paginable
    public boolean hasMore() {
        return this.hasMoreRecords;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.Paginable
    public List<InboxMessageHeader> getMessagesHeaders() {
        return this.records;
    }
}
