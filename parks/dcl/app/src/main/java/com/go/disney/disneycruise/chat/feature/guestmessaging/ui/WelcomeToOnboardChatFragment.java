package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$layout;

/* JADX INFO: loaded from: classes5.dex */
public class WelcomeToOnboardChatFragment extends DclFragment {
    public static WelcomeToOnboardChatFragment newInstance() {
        return new WelcomeToOnboardChatFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_welcome_to_onboard_chat, container, false);
    }
}
