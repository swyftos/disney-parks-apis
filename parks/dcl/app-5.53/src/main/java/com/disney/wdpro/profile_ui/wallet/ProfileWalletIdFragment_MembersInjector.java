package com.disney.wdpro.profile_ui.wallet;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileWalletIdFragment_MembersInjector implements MembersInjector<ProfileWalletIdFragment> {
    public static void injectWalletUIManager(ProfileWalletIdFragment profileWalletIdFragment, WalletUIWebManager walletUIWebManager) {
        profileWalletIdFragment.walletUIManager = walletUIWebManager;
    }

    public static void injectProfileConfiguration(ProfileWalletIdFragment profileWalletIdFragment, ProfileConfiguration profileConfiguration) {
        profileWalletIdFragment.profileConfiguration = profileConfiguration;
    }
}
