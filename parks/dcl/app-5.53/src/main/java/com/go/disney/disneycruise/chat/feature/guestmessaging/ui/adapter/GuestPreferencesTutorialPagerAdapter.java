package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.ChangePreferencesLaterFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.WelcomeToOnboardChatFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GuestPreferencesTutorialPagerAdapter extends FragmentStatePagerAdapter {
    public int getCount() {
        return 3;
    }

    public int getItemPosition(Object object) {
        return -2;
    }

    public GuestPreferencesTutorialPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public Fragment getItem(int position) {
        if (position == 1) {
            return PreferenceCenterTutorialFragment.newInstance();
        }
        if (position == 2) {
            return ChangePreferencesLaterFragment.newInstance();
        }
        return WelcomeToOnboardChatFragment.newInstance();
    }
}
