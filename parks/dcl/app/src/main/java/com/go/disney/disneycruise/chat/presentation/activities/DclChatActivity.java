package com.go.disney.disneycruise.chat.presentation.activities;

import android.os.Bundle;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DclChatActivity extends DclOnBoardActivity {

    @Inject
    WorkManager workManager;

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((ChatComponentProvider) getApplication()).getChatComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        executeChatWorker();
    }

    private void executeChatWorker() {
        this.workManager.enqueue(OneTimeWorkRequest.from(ChatWorker.class));
    }
}
