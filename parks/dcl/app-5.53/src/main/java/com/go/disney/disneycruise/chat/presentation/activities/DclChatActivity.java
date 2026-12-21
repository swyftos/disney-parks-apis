package com.go.disney.disneycruise.chat.presentation.activities;

import android.os.Bundle;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DclChatActivity extends DclOnBoardActivity {

    @Inject
    WorkManager workManager;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyWhiteStatusBar();
        ((ChatComponentProvider) getApplication()).getChatComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        executeChatWorker();
    }

    private void executeChatWorker() {
        this.workManager.enqueue(OneTimeWorkRequest.from(ChatWorker.class));
    }
}
