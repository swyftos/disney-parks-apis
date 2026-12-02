package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface UmListManager {
    void fetchListDataFiltered(UMListSearchFilter uMListSearchFilter, Callback<BuListPage> callback);

    void fetchListsById(String str, Callback<BuList> callback);
}
