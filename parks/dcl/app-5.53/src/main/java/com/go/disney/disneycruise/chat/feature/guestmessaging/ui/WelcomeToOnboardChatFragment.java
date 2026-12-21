package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.chat.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class WelcomeToOnboardChatFragment extends DclFragment {
    public static WelcomeToOnboardChatFragment newInstance() {
        return new WelcomeToOnboardChatFragment();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_welcome_to_onboard_chat, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof DclBaseActivity) {
            getActivity().applyWhiteStatusBar();
        }
    }
}
