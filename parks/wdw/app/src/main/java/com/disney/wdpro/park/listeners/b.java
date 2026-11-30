package com.disney.wdpro.park.listeners;

import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;

/* JADX INFO: loaded from: classes22.dex */
public class b implements OAuthListener {
    private final q mobileAdobeCampaignHelper;

    public b(q qVar) {
        this.mobileAdobeCampaignHelper = qVar;
    }

    public void onLogin() {
    }

    public void onLogout() {
        this.mobileAdobeCampaignHelper.z();
    }

    public void onLogoutFromCurrentApp() {
        this.mobileAdobeCampaignHelper.z();
    }

    public void onNewUserData() {
    }

    public void showSignIn() {
    }
}
