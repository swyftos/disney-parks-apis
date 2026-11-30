package com.disney.wdpro.park;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.shdr.deeplink.AppLinkDispatcherActivity;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.NetworkStateUtils;
import com.disney.wdpro.support.util.Utils;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import dagger.Lazy;
import java.io.IOException;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class ParkActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String PRIVACY_POLICY = "privacyPolicy";
    private boolean acceptPrivacyPolicy;
    private final ACPUtils acpUtils;
    protected final ACPAPIClient acpapiClient;
    private final Lazy analyticsHelper;
    private AppConfiguration appConfiguration;
    private final AuthenticationManager authenticationManager;
    private final Set<Class<? extends BaseActivity>> excludedClassSet;
    private boolean isSensorToggleOff;
    private MobileNetworkChangeReceiver networkChangeReceiver;
    private final ShareServiceManager shareServiceManager;
    private int activityStartCount = 0;
    private boolean lastNetWorkAvailable = false;

    class MobileNetworkChangeReceiver extends BroadcastReceiver {
        private final Activity activity;

        public MobileNetworkChangeReceiver(Activity activity) {
            this.activity = activity;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            if (NetworkStateUtils.INSTANCE.checkNetworkAvailable(context)) {
                MulanBanner.dismissCurrentBanner();
                ParkActivityLifecycleCallbacks.this.lastNetWorkAvailable = true;
            } else if (ParkActivityLifecycleCallbacks.this.lastNetWorkAvailable) {
                ParkActivityLifecycleCallbacks.this.showNetworkErrorBanner(this.activity);
                ParkActivityLifecycleCallbacks.this.lastNetWorkAvailable = false;
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$0sNuILqGb_Yp2SQGlDZbTEZSeYc(ParkActivityLifecycleCallbacks parkActivityLifecycleCallbacks) {
        parkActivityLifecycleCallbacks.getClass();
        try {
            parkActivityLifecycleCallbacks.authenticationManager.handleTokenStatus();
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    @Inject
    public ParkActivityLifecycleCallbacks(Lazy lazy, AppConfiguration appConfiguration, Set<Class<? extends BaseActivity>> set, ACPAPIClient aCPAPIClient, ACPUtils aCPUtils, AuthenticationManager authenticationManager, ShareServiceManager shareServiceManager) {
        this.analyticsHelper = lazy;
        this.appConfiguration = appConfiguration;
        this.excludedClassSet = set;
        this.acpapiClient = aCPAPIClient;
        this.acpUtils = aCPUtils;
        this.shareServiceManager = shareServiceManager;
        this.authenticationManager = authenticationManager;
    }

    private void persistenceSecurityToggle(Context context) {
        this.isSensorToggleOff = this.acpUtils.isSensorToggleOff();
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean("sensorsToggleOffKey", this.isSensorToggleOff).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showNetworkErrorBanner(Activity activity) {
        try {
            MulanBanner.fromNetworkError((FragmentActivity) activity).cancelable().show();
        } catch (ClassCastException unused) {
            Toast.makeText(activity, activity.getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), 1).show();
        }
    }

    private void validateTokenLogic() {
        if (this.authenticationManager.isUserAuthenticated()) {
            new Thread(new Runnable() { // from class: com.disney.wdpro.park.ParkActivityLifecycleCallbacks$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ParkActivityLifecycleCallbacks.$r8$lambda$0sNuILqGb_Yp2SQGlDZbTEZSeYc(this.f$0);
                }
            }).start();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        persistenceSecurityToggle(activity.getApplicationContext());
        if ((activity instanceof SplashActivity) && (this.activityStartCount == 0 || activity.isTaskRoot())) {
            ParkApplication.INSTANCE.getInstance().setKilled(false);
        }
        if (((activity instanceof AppLinkDispatcherActivity) || (activity instanceof DeepLinkDispatcherActivity)) && (this.activityStartCount == 0 || activity.isTaskRoot())) {
            ParkApplication.INSTANCE.getInstance().setKilled(false);
        }
        if (ParkApplication.INSTANCE.getInstance().getIsKilled()) {
            Utils.restartApp(activity, SplashActivity.class);
        } else {
            if (this.isSensorToggleOff) {
                return;
            }
            ((AnalyticsHelper) this.analyticsHelper.get()).init(activity.getApplication());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        MobileNetworkChangeReceiver mobileNetworkChangeReceiver;
        try {
            ((AnalyticsHelper) this.analyticsHelper.get()).lifecyclePause();
            if (!this.excludedClassSet.contains(activity.getClass()) && (mobileNetworkChangeReceiver = this.networkChangeReceiver) != null) {
                activity.unregisterReceiver(mobileNetworkChangeReceiver);
            }
            MulanBanner.dismissCurrentBanner();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (LanguageChangeManager.INSTANCE.isSystemLanguageChanged(activity)) {
            Utils.restartApp(activity, SplashActivity.class);
            return;
        }
        boolean z = SharedPreferenceUtility.getBoolean(activity, "privacyPolicy", false);
        this.acceptPrivacyPolicy = z;
        if (!this.isSensorToggleOff && z && (activity instanceof SplashActivity)) {
            ((AnalyticsHelper) this.analyticsHelper.get()).init(activity.getApplication());
        }
        ((AnalyticsHelper) this.analyticsHelper.get()).lifecycleStart(activity.getApplication());
        if (this.acceptPrivacyPolicy && ((ParkApplication) activity.getApplication()).getIsDatabaseInitialized() && !(activity instanceof FinderActivity) && !(activity instanceof FinderDetailsActivity)) {
            requestSync(activity);
        }
        if (this.excludedClassSet.contains(activity.getClass())) {
            return;
        }
        this.networkChangeReceiver = new MobileNetworkChangeReceiver(activity);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (AndroidVersionUtil.isTiramisuOrAbove()) {
            activity.registerReceiver(this.networkChangeReceiver, intentFilter, 4);
        } else {
            activity.registerReceiver(this.networkChangeReceiver, intentFilter);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.activityStartCount + 1;
        this.activityStartCount = i;
        if (this.acceptPrivacyPolicy && i == 1 && !(activity instanceof SplashActivity)) {
            this.acpapiClient.retrieveACP();
            this.shareServiceManager.callShareConfigsService();
        }
        if (this.activityStartCount == 1) {
            validateTokenLogic();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.activityStartCount--;
    }

    public void requestSync(Activity activity) {
        Account[] accountsByType = AccountManager.get(activity.getApplicationContext()).getAccountsByType(activity.getPackageName());
        if (accountsByType.length > 0) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", true);
            bundle.putBoolean("expedited", true);
            ContentResolver.requestSync(accountsByType[0], this.appConfiguration.getContentAuthority(), bundle);
        }
    }
}
