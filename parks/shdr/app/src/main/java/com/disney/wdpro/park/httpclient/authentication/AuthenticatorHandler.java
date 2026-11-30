package com.disney.wdpro.park.httpclient.authentication;

import android.accounts.Account;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridLoginActivity;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.park.ParkApplication;
import com.disney.wdpro.park.settings.Environment;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.util.Utils;
import com.google.common.collect.Maps;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AuthenticatorHandler implements AuthenticatorListener {
    public static final String SIGN_IN_STICKY_EVENT = "com.disney.wdpro.httpclient.authentication.signInEvent";
    private static final long SYNC_FREQUENCY = 180;
    private ACPUtils acpUtils;
    private final AppConfiguration appConfiguration;
    private final StickyEventBus bus;
    private Context context;
    private Dialog currentLogoutDialog;
    private final Object dialogLock = new Object();
    private Settings<?> settings;

    public static /* synthetic */ void $r8$lambda$G9fbOGeAvlt4o7rShW1P_P6fKJI(AuthenticatorHandler authenticatorHandler, String str) {
        authenticatorHandler.getClass();
        HybridLoginManager.INSTANCE.setLogoutReminderShow(true);
        Activity activityCurrentActivity = ActivityManager.getInstance().currentActivity();
        if (str == null) {
            return;
        }
        if ((activityCurrentActivity == null || activityCurrentActivity.isFinishing()) && (!(activityCurrentActivity instanceof HybridWebViewActivity) || (activityCurrentActivity = ActivityManager.getInstance().getTopActivity(HybridWebViewActivity.class)) == null)) {
            return;
        }
        synchronized (authenticatorHandler.dialogLock) {
            Dialog dialog = authenticatorHandler.currentLogoutDialog;
            if (dialog != null && dialog.isShowing()) {
                authenticatorHandler.currentLogoutDialog.dismiss();
            }
            try {
                ParkApplication.getInstance().analyticsHelper.trackEvent("popup_view", Maps.immutableEntry("screen_type", "login"), Maps.immutableEntry("page_name", "content/homepage"), Maps.immutableEntry("popup_name", EasyLoginConstants.LOGIN_LIMITATION));
                authenticatorHandler.currentLogoutDialog = new MulanStyleDialog.Builder(activityCurrentActivity).setMulanTitle(authenticatorHandler.acpUtils.getEasyLoginReminder().getTitle()).setMulanMessage(str).setMulanCancelable(false).setPositiveButton(authenticatorHandler.acpUtils.getEasyLoginReminder().getConfirm()).setNegativeButton(authenticatorHandler.acpUtils.getEasyLoginReminder().getCancel()).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.httpclient.authentication.AuthenticatorHandler.1
                    @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                    public void onCancelTextClick() {
                    }

                    @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                    public void onNegativeButtonClick() {
                        ParkApplication.getInstance().analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "login"), Maps.immutableEntry("page_name", "content/homepage"), Maps.immutableEntry("popup_name", EasyLoginConstants.LOGIN_LIMITATION), Maps.immutableEntry("cta_name", "cancel"));
                        HybridLoginManager.INSTANCE.setLogoutReminderShow(false);
                    }

                    @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                    public void onPositiveButtonClick() {
                        ParkApplication.getInstance().analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "login"), Maps.immutableEntry("page_name", "content/homepage"), Maps.immutableEntry("popup_name", EasyLoginConstants.LOGIN_LIMITATION), Maps.immutableEntry("cta_name", EasyLoginConstants.RE_LOGIN));
                        HybridLoginManager.INSTANCE.setLogoutReminderShow(false);
                        AuthenticatorHandler.this.showSignIn(false);
                    }
                }).showDialog();
            } catch (Exception e) {
                e.printStackTrace();
                authenticatorHandler.currentLogoutDialog = null;
            }
        }
    }

    @Inject
    public AuthenticatorHandler(StickyEventBus stickyEventBus, AppConfiguration appConfiguration, Context context, ACPUtils aCPUtils, Settings<?> settings) {
        this.bus = stickyEventBus;
        this.appConfiguration = appConfiguration;
        this.context = context;
        this.acpUtils = aCPUtils;
        this.settings = settings;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public String getClientId() {
        return this.acpUtils.getClientIdConfig().getProfile();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public String getGuestToken(boolean z) {
        if (z || !HybridLoginManager.INSTANCE.getInstance().shouldRefreshNativeToken(this.context)) {
            return SharedPreferenceUtility.getString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, "");
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public boolean isAcceptPrivacyPolicy() {
        return SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public boolean isReminderShow() {
        return HybridLoginManager.INSTANCE.isLogoutReminderShow();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onCreateAccount(Account account) {
        ContentResolver.setIsSyncable(account, this.appConfiguration.getContentAuthority(), 1);
        ContentResolver.setSyncAutomatically(account, this.appConfiguration.getContentAuthority(), true);
        ContentResolver.addPeriodicSync(account, this.appConfiguration.getContentAuthority(), new Bundle(), SYNC_FREQUENCY);
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", true);
        bundle.putBoolean("expedited", true);
        ContentResolver.requestSync(account, this.appConfiguration.getContentAuthority(), bundle);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onLogout() {
        HybridLoginManager.INSTANCE.getInstance().clearTokenAndTtl(this.context);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void saveGuestToken(String str) {
        SharedPreferenceUtility.putString(this.context, HybridWebViewActivity.SP_ACCESS_TOKEN_KEY, str);
        SharedPreferenceUtility.putLong(this.context, HybridWebViewActivity.SP_TOKEN_START_TIME_KEY, System.currentTimeMillis());
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showLogoutReminder(final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.park.httpclient.authentication.AuthenticatorHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AuthenticatorHandler.$r8$lambda$G9fbOGeAvlt4o7rShW1P_P6fKJI(this.f$0, str);
            }
        });
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showSignIn(boolean z) {
        Environment environment = this.settings.getEnvironment();
        String str = environment.isSimplifiedChinese() ? "zh-cn" : "en";
        ActivityManager.getInstance().currentActivity().startActivityForResult(HybridLoginActivity.INSTANCE.createIntent(this.context, this.settings.getEnvironmentName().equalsIgnoreCase("dev") ? String.format(environment.getLoginHybridUrl(), this.settings.getDdpPrefixInUrl(), str, "SHDR_APP_Android", "API_GW") : String.format(environment.getLoginHybridUrl(), str, "SHDR_APP_Android", "API_GW"), "API_GW"), BaseActivity.REQUEST_SIGNIN.intValue());
    }
}
