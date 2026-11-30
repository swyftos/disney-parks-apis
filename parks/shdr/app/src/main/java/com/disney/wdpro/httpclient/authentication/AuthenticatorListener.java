package com.disney.wdpro.httpclient.authentication;

import android.accounts.Account;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface AuthenticatorListener {
    String getClientId();

    String getGuestToken(boolean z);

    boolean isAcceptPrivacyPolicy();

    boolean isReminderShow();

    void onCreateAccount(Account account);

    void onLogout();

    void saveGuestToken(String str);

    void showLogoutReminder(String str);

    void showSignIn(boolean z);
}
