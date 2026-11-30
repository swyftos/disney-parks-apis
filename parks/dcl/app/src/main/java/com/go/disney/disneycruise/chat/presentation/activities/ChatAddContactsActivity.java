package com.go.disney.disneycruise.chat.presentation.activities;

import android.os.Bundle;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatAddContactsFragment;

/* JADX INFO: loaded from: classes5.dex */
public class ChatAddContactsActivity extends DclChatActivity {
    @Override // com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setForAuthenticatedUserOnly(true);
        addFragment(ChatAddContactsFragment.newInstance());
        setupHeader(getString(R$string.chat_add_contacts_header_title));
    }
}
