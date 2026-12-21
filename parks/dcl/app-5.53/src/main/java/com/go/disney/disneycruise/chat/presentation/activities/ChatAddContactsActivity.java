package com.go.disney.disneycruise.chat.presentation.activities;

import android.os.Bundle;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatAddContactsFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatAddContactsActivity extends DclChatActivity {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity, com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setForAuthenticatedUserOnly(true);
        addFragment(ChatAddContactsFragment.newInstance());
        setupHeader(getString(R$string.chat_add_contacts_header_title));
    }
}
