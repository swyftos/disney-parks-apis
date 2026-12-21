package com.disney.messaging.mobile.android.lib.model.inbox;

import com.disney.messaging.mobile.android.lib.model.Paginable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
