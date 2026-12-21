package com.disney.cruise.disneycruise;

import android.content.Intent;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DclApplication extends DclBaseApplication {
    private static DclApplication instance;

    public static DclApplication getInstance() {
        return instance;
    }

    @Override // com.disney.cruise.disneycruise.DclBaseApplication, android.app.Application
    public void onCreate() {
        instance = this;
        super.onCreate();
    }

    @Override // com.disney.cruise.disneycruise.DclBaseApplication
    protected Intent createSettingsIntent() {
        return new Intent();
    }

    @Override // com.disney.cruise.disneycruise.DclBaseApplication
    void clearData() {
        final ChatSyncManager chatSyncManagerProvideChatManager = this.chatComponent.provideChatManager();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.disney.cruise.disneycruise.DclApplication$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$clearData$0(chatSyncManagerProvideChatManager);
            }
        });
        clearPreferences();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearData$0(ChatSyncManager chatSyncManager) {
        chatSyncManager.closeOFConnection();
        clearDatabases();
    }
}
