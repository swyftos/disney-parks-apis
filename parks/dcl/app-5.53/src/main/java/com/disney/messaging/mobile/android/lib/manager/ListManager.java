package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import com.disney.messaging.mobile.android.lib.service.ListService;
import com.disney.messaging.mobile.android.lib.service.Task;
import com.disney.messaging.mobile.android.lib.service.TaskPreExecutor;
import com.disney.messaging.mobile.android.lib.util.UmLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ListManager implements UmListManager {
    private ListService listService;
    private TaskPreExecutor taskExecutor;

    public ListManager(TaskPreExecutor taskPreExecutor, ListService listService) {
        this.taskExecutor = taskPreExecutor;
        this.listService = listService;
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmListManager
    public void fetchListsById(final String str, Callback<BuList> callback) {
        UmLog.apiCall("fetchListsById", new Object[0]);
        this.taskExecutor.runTask(new Task<BuList>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.ListManager.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public BuList execute() {
                return ListManager.this.listService.getListById(str);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmListManager
    public void fetchListDataFiltered(final UMListSearchFilter uMListSearchFilter, Callback<BuListPage> callback) {
        UmLog.apiCall("fetchListDataFiltered filter", new Object[0]);
        this.taskExecutor.runTask(new Task<BuListPage>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.ListManager.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public BuListPage execute() {
                return ListManager.this.listService.getFilteredList(uMListSearchFilter);
            }
        });
    }
}
