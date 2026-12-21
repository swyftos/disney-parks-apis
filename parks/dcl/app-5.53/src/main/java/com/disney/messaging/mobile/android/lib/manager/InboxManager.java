package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessage;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxPage;
import com.disney.messaging.mobile.android.lib.service.InboxService;
import com.disney.messaging.mobile.android.lib.service.Task;
import com.disney.messaging.mobile.android.lib.service.TaskPreExecutor;
import com.disney.messaging.mobile.android.lib.util.UmLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InboxManager implements UmInboxManager {
    private InboxService inboxService;
    private TaskPreExecutor taskExecutor;

    public InboxManager(TaskPreExecutor taskPreExecutor, InboxService inboxService) {
        this.taskExecutor = taskPreExecutor;
        this.inboxService = inboxService;
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void fetchInboxList(final int i, Callback<InboxPage> callback) {
        UmLog.apiCall("fetchInboxList", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<InboxPage>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public InboxPage execute() {
                return InboxManager.this.inboxService.getList(i);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void fetchInboxList(final String str, final int i, Callback<InboxPage> callback) {
        UmLog.apiCall("fetchInboxList", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<InboxPage>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public InboxPage execute() {
                return InboxManager.this.inboxService.getList(str, i);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void fetchItemDetails(final String str, Callback<InboxMessage> callback) {
        UmLog.apiCall("fetchItemDetails", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<InboxMessage>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public InboxMessage execute() {
                return InboxManager.this.inboxService.getItemDetail(str);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void fetchItemDetails(final String str, final String str2, Callback<InboxMessage> callback) {
        UmLog.apiCall("fetchItemDetails", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<InboxMessage>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public InboxMessage execute() {
                return InboxManager.this.inboxService.getItemDetail(str, str2);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void deleteMessage(final String str, Callback<Void> callback) {
        UmLog.apiCall("deleteMessage", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.7
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.deleteMessage(str);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void deleteMessage(final String str, final String str2, Callback<Void> callback) {
        UmLog.apiCall("deleteMessage", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.8
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.deleteMessage(str, str2);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void deleteMessages(final Iterable<String> iterable, Callback<Void> callback) {
        UmLog.apiCall("deleteMessages", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.9
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.deleteMessages(iterable);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void deleteMessages(final String str, final Iterable<String> iterable, Callback<Void> callback) {
        UmLog.apiCall("deleteMessages", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.10
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.deleteMessages(str, iterable);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void markMessage(final String str, final boolean z, Callback<Void> callback) {
        UmLog.apiCall("markMessage", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.11
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.markMessage(str, z);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void markMessage(final String str, final String str2, final boolean z, Callback<Void> callback) {
        UmLog.apiCall("markMessage", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.12
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.markMessage(str, str2, z);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void markMessages(final Iterable<String> iterable, final boolean z, Callback<Void> callback) {
        UmLog.apiCall("markMessages", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.13
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.markMessages(iterable, z);
                return null;
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmInboxManager
    public void markMessages(final String str, final Iterable<String> iterable, final boolean z, Callback<Void> callback) {
        UmLog.apiCall("markMessages", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.InboxManager.14
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                InboxManager.this.inboxService.markMessages(str, iterable, z);
                return null;
            }
        });
    }
}
