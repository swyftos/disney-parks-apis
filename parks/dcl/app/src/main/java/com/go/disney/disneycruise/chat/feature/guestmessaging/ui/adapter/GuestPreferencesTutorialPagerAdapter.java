package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.ChangePreferencesLaterFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.WelcomeToOnboardChatFragment;

/* JADX INFO: loaded from: classes5.dex */
public class GuestPreferencesTutorialPagerAdapter extends FragmentStatePagerAdapter {
    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    public GuestPreferencesTutorialPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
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
