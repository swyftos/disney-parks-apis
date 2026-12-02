package com.disney.messaging.mobile.android.lib.model.list;

import com.disney.messaging.mobile.android.lib.model.Paginable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class BuListPage implements Paginable<BuList> {
    private boolean hasMoreRecords;
    private List<BuList> records;

    public List<BuList> getLists() {
        return this.records;
    }

    public void setLists(List<BuList> list) {
        this.records = list;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.Paginable
    public boolean hasMore() {
        return this.hasMoreRecords;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.Paginable
    public List<BuList> getMessagesHeaders() {
        return getLists();
    }
}
