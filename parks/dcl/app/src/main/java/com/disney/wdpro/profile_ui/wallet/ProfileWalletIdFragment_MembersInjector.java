package com.disney.wdpro.profile_ui.wallet;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ProfileWalletIdFragment_MembersInjector implements MembersInjector<ProfileWalletIdFragment> {
    public static void injectWalletUIManager(ProfileWalletIdFragment profileWalletIdFragment, WalletUIWebManager walletUIWebManager) {
        profileWalletIdFragment.walletUIManager = walletUIWebManager;
    }

    public static void injectProfileConfiguration(ProfileWalletIdFragment profileWalletIdFragment, ProfileConfiguration profileConfiguration) {
        profileWalletIdFragment.profileConfiguration = profileConfiguration;
    }
}
