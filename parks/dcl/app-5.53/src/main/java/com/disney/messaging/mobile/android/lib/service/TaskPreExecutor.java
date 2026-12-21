package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.webService.session.NoSessionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class TaskPreExecutor {
    private boolean isGuestAvailable;
    private GuestSessionService sessionService;
    private TaskExecutor taskExecutor;

    public TaskPreExecutor(TaskExecutor taskExecutor, GuestSessionService guestSessionService) {
        this.taskExecutor = taskExecutor;
        this.sessionService = guestSessionService;
    }

    public synchronized void runTask(Task task) {
        this.taskExecutor.runTask(task);
    }

    public synchronized void runGuestTask(Task task) {
        if (!this.sessionService.hasSelectedGuest()) {
            throw new NoSessionException();
        }
        runTask(task);
    }

    public synchronized void runGuestSelectionTask(final String str, Callback<Guest> callback) {
        this.isGuestAvailable = true;
        runTask(new Task<Guest>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.service.TaskPreExecutor.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Guest execute() {
                try {
                    return TaskPreExecutor.this.sessionService.selectGuest(str);
                } catch (RuntimeException e) {
                    TaskPreExecutor.this.isGuestAvailable = false;
                    throw e;
                }
            }
        });
    }
}
