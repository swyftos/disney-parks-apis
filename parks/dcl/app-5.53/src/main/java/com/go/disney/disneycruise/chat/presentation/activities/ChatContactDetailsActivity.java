package com.go.disney.disneycruise.chat.presentation.activities;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatContactDetailsFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatGroupContactDetailsFragment;
import com.google.common.base.Preconditions;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactDetailsActivity extends DclChatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        Fragment fragmentNewInstance;
        super.onCreate(savedInstanceState);
        applyWhiteStatusBar();
        applyTopSystemBarInset();
        setForAuthenticatedUserOnly(true);
        if (getIntent().getExtras() != null) {
            String str = (String) Preconditions.checkNotNull(getIntent().getExtras().getString("chatId"), "chatId can not be null");
            if (Message.Type.chat.name().equals((String) Preconditions.checkNotNull(getIntent().getExtras().getString("conversationType"), "conversationType can not be null"))) {
                fragmentNewInstance = ChatContactDetailsFragment.newInstance(str);
            } else {
                fragmentNewInstance = ChatGroupContactDetailsFragment.newInstance(str);
            }
            addFragment(fragmentNewInstance);
        }
    }
}
