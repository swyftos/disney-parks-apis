package com.go.disney.disneycruise.athome.presenter;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.manager.LoginProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class LoginCancelPlugin implements LoginProvider {
    ProfileManager profileManager;

    @Override // com.go.disney.disneycruise.athome.manager.LoginProvider
    public NavigationEntry getSignInCancelNavigationEntry(Context context) {
        ProfileManager profileManager = ((AtHomeComponentProvider) context.getApplicationContext()).getAtHomeComponent().getProfileComponent().getProfileManager();
        this.profileManager = profileManager;
        profileManager.logoutUser();
        return new IntentNavigationEntry.Builder(context.getApplicationContext().getPackageManager().getLaunchIntentForPackage(context.getApplicationContext().getPackageName())).clearStack().build();
    }
}
