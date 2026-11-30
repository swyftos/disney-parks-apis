package com.disney.wdpro.park.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import cn.jpush.android.api.JPushInterface;
import com.disney.shdr.geo_location.GeoLocationConfiguration;
import com.disney.shdr.geo_location.GeoLocationServiceEnvironment;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.shdr.geo_location.GeofenceEventsListener;
import com.disney.shdr.geo_location.service.GeofencingTask;
import com.disney.shdr.geo_location.service.POIApiClient;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodsManager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.monitor.AnalyticsTimeTracker;
import com.disney.wdpro.commons.monitor.BatteryLevelMonitor;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.fragments.BaymaxFinderListener;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.CouponPaymentResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.hybrid_framework.ui.util.BannerUtil;
import com.disney.wdpro.message_center.di.MessageCenterComponentProvider;
import com.disney.wdpro.message_center.service.manager.MessageCenterManager;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;
import com.disney.wdpro.park.BaymaxFinderDeepLinkAction;
import com.disney.wdpro.park.NavigationEntriesProvider;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.dashboard.DashboardConstants;
import com.disney.wdpro.park.finder.BaymaxDeepLinkHandler;
import com.disney.wdpro.park.finder.FinderTabFragment;
import com.disney.wdpro.park.home.HomePageFragment;
import com.disney.wdpro.park.manager.ResourceDownloader;
import com.disney.wdpro.park.manager.SplashAnimationManager;
import com.disney.wdpro.park.settings.ParkConstants;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.park.splash.SplashAnimationHelper;
import com.disney.wdpro.park.splash.SplashHelper;
import com.disney.wdpro.payment_ui_lib.PaymentConfiguration;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.shdr.deeplink.AppLinkApiImpl;
import com.disney.wdpro.shdr.deeplink.AppLinkUtils;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkDelegate;
import com.disney.wdpro.shdr.push_lib.TagAliasOperatorHelper;
import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.persistence.PersistenceManager;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.LogcatHelper;
import com.disney.wdpro.support.util.NetworkChangeReceiver;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.squareup.otto.Subscribe;
import dagger.Lazy;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderActivity extends BaseActivity implements BaymaxFinderListener, BaymaxFinderDeepLinkAction, HybridCommonAction, PaymentPopupFragment.PaymentPopupAction {
    private static final String CATEGORY_CODE = "categoryCode";
    private static String DATE_FORMAT = "yyyy-MM-dd";
    private static String DEFAULT_DATE = "2021-1-1";
    public static final String EXTRA_TAB_POSITION = "TAB_POSITION";
    private static final String FACILITY_ID_LIST = "facilityIdList";
    private static final String FACILITY_NAME_LIST = "facilityNameList";
    private static final String KEY_IS_SIGN_IN_MODE = "isSignInMode";
    private static final String ON_PROPERTY_TAG = "onProperty";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String PRELOAD_PARAM = "?preload=android";
    private static final String SBP_NEED_CHECK_LAST_SELECTION = "sbpNeedCheckLastSelection";

    @Inject
    protected ACPUtils acpUtils;

    @Inject
    protected ACPAPIClient acpapiClient;

    @Inject
    protected AnalyticsTimeTracker analyticsTimeTracker;
    private AnimatedImageView animatedImageView;

    @Inject
    protected AppConfiguration appConfig;
    private PaymentType currentPaymentType;

    @Inject
    protected DeepLinkDelegate deepLinkDelegate;
    private DownloadManager downloadManager;

    @Inject
    protected Lazy finderDeepLinkHandler;

    @Inject
    protected GeoLocationConfiguration geoLocationConfiguration;

    @Inject
    protected GeoLocationServiceEnvironment geoLocationServiceEnvironment;

    @Inject
    protected GeoLocationUtil geoLocationUtil;

    @Inject
    HybridNavigationEntriesProvider hybridNavigationEntriesProvider;
    private boolean isSignInMode;
    private MessageCenterManager messageCenterManager;

    @Inject
    protected NavigationEntriesProvider navigationEntriesProvider;
    private NetworkChangeReceiver networkChangeReceiver;

    @Inject
    PaymentConfiguration paymentConfiguration;

    @Inject
    protected Map<PaymentType, PaymentTypeRes> paymentTypeResMap;

    @Inject
    PersistenceManager persistenceManager;

    @Inject
    protected POIApiClient poiApiClient;
    private PreloadTask preloadTask;
    private ProductInfoModel productInfo;
    private ProgressDialog progressDialog;

    @Inject
    protected PushManager pushManager;

    @Inject
    ResourceDownloader resourceDownloader;

    @Inject
    protected Settings<?> settings;

    @Inject
    protected ShareServiceManager shareServiceManager;

    @Inject
    protected AppLinkApiImpl smsAppLinkApi;

    @Inject
    protected SplashAnimationHelper splashAnimationHelper;

    @Inject
    protected SplashAnimationManager splashAnimationManager;
    private ArrayList<PaymentType> supportedPaymentTypes;

    @Inject
    protected SyncFacilityViewModel syncFacilityViewModel;
    private FinderTabFragment tabFragment;

    @Inject
    protected Time time;
    private AlertDialog upgradeDialog;

    @Inject
    protected Vendomatic vendomatic;

    @Inject
    protected ZootopiaZidInfoManager zootopiaZidInfoManager;
    private long lastLaunchTAndCTime = 0;
    private long lastLaunchPaymentTime = 0;
    private long lastLaunchLoginTime = 0;
    private final PermissionChecker permissionChecker = new DoubleChecker();
    private boolean lastOnPropertyStatus = false;
    private AtomicBoolean isFetchingConfiguration = new AtomicBoolean(false);
    private int acceptedPrivacyPolicyVersion = 0;
    private long downloadId = 0;
    private int tabCurrentIndex = 0;
    private BroadcastReceiver onCompleteReceiver = new BroadcastReceiver() { // from class: com.disney.wdpro.park.activities.FinderActivity.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            if (intent.getLongExtra("extra_download_id", -1L) == FinderActivity.this.downloadId) {
                Utils.installApk(context, FinderActivity.this.downloadManager.getUriForDownloadedFile(FinderActivity.this.downloadId));
                FinderActivity.this.exitApp();
            }
        }
    };

    @NBSInstrumented
    private class PreloadTask extends AsyncTask<Void, Void, Void> {
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ FinderActivity this$0;

        private PreloadTask(FinderActivity finderActivity) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = finderActivity;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voidArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        /* JADX WARN: Type inference failed for: r3v7, types: [android.content.Context, com.disney.wdpro.park.activities.FinderActivity] */
        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Void... voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (isCancelled()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (this.this$0.acpUtils.isHarmonyVisible()) {
                ?? r3 = this.this$0;
                r3.resourceDownloader.downloadResource(r3.getApplicationContext());
            }
            this.this$0.pushManager.syncDeviceInfo();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void $r8$lambda$5NvDhnfmYP_nX9Vz4nh65LyU2vo(FinderActivity finderActivity, DialogInterface dialogInterface, int i) {
        finderActivity.trackForceUpgradePopup(true);
        if (Utils.isHarmonyOS()) {
            Utils.openHuaweiAppMarket(finderActivity);
            finderActivity.exitApp();
            SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            return;
        }
        if (finderActivity.acpUtils.isForceUpgradeByWebsite()) {
            finderActivity.forwardToAppUpgrade(finderActivity);
            finderActivity.exitApp();
        } else {
            String forceUpgradeNotificationTitle = !TextUtils.isEmpty(finderActivity.acpUtils.getForceUpgradeNotificationTitle()) ? finderActivity.acpUtils.getForceUpgradeNotificationTitle() : finderActivity.getString(R.string.force_upgrade_notification_title);
            String forceUpgradeNotificationMessage = !TextUtils.isEmpty(finderActivity.acpUtils.getForceUpgradeNotificationMessage()) ? finderActivity.acpUtils.getForceUpgradeNotificationMessage() : finderActivity.getString(R.string.force_upgrade_notification_message);
            finderActivity.progressDialog.setMessage(!TextUtils.isEmpty(finderActivity.acpUtils.getForceUpgradeLoadingDialogMessage()) ? finderActivity.acpUtils.getForceUpgradeLoadingDialogMessage() : finderActivity.getString(R.string.force_upgrade_loading_dialog_message));
            finderActivity.progressDialog.setCancelable(false);
            finderActivity.progressDialog.show();
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(finderActivity.settings.getConfig().getSelectedEnvironment().toLowerCase().contains("production") ? "https://shdr.cn/apk" : "https://shdr.cn/sapk"));
            request.setTitle(forceUpgradeNotificationTitle);
            request.setDescription(forceUpgradeNotificationMessage);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "shdr-android-app.apk");
            finderActivity.downloadId = finderActivity.downloadManager.enqueue(request);
        }
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static /* synthetic */ boolean $r8$lambda$MqnJDRsDepWXh7UGVgHzO6yilqY(FinderActivity finderActivity) {
        finderActivity.initSharedPreference();
        finderActivity.handlerAcpPrivacyPolicy();
        return false;
    }

    public static /* synthetic */ void $r8$lambda$f59pPv1juRhQO0I600zjNGLEILk(List list) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: $r8$lambda$jsSpH-F9yHeV-dB8-bWHistSnfE, reason: not valid java name */
    public static /* synthetic */ void m2564$r8$lambda$jsSpHF9yHeVdB8bWHistSnfE(FinderActivity finderActivity, int i) {
        finderActivity.tabCurrentIndex = i;
        if (i == 0) {
            SharedPreferenceUtility.putBoolean(finderActivity, "homepageLocationToggle", true);
        } else {
            SharedPreferenceUtility.putBoolean(finderActivity, "homepageLocationToggle", false);
            finderActivity.initGeolocationService();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$vB3_ambrPiLgTy-P7UFS0pBLerM, reason: not valid java name */
    public static /* synthetic */ void m2565$r8$lambda$vB3_ambrPiLgTyP7UFS0pBLerM(List list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoPullDown() {
        FinderTabFragment finderTabFragment = this.tabFragment;
        if (finderTabFragment == null || finderTabFragment.getCurrentFragment() == null || !(this.tabFragment.getCurrentFragment() instanceof HomePageFragment)) {
            return;
        }
        ((HomePageFragment) this.tabFragment.getCurrentFragment()).autoPullDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkClearDataStatus() {
        if (SharedPreferenceUtility.getBoolean(this, HybridActionConstants.CLEAR_DATA_STATUS, false) || !isUserLoggedIn()) {
            return;
        }
        this.authenticationManager.logout();
    }

    private void checkDownloadStatus() {
        int columnIndex;
        Cursor cursorQuery = this.downloadManager.query(new DownloadManager.Query());
        while (cursorQuery != null) {
            try {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    int columnIndex2 = cursorQuery.getColumnIndex("status");
                    if (columnIndex2 != -1 && cursorQuery.getInt(columnIndex2) != 8 && (columnIndex = cursorQuery.getColumnIndex("_id")) != -1) {
                        this.downloadManager.remove(cursorQuery.getLong(columnIndex));
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                    cursorQuery.close();
                    return;
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkLogcatPermission() {
        LogcatHelper.getInstance(getApplicationContext(), this.time).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkPushAndRequestPermission() {
        boolean z = SharedPreferenceUtility.getBoolean(this, Utils.PRIVACY_POLICY, false);
        if (AndroidVersionUtil.isTiramisuOrAbove() && z) {
            requestNotificationPermission();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void clearLocalData() {
        AccessibilityUtil.getInstance(this).setPopupShowUpStatus(false);
        SharedPreferenceUtility.remove(this, RemoteConfig.class.getSimpleName());
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) FinderActivity.class);
    }

    public static Intent createIntent(Context context, String str) {
        Intent intentCreateIntent = createIntent(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean(DashboardConstants.IS_TAB_BAR_DEEP_LINK, true);
        intentCreateIntent.putExtras(bundle);
        try {
            str = URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e).handleException();
        }
        intentCreateIntent.setData(Uri.parse(str));
        return intentCreateIntent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void exitApp() {
        ActivityCompat.finishAffinity(this);
        System.exit(0);
    }

    private void forwardToAppUpgrade(Activity activity) {
        Utils.forwardToAppUpgrade(activity, this.acpUtils.getForceUpgradeUrl());
    }

    private void handleActivityResultOnFragment(int i, int i2, Intent intent) {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).onActivityResult(i, i2, intent);
        } else if (this.tabFragment.getCurrentFragment() instanceof MyPlanRevampFragment) {
            ((MyPlanRevampFragment) this.tabFragment.getCurrentFragment()).onActivityResult(i, i2, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handlerAcpPrivacyPolicy() {
        this.acceptedPrivacyPolicyVersion = SharedPreferenceUtility.getInt(this, Utils.PRIVATE_POLICY_ACP_VERSION, 0);
        if (TncDialog.getAcpTncVersion(this.acpUtils) <= this.acceptedPrivacyPolicyVersion) {
            return;
        }
        SharedPreferenceUtility.putBoolean(this, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean hasLocationPermission() {
        return this.permissionChecker.hasPermission(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION", Permission.ACCESS_COARSE_LOCATION);
    }

    private void homePageAutoPullDownDelay(int i, boolean z, boolean z2) {
        if (z || z2) {
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.park.activities.FinderActivity.7
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    FinderActivity.this.autoPullDown();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, i);
        } else {
            autoPullDown();
        }
    }

    private void initForceUpgradeLogic() {
        RemoteConfig currentInMemoryRemoteConfig;
        Vendomatic vendomatic = this.vendomatic;
        if (vendomatic != null && (currentInMemoryRemoteConfig = vendomatic.getCurrentInMemoryRemoteConfig()) != null && AppVersionUtils.needToForceUpgrade(currentInMemoryRemoteConfig, this.appConfig.getAppVersionCode())) {
            showForceUpgradeDialog();
        }
        checkLogcatPermission();
        if (this.preloadTask == null) {
            PreloadTask preloadTask = new PreloadTask();
            this.preloadTask = preloadTask;
            preloadTask.execute(new Void[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initGeolocationService() {
        if (shouldGeofencingEnabled()) {
            this.geoLocationUtil.initGeolocationService(this, new GeofenceEventsListener() { // from class: com.disney.wdpro.park.activities.FinderActivity.1
                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onEnterGeofence(final String str) {
                    GeoLocationConfiguration geoLocationConfiguration = FinderActivity.this.geoLocationConfiguration;
                    if (geoLocationConfiguration == null || !geoLocationConfiguration.isInParkTestModeEnabled()) {
                        new Thread(new Runnable() { // from class: com.disney.wdpro.park.activities.FinderActivity.1.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    FinderActivity finderActivity = FinderActivity.this;
                                    finderActivity.poiApiClient.enterPOIGeoFence(finderActivity.geoLocationServiceEnvironment.getGeoLocationServiceUrl(), str, JPushInterface.getRegistrationID(FinderActivity.this.getApplicationContext()));
                                } catch (Exception e) {
                                    ExceptionHandler.normal(e).handleException();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }).start();
                    }
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onInParkBounds(boolean z) {
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onLeaveGeofence(String str) {
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onStayGeofence(String str) {
                }
            });
        } else if (hasLocationPermission()) {
            this.geoLocationUtil.initGeolocationService(this, new GeofenceEventsListener() { // from class: com.disney.wdpro.park.activities.FinderActivity.2
                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onEnterGeofence(String str) {
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onInParkBounds(boolean z) {
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onLeaveGeofence(String str) {
                }

                @Override // com.disney.shdr.geo_location.GeofenceEventsListener
                public void onStayGeofence(String str) {
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initSharedPreference() {
        if (SharedPreferenceUtility.contains(this, PaymentConstants.SUPPORTED_PAYMENT_TYPES_KEY)) {
            return;
        }
        SharedPreferenceUtility.putObject(this, PaymentConstants.SUPPORTED_PAYMENT_TYPES_KEY, this.paymentConfiguration.getPaymentTypes(), ArrayList.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void requestNotificationPermission() {
        if (PermissionUtils.pushGranted(this, new StandardChecker())) {
            return;
        }
        AndPermission.with((Activity) this).permission(Permission.POST_NOTIFICATIONS).onGranted(new Action() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda4
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                FinderActivity.$r8$lambda$f59pPv1juRhQO0I600zjNGLEILk(list);
            }
        }).onDenied(new Action() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda5
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                FinderActivity.m2565$r8$lambda$vB3_ambrPiLgTyP7UFS0pBLerM(list);
            }
        }).setWithoutPermissionModel(true).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void resumeGeofencingService() {
        if (shouldGeofencingEnabled()) {
            GeofencingTask.start(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean shouldGeofencingEnabled() {
        GeoLocationConfiguration geoLocationConfiguration = this.geoLocationConfiguration;
        return ((geoLocationConfiguration != null && geoLocationConfiguration.isInParkTestModeEnabled()) || !BatteryLevelMonitor.isBatteryLowLevel(getApplicationContext())) && NotificationManagerCompat.from(getApplicationContext()).areNotificationsEnabled() && hasLocationPermission();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showDailyParkReminder() {
        String str = new SimpleDateFormat(DATE_FORMAT).format(new Date());
        if (SharedPreferenceUtility.getString(this, SharedPreferenceUtility.SHOW_DAILY_PARK_REMINDER_KEY, DEFAULT_DATE).equals(str)) {
            return;
        }
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getHybridWebViewNavigationEntry(this.settings.getEnvironment().getInAppMsgDailyParkReminderUrl()));
        SharedPreferenceUtility.putString(this, SharedPreferenceUtility.SHOW_DAILY_PARK_REMINDER_KEY, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showForceUpgradeDialog() {
        int i;
        if (this.upgradeDialog != null) {
            return;
        }
        trackForceUpgradePopup();
        if (!AppVersionUtils.isGooglePlayRelease(this)) {
            if (Utils.isHarmonyOS()) {
                i = R.string.force_upgrade_for_harmonyos_device;
            } else {
                i = this.acpUtils.isForceUpgradeByWebsite() ? R.string.force_upgrade_by_website_for_other_device : R.string.force_upgrade_for_other_device;
            }
            this.upgradeDialog = new AlertDialog.Builder(this).setMessage(i).setTitle(R.string.force_upgrade_title).setPositiveButton(R.string.update_now, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    FinderActivity.$r8$lambda$5NvDhnfmYP_nX9Vz4nh65LyU2vo(this.f$0, dialogInterface, i2);
                }
            }).setCancelable(false).show();
            return;
        }
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(this);
        builder.setMulanTitle(getString(R.string.force_upgrade_for_google_play_title));
        builder.setMulanMessage(getString(R.string.force_upgrade_for_google_play_message));
        builder.setPositiveButton(getString(R.string.force_upgrade_for_google_btn_goto_google_play));
        builder.setMulanCancelable(false);
        builder.setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.activities.FinderActivity.3
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.navigateToGooglePlayForUpdate(FinderActivity.this);
                FinderActivity.this.exitApp();
            }
        });
        builder.show();
    }

    private void trackForceUpgradePopup() {
        trackForceUpgradePopup(false);
    }

    private void trackForceUpgradePopup(boolean z) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        arrayListNewArrayList.add(Maps.immutableEntry("screen_type", "homepage"));
        arrayListNewArrayList.add(Maps.immutableEntry("page_name", "content/homepage"));
        arrayListNewArrayList.add(Maps.immutableEntry("popup_name", ParkLibAnalyticsConstants.APP_FORCE_UPDATE));
        if (z) {
            arrayListNewArrayList.add(Maps.immutableEntry("cta_name", ParkLibAnalyticsConstants.UPDATE_NOW));
        }
        Map.Entry[] entryArr = new Map.Entry[arrayListNewArrayList.size()];
        arrayListNewArrayList.toArray(entryArr);
        this.analyticsHelper.trackEvent(z ? "popup_click" : "popup_view", entryArr);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(ViewPumpContextWrapper.wrap(context));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void callPayment(PaymentType paymentType, String str, boolean z) {
        this.currentPaymentType = paymentType;
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getPaymentNavigationEntry(str, paymentType, z));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void callWebPayment(PaymentType paymentType, WebPaymentSession webPaymentSession) {
        this.currentPaymentType = paymentType;
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getWebPaymentNavigationEntry(webPaymentSession, paymentType, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridBaseAction
    public void closeActivity(boolean z) {
        if (z) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public NavigationEntriesProvider getNavigationEntriesProvider() {
        return this.navigationEntriesProvider;
    }

    public Navigator getNavigator() {
        return this.navigator;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public HashMap<PaymentType, PaymentTypeRes> getPaymentResMap() {
        HashMap<PaymentType, PaymentTypeRes> map = new HashMap<>();
        map.putAll(this.paymentTypeResMap);
        return map;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void loginSuccess(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).handleLoginResponse(loginResponse, userProfileModel);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void loginSuccessV2(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).handleLoginResponse(loginResponse, userProfileModel);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void logoutSuccess() {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).unBindPush();
            this.authenticationManager.logout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        super.navigate(str, navigationEntry);
        if (ParkConstants.SHOULD_FINISH_ACTIVITY.equals(str)) {
            finish();
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigatePartyToDSP(String str) {
        IntentNavigationEntry partyToDSPNavigationEntry = this.hybridNavigationEntriesProvider.getPartyToDSPNavigationEntry(str);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) partyToDSPNavigationEntry.getTarget()).withAnimations(partyToDSPNavigationEntry.getAnimations())).withRequestCode(10004).withLoginCheck()).build());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigatePartyToSmed(String str) {
        IntentNavigationEntry partyToSmedNavigationEntry = this.hybridNavigationEntriesProvider.getPartyToSmedNavigationEntry(str);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) partyToSmedNavigationEntry.getTarget()).withAnimations(partyToSmedNavigationEntry.getAnimations())).withRequestCode(10003).withLoginCheck()).build());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToDashboard() {
        this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getDashboardNavigationEntry());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToLoginPageWithBusinessCode(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastLaunchLoginTime > 2500) {
            this.lastLaunchLoginTime = jCurrentTimeMillis;
            this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(str, str2, null));
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToMapPage(ShowMapViewModel showMapViewModel) {
        this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getDCSViewMapNavigationEntry(showMapViewModel));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToMyPlanPage(String str, boolean z) {
        this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getMyPlanNavigationEntry(str, z));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToPassActive(String str, String str2, boolean z) {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) this.navigationEntriesProvider.getPassActiveNavigationEntry(str, str2, true, true).getTarget()).withLoginCheck()).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToPayPage(HybridPaymentModel hybridPaymentModel) {
        ArrayList<PaymentType> arrayList = this.supportedPaymentTypes;
        if (arrayList == null || arrayList.size() <= 0) {
            BannerUtil.showGenericErrorBanner(this, null, getString(com.disney.wdpro.hybrid_framework.R.string.hybrid_error_no_support_payment_list), Banner.Hierarchy.VALIDATION_ALERT);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastLaunchPaymentTime > 2000) {
            this.lastLaunchPaymentTime = jCurrentTimeMillis;
            if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
                HashMap map = new HashMap();
                map.putAll(this.paymentTypeResMap);
                PaymentPopupFragment.newInstance(this.supportedPaymentTypes, map, hybridPaymentModel, this.productInfo, this).show(getSupportFragmentManager(), getClass().getSimpleName());
            }
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToScanView(String str) {
        this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getScanNavigationEntry(str));
    }

    @Subscribe
    public void onAcpDataEvent(ACPAPIClient.AcpDataEvent acpDataEvent) {
        acpDataEvent.isSuccess();
        initForceUpgradeLogic();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ShareUIUtils.onActivityResult(i, i2, intent);
        if (i == BaseActivity.REQUEST_SIGNIN.intValue() || i == 10 || i == 12) {
            handleActivityResultOnFragment(i, i2, intent);
            String.format("Get result %s From login", Integer.valueOf(i2));
            return;
        }
        if (i == 56) {
            if (i2 != -1) {
                String.format("Get result %s From Payment Lib", Integer.valueOf(i2));
                return;
            } else {
                intent.putExtra(PAYMENT_TYPE, this.currentPaymentType);
                handleActivityResultOnFragment(i, i2, intent);
                return;
            }
        }
        if (i == 20001) {
            if (i2 == -1 || i2 == 0) {
                handleActivityResultOnFragment(i, i2, intent);
            } else {
                String.format("Get result %s From Hybrid Scan", Integer.valueOf(i2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (!this.tabFragment.onBackPressed() && this.tabFragment.showStated()) {
            finish();
            int i = com.disney.wdpro.support.R.anim.do_nothing;
            overridePendingTransition(i, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_finder);
        ((ParkLibComponentProvider) getApplication()).getParkLibComponent().inject(this);
        this.messageCenterManager = ((MessageCenterComponentProvider) getApplication()).getMessageCenterComponent().getMessageCenterManager();
        this.deepLinkDelegate.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra(ParkConstants.FROM_SPLASH, false);
        this.animatedImageView = (AnimatedImageView) findViewById(R.id.splash_animated_image_view);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.tabs);
        frameLayout.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.white, null));
        boolean z = SharedPreferenceUtility.getBoolean(this, Utils.PRIVACY_POLICY, false);
        if (booleanExtra && this.appConfig.isLaunchAnimationEnabled() && z) {
            this.animatedImageView.setVisibility(0);
            frameLayout.setVisibility(0);
            this.splashAnimationManager.fetchSplashAnimationResources(this);
            new SplashHelper(this, this.appConfig, this.splashAnimationHelper, this.analyticsHelper).execute();
        } else {
            if (getIntent().getBooleanExtra(ParkLibAnalyticsConstants.IS_LANGUAGE_TYPE, false)) {
                this.shareServiceManager.callShareConfigsService();
                this.syncFacilityViewModel.startSyncFacilityWork();
            }
            this.animatedImageView.setVisibility(8);
            frameLayout.setVisibility(0);
        }
        this.acpapiClient.retrieveACPWithResponse();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (bundle == null) {
            this.tabFragment = new FinderTabFragment();
            supportFragmentManager.beginTransaction().add(R.id.tabs, this.tabFragment).commit();
        } else {
            this.tabFragment = (FinderTabFragment) supportFragmentManager.findFragmentById(R.id.tabs);
        }
        this.tabFragment.setTabClickListener(new FinderTabFragment.OnTabClickListener() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.park.finder.FinderTabFragment.OnTabClickListener
            public final void onTabClick(int i) {
                FinderActivity.m2564$r8$lambda$jsSpHF9yHeVdB8bWHistSnfE(this.f$0, i);
            }
        });
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return FinderActivity.$r8$lambda$MqnJDRsDepWXh7UGVgHzO6yilqY(this.f$0);
            }
        });
        if (!this.acpUtils.isDailyParkReminderToggleOff()) {
            showDailyParkReminder();
        }
        this.networkChangeReceiver = new NetworkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (AndroidVersionUtil.isTiramisuOrAbove()) {
            registerReceiver(this.networkChangeReceiver, intentFilter, 4);
        } else {
            registerReceiver(this.networkChangeReceiver, intentFilter);
        }
        findViewById(R.id.tabs).postDelayed(new Runnable() { // from class: com.disney.wdpro.park.activities.FinderActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FinderActivity finderActivity = this.f$0;
                AppLinkUtils.routerAppLinkFromFinderActivity(finderActivity, finderActivity.smsAppLinkApi, finderActivity.analyticsHelper);
            }
        }, 500L);
        this.zootopiaZidInfoManager.onFirstLoad();
        checkClearDataStatus();
        checkPushAndRequestPermission();
        this.progressDialog = new ProgressDialog(this);
        this.downloadManager = (DownloadManager) getSystemService(HarmonyAnalyticsValue.CTA_SHARE_DOWNLOAD);
        if (AndroidVersionUtil.isTiramisuOrAbove()) {
            registerReceiver(this.onCompleteReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
        } else {
            registerReceiver(this.onCompleteReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        }
        checkDownloadStatus();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        PreloadTask preloadTask = this.preloadTask;
        if (preloadTask != null && preloadTask.getStatus() == AsyncTask.Status.RUNNING) {
            this.preloadTask.cancel(true);
        }
        this.geoLocationUtil.stopGeofencingTimerService(this);
        clearLocalData();
        AppLinkUtils.clearAppLinkLocalCache(this);
        NetworkChangeReceiver networkChangeReceiver = this.networkChangeReceiver;
        if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }
        BroadcastReceiver broadcastReceiver = this.onCompleteReceiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.fragments.BaymaxFinderListener
    public void onGuestOnProperty(boolean z) {
        if (!z || !this.lastOnPropertyStatus) {
            TagAliasOperatorHelper.updateJPushTag(getApplicationContext(), z);
            if (z) {
                this.messageCenterManager.addNotificationTag(SharedPreferenceUtility.getString(this, JPushConstant.DEVICE_ID, ""), "onProperty");
            }
        }
        this.lastOnPropertyStatus = z;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void onHybridCallBack(String str, String str2, int i, String str3) {
        Fragment currentFragment = this.tabFragment.getCurrentFragment();
        if (currentFragment instanceof HybridWebViewFragment) {
            CouponPaymentResponse couponPaymentResponse = new CouponPaymentResponse(str2);
            couponPaymentResponse.setResultCode(i);
            couponPaymentResponse.setMessage(str3);
            ((HybridWebViewFragment) currentFragment).onHybridCallBack(str, couponPaymentResponse);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        boolean z = false;
        if (intent != null && intent.getBooleanExtra(JPushConstant.IS_DEEP_LINK, false)) {
            setIntent(intent);
            return;
        }
        if (!intent.getBooleanExtra(DashboardConstants.IS_TAB_BAR_DEEP_LINK, false) || intent.getData() == null) {
            return;
        }
        if (!intent.hasExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE)) {
            ((BaymaxDeepLinkHandler) this.finderDeepLinkHandler.get()).handleDeepLinking(this, intent.getData());
            return;
        }
        MyPlanType myPlanType = (MyPlanType) intent.getSerializableExtra(MyPlanConstants.Intent_LAND_PAGE_TYPE);
        Boolean boolValueOf = Boolean.FALSE;
        TicketAndPassEntryType ticketAndPassEntryType = intent.hasExtra(MyPlanConstants.Intent_TICKET_PASS_ENTRY) ? (TicketAndPassEntryType) intent.getSerializableExtra(MyPlanConstants.Intent_TICKET_PASS_ENTRY) : null;
        String stringExtra = intent.hasExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_VID) ? intent.getStringExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_VID) : null;
        if (intent.hasExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_IS_SHOW_FACIAL_PASS_ENTRY)) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_IS_SHOW_FACIAL_PASS_ENTRY, false));
        }
        if (intent.hasExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_IS_SHOW_FACIAL_PASS_ENTRY)) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra(MyPlanConstants.INTENT_KEY_TICKET_AND_PASS_IS_SHOW_FACIAL_PASS_ENTRY, false));
        }
        Boolean bool = boolValueOf;
        MyPlanDeepLinkEvent myPlanDeepLinkEvent = intent.hasExtra(MyPlanConstants.INTENT_KEY_MYPLAN_DEEPLINK_EVENT) ? (MyPlanDeepLinkEvent) intent.getSerializableExtra(MyPlanConstants.INTENT_KEY_MYPLAN_DEEPLINK_EVENT) : null;
        String stringExtra2 = intent.hasExtra(MyPlanConstants.MYPLAN_INTENT_HYBRID_URL_KEY) ? intent.getStringExtra(MyPlanConstants.MYPLAN_INTENT_HYBRID_URL_KEY) : null;
        SharedPreferenceUtility.putBoolean(this, MyPlanConstants.MYPLAN_DEEPLINK_HANDLED, false);
        if (intent.hasExtra("isForceUpgradeWhenCallMyPlan") && intent.getBooleanExtra("isForceUpgradeWhenCallMyPlan", false)) {
            z = true;
        }
        SharedPreferenceUtility.putBoolean(this, "isForceUpgradeWhenCallMyPlan", z);
        ((BaymaxDeepLinkHandler) this.finderDeepLinkHandler.get()).handleDeepLinking(myPlanType, ticketAndPassEntryType, stringExtra, bool, myPlanDeepLinkEvent, this, intent.getData(), stringExtra2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        SharedPreferenceUtility.putBoolean(this, "homepageLocationToggle", false);
    }

    @Subscribe
    public void onPaymentMethodsEvent(PaymentMethodsManager.PaymentMethodsEvent paymentMethodsEvent) {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).onPaymentMethodsEvent(paymentMethodsEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onPostResume() {
        super.onPostResume();
        this.deepLinkDelegate.handle(this);
        if (getIntent() != null) {
            getIntent().setData(null);
        }
        this.analyticsTimeTracker.trackTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.isSignInMode = bundle.getBoolean(KEY_IS_SIGN_IN_MODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (this.tabCurrentIndex == 0) {
            SharedPreferenceUtility.putBoolean(this, "homepageLocationToggle", true);
        } else {
            SharedPreferenceUtility.putBoolean(this, "homepageLocationToggle", false);
            resumeGeofencingService();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(KEY_IS_SIGN_IN_MODE, this.isSignInMode);
        this.deepLinkDelegate.onSaveInstanceState(bundle);
    }

    public void onSplashFinished(boolean z, boolean z2) {
        if (z) {
            homePageAutoPullDownDelay(3000, true, false);
        } else {
            homePageAutoPullDownDelay(1000, false, z2);
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent(ParkLibAnalyticsConstants.APP_START_EVENT, analyticsHelper.getDefaultContext());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Subscribe
    public void onTokenEvent(HybridWebViewManager.TokenEvent tokenEvent) {
        Fragment currentFragment = this.tabFragment.getCurrentFragment();
        if (currentFragment instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) currentFragment).onTokenEvent(tokenEvent);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setIsCheckout() {
        if (this.tabFragment.getCurrentFragment() instanceof HybridWebViewFragment) {
            ((HybridWebViewFragment) this.tabFragment.getCurrentFragment()).fetchPaymentMethods(this.productInfo);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setProductInfo(ProductInfoModel productInfoModel) {
        this.productInfo = productInfoModel;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setSupportedPaymentTypeList(ArrayList<PaymentType> arrayList) {
        this.supportedPaymentTypes = arrayList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.currentPaymentType = this.supportedPaymentTypes.get(0);
    }

    @Override // com.disney.wdpro.park.BaymaxFinderDeepLinkAction
    public void showFinderCategory(FinderMapType finderMapType, String str) {
        showFinderCategory(null, finderMapType, str);
    }

    @Override // com.disney.wdpro.park.BaymaxFinderDeepLinkAction
    public void showFinderCategory(String str, FinderMapType finderMapType, String str2) {
        this.tabFragment.selectDeepLinkCategoryInFinder(str, finderMapType, str2);
    }

    @Override // com.disney.wdpro.facilityui.fragments.BaymaxFinderListener
    public void showHomePage() {
        this.tabFragment.showHomePage();
    }

    @Override // com.disney.wdpro.park.BaymaxFinderDeepLinkAction
    public void showMyPlanTab(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, String str, Boolean bool, MyPlanDeepLinkEvent myPlanDeepLinkEvent, Uri uri, String str2) {
        this.tabFragment.selectDeepLinkInMyPlan(myPlanType, ticketAndPassEntryType, str, bool, myPlanDeepLinkEvent, uri, str2);
    }

    @Override // com.disney.wdpro.park.BaymaxFinderDeepLinkAction
    public void showSearch(String str) {
    }

    @Override // com.disney.wdpro.facilityui.fragments.BaymaxFinderListener
    public void showTab(boolean z) {
        if (z) {
            this.tabFragment.show();
        } else {
            this.tabFragment.hide();
        }
    }

    @Override // com.disney.wdpro.park.BaymaxFinderDeepLinkAction
    public void showTabScreenByUri(Uri uri) {
        this.tabFragment.showTabScreenByUri(uri);
        showTab(true);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void showTermsAndConditionsScreen(Fragment fragment, boolean z, String str, String str2, ArrayList<Map<String, String>> arrayList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastLaunchTAndCTime > 1000) {
            this.lastLaunchTAndCTime = jCurrentTimeMillis;
            TermsAndConditionsFragment termsAndConditionsFragmentNewInstance = TermsAndConditionsFragment.newInstance(z, str, str2, arrayList);
            termsAndConditionsFragmentNewInstance.setTargetFragment(fragment, 0);
            termsAndConditionsFragmentNewInstance.show(getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void showToast(String str) {
        Toast.makeText((Context) this, (CharSequence) str, 0).show();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void signout() {
        logoutSuccess();
    }
}
