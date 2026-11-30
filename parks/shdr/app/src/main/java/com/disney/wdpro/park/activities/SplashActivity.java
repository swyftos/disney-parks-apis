package com.disney.wdpro.park.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import cn.jpush.android.api.JPushInterface;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsLibConstants;
import com.disney.wdpro.apm.ApmHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClientImpl;
import com.disney.wdpro.commons.monitor.AnalyticsTimeTracker;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.ContextUtil;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.focus.IPopup;
import com.disney.wdpro.focus.PopupConfig;
import com.disney.wdpro.media_player_lib.player.VideoViewConfig;
import com.disney.wdpro.media_player_lib.player.VideoViewManager;
import com.disney.wdpro.media_player_lib.player.exo.ExoMediaPlayerFactory;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.ParkApplication;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.settings.ParkConstants;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.popup.util.SensorsPopupToggleUtils;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.shdr.push_lib.utils.PushUtil;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GeneralSetting;
import com.disney.wdpro.support.acp.model.PrivacyPolicySetting;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.AliyunTigerTallyHelper;
import com.disney.wdpro.support.util.SensorsToggleUtils;
import com.disney.wdpro.support.util.Utils;
import com.github.piasy.biv.BigImageViewer;
import com.github.piasy.biv.loader.glide.GlideImageLoader;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataDynamicSuperProperties;
import com.squareup.otto.Subscribe;
import java.util.HashSet;
import javax.inject.Inject;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class SplashActivity extends BaseActivity {
    public static final String INCOGNITO_MODE_ALIYUN_TIGER_TALLY_SDK_TOGGLE = "aliyun_tiger_tally_sdk_toggle";
    public static final String INCOGNITO_MODE_APM_SDK_TOGGLE = "apm_sdk_toggle";
    public static final String INCOGNITO_MODE_PUSH_SDK_TOGGLE = "push_sdk_toggle";
    public static final String INCOGNITO_MODE_SENSOR_ANALYTICS_SDK_TOGGLE = "sensor_analytics_sdk_toggle";
    public static final String INCOGNITO_MODE_SENSOR_FOCUS_SDK_TOGGLE = "sensor_focus_sdk_toggle";

    @Inject
    protected ACPUtils acpUtils;

    @Inject
    protected ACPAPIClient acpapiClient;

    @Inject
    protected AppConfiguration appConfig;
    private TextView copyRightTextView;

    @Inject
    protected IncognitoModeApiClient incognitoModeApiClient;
    private LinearLayoutCompat initLinearLayout;

    @Inject
    protected IPopup popupImpl;
    private PrivacyPolicySetting privacyPolicySetting;

    @Inject
    protected Settings<?> settings;

    @Inject
    protected ShareServiceManager shareServiceManager;
    private boolean showLocalPrivacyPolicy;
    private TextView subTitleTextView;

    @Inject
    protected SyncFacilityViewModel syncFacilityViewModel;

    @Inject
    protected AnalyticsTimeTracker timeTracker;
    private Context context = this;
    private int acceptedTncVersion = 0;
    private int copyRightAnimationTime = 1000;

    /* JADX INFO: renamed from: $r8$lambda$QK5u-SXF1hDynGfqIh3mshZsrQ4, reason: not valid java name */
    public static /* synthetic */ void m2574$r8$lambda$QK5uSXF1hDynGfqIh3mshZsrQ4(SplashActivity splashActivity, String str) {
        splashActivity.getClass();
        ViewUtils.INSTANCE.navigateToTncHybridWebpage(splashActivity.context, str);
    }

    /* JADX INFO: renamed from: $r8$lambda$k7sG1-UUheT0kTOWw5qigdtOhIU, reason: not valid java name */
    public static /* synthetic */ void m2575$r8$lambda$k7sG1UUheT0kTOWw5qigdtOhIU(SplashActivity splashActivity, String str) {
        splashActivity.getClass();
        ViewUtils.INSTANCE.navigateToTncHybridWebpage(splashActivity.context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void executeNextTask() {
        ContextUtil.initAndroidID(this.context);
        ApmHelper.initSDK(this, SharedPreferenceUtility.getString(this.context, JPushConstant.DEVICE_ID, ""), this.settings.getEnvironmentName());
        SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_APM_SDK_TOGGLE, true);
        initPushNotification();
        initSensorAnalyticsSdk();
        initSensorFocusSdk();
        initMediaPlayer();
        initAliyunTigerTally();
        this.analyticsHelper.trackStateWithSTEM("content/splash", getClass().getSimpleName(), this.analyticsHelper.getDefaultContext());
        if (isUserLoggedIn()) {
            this.analyticsHelper.trackAction("SignInComplete", Maps.immutableEntry("login.count", "1"), Maps.immutableEntry("login.type", "Relaxed"));
        }
        retrieveACPAndNavigateToNextActivity();
    }

    private void handlerPrivacyPolicyAndPermission() {
        boolean z = SharedPreferenceUtility.getBoolean(this.context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, false);
        this.acceptedTncVersion = SharedPreferenceUtility.getInt(this.context, Utils.PRIVATE_POLICY_ACP_VERSION, 0);
        int acpTncVersion = TncDialog.getAcpTncVersion(this.acpUtils);
        int i = this.acceptedTncVersion;
        if (i <= 0 || i < Math.max(acpTncVersion, 33)) {
            z = true;
        }
        if (z) {
            SharedPreferenceUtility.putBoolean(this.context, Utils.PRIVACY_POLICY, false);
            SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_SENSOR_ANALYTICS_SDK_TOGGLE, false);
            SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_SENSOR_FOCUS_SDK_TOGGLE, false);
            SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_PUSH_SDK_TOGGLE, false);
            SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_APM_SDK_TOGGLE, false);
            SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_ALIYUN_TIGER_TALLY_SDK_TOGGLE, false);
        } else {
            executeNextTask();
        }
        initCopyRight(!z);
    }

    private void initAliyunTigerTally() {
        GeneralSetting generalSetting = this.acpUtils.getGeneralSetting();
        if (generalSetting == null || !Boolean.TRUE.equals(generalSetting.getAliTigerTallySignatureToggle())) {
            return;
        }
        AliyunTigerTallyHelper.initSDK(this.context.getApplicationContext());
        SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_ALIYUN_TIGER_TALLY_SDK_TOGGLE, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initBaiduMapSDK() {
        SDKInitializer.setAgreePrivacy(getApplicationContext(), SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false));
        try {
            SDKInitializer.initialize(getApplicationContext());
        } catch (BaiduMapSDKException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("fail to init baidu:");
            sb.append(e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initCommonTasks() {
        initBaiduMapSDK();
        ((ParkApplication) this.context.getApplicationContext()).initTangram();
        boolean z = SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false);
        if (z) {
            try {
                this.authenticationManager.postInitAccountManager();
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
        this.timeTracker.startTracking();
        if (((ParkApplication) this.context.getApplicationContext()).getIsDatabaseInitialized() && z) {
            ((ParkApplication) this.context.getApplicationContext()).getParkLibComponent().getActivityLifecycleCallbacks().requestSync(this);
        }
    }

    private void initCopyRight(boolean z) {
        this.copyRightTextView = (TextView) findViewById(R.id.splash_copyright);
        this.subTitleTextView = (TextView) findViewById(R.id.splash_subtitle_view);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) findViewById(R.id.init_linearlayout);
        this.initLinearLayout = linearLayoutCompat;
        linearLayoutCompat.setVisibility(z ? 8 : 0);
        if (z) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.copyRightTextView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.copyRightAnimationTime);
        objectAnimatorOfFloat.start();
        final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.copyRightTextView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(this.copyRightAnimationTime);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.activities.SplashActivity.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SplashActivity.this.copyRightTextView.setText(SplashActivity.this.getString(R.string.splash_copyright_en));
                objectAnimatorOfFloat2.start();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.activities.SplashActivity.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SplashActivity.this.initLinearLayout.setVisibility(8);
                SplashActivity.this.subTitleTextView.setVisibility(0);
                SplashActivity.this.showPrivacyPolicyDialog();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void initMediaPlayer() {
        VideoViewManager.setConfig(VideoViewConfig.newBuilder().setLogEnabled(false).setPlayerFactory(ExoMediaPlayerFactory.create()).build());
        BigImageViewer.initialize(GlideImageLoader.with(this.context.getApplicationContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initPushNotification() {
        JPushInterface.setDebugMode(false);
        JPushInterface.init(this);
        PushUtil.initDeviceInfo(this);
        SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_PUSH_SDK_TOGGLE, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initSensorAnalyticsSdk() {
        if (SensorsToggleUtils.INSTANCE.isSensorToggleOff(this.acpUtils, this)) {
            return;
        }
        String sensorDataServerUrl = this.acpUtils.getSensorDataServerUrl();
        if (TextUtils.isEmpty(sensorDataServerUrl)) {
            sensorDataServerUrl = this.settings.getEnvironment().getSensorDataServerUrl();
        }
        SAConfigOptions sAConfigOptions = new SAConfigOptions(sensorDataServerUrl);
        if (!this.acpUtils.isSensorAutoTrackToggleOff()) {
            sAConfigOptions.setAutoTrackEventType(15);
        }
        sAConfigOptions.enableTrackAppCrash();
        sAConfigOptions.enableTrackPush(true);
        sAConfigOptions.enableTrackPageLeave(true, true);
        sAConfigOptions.enableTrackScreenOrientation(false);
        sAConfigOptions.enableJavaScriptBridge(false);
        SensorsDataAPI.startWithConfigOptions(this, sAConfigOptions);
        SensorsDataAPI.sharedInstance().trackFragmentAppViewScreen();
        SensorsDataAPI.sharedInstance().trackAppInstall();
        SensorsDataAPI.sharedInstance().registerDynamicSuperProperties(new SensorsDataDynamicSuperProperties() { // from class: com.disney.wdpro.park.activities.SplashActivity.3
            @Override // com.sensorsdata.analytics.android.sdk.SensorsDataDynamicSuperProperties
            public JSONObject getDynamicSuperProperties() {
                return AnalyticsLibConstants.mapToJSONObj(((BaseActivity) SplashActivity.this).analyticsHelper.refreshDefaultContext());
            }
        });
        String loginId = SensorsDataAPI.sharedInstance().getLoginId();
        if (!TextUtils.isEmpty(loginId) && !loginId.startsWith("{") && !loginId.endsWith("}")) {
            SensorsDataAPI.sharedInstance().logout();
        }
        if (!this.acpUtils.isSensorLoginToggleOff() && isUserLoggedIn()) {
            this.analyticsHelper.trackSetUniqueId(this.authenticationManager.getUserSwid());
        }
        SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_SENSOR_ANALYTICS_SDK_TOGGLE, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initSensorFocusSdk() {
        if (SensorsToggleUtils.INSTANCE.isSensorToggleOff(this.acpUtils, this) || SensorsPopupToggleUtils.INSTANCE.isPopupToggleOff(this.acpUtils, this)) {
            return;
        }
        String sensorPopupServerUrl = this.acpUtils.getSensorPopupServerUrl();
        if (TextUtils.isEmpty(sensorPopupServerUrl)) {
            sensorPopupServerUrl = this.settings.getEnvironment().getSensorPopupServerUrl();
        }
        HashSet hashSet = new HashSet();
        hashSet.add(SplashActivity.class);
        this.popupImpl.initSDK(this, new PopupConfig.Builder().setServerUrl(sensorPopupServerUrl).setIgnoreClasses(hashSet).setIsDebug(false).build());
        SharedPreferenceUtility.putBoolean(this.context, INCOGNITO_MODE_SENSOR_FOCUS_SDK_TOGGLE, true);
    }

    private void navigateToNextActivity() {
        Intent intent = new Intent(this.context, (Class<?>) FinderActivity.class);
        intent.putExtra(ParkConstants.SHOW_LOCAL_PRIVACY_POLICY, this.showLocalPrivacyPolicy);
        intent.putExtra(ParkConstants.FROM_SPLASH, true);
        ((IntentNavigationEntry.Builder) this.navigator.to(intent).addFlags(65536).clearStack().withAnimations(new NavigationEntry.CustomAnimations(0, R.anim.no_animation))).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retrieveACPAndNavigateToNextActivity() {
        this.shareServiceManager.callShareConfigsService();
        if (this.showLocalPrivacyPolicy) {
            this.acpapiClient.retrieveACPWithResponse();
        } else {
            this.acpapiClient.retrieveACP();
            navigateToNextActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPrivacyPolicyAgain() {
        TncDialog.showTncPopupDialogUtil(this.context, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.activities.SplashActivity.5
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, true);
                SplashActivity.this.retrieveACPAndNavigateToNextActivity();
                ((BaseActivity) SplashActivity.this).authenticationManager.logout();
                SplashActivity.this.incognitoModeApiClient.postAppIncognitoModeStatisticsUrl(IncognitoModeApiClientImpl.SECOND_POPUP_BTN_REJECT);
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, false);
                SplashActivity.this.executeNextTask();
                SplashActivity.this.incognitoModeApiClient.postAppIncognitoModeStatisticsUrl(IncognitoModeApiClientImpl.SECOND_POPUP_BTN_AGREE);
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.park.activities.SplashActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public final void onLinkClick(String str) {
                SplashActivity.m2574$r8$lambda$QK5uSXF1hDynGfqIh3mshZsrQ4(this.f$0, str);
            }
        }, this.incognitoModeApiClient, TncDialog.getAcpTncVersion(this.acpUtils));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPrivacyPolicyDialog() {
        String string;
        PrivacyPolicySetting privacyPolicySetting = this.acpUtils.getPrivacyPolicySetting();
        String string2 = (privacyPolicySetting == null || TextUtils.isEmpty(privacyPolicySetting.getPrivacyPolicyContent())) ? getResources().getString(R.string.privacy_policy_content) : privacyPolicySetting.getPrivacyPolicyContent();
        String string3 = (privacyPolicySetting == null || TextUtils.isEmpty(privacyPolicySetting.getConfirmBtnText())) ? getResources().getString(com.disney.wdpro.support.R.string.privacy_policy_positive_button) : privacyPolicySetting.getConfirmBtnText();
        String string4 = (privacyPolicySetting == null || TextUtils.isEmpty(privacyPolicySetting.getDenyBtnText())) ? getResources().getString(R.string.privacy_policy_cancel_button) : privacyPolicySetting.getDenyBtnText();
        int i = this.acceptedTncVersion;
        if (i <= 0 || (i >= TncDialog.getAcpTncVersion(this.acpUtils) && this.acceptedTncVersion >= 33)) {
            string = (privacyPolicySetting == null || TextUtils.isEmpty(privacyPolicySetting.getPrivacyPolicyTitle())) ? getResources().getString(R.string.privacy_policy_title) : privacyPolicySetting.getPrivacyPolicyTitle();
        } else {
            string = (privacyPolicySetting == null || TextUtils.isEmpty(privacyPolicySetting.getUpdatePrivacyPolicyTitle())) ? getResources().getString(R.string.privacy_policy_updated_title) : privacyPolicySetting.getUpdatePrivacyPolicyTitle();
        }
        new MulanBottomDialog.Builder(this.context).setMulanTitle(string).setMulanSpanMessage(new SpannableString(Html.fromHtml(string2, 0))).setMulanHasHtmlText(true).setPositiveButton(string3).setMulanCancelText(string4).setClickLinkListener(new MulanBottomDialog.ClickLinkListener() { // from class: com.disney.wdpro.park.activities.SplashActivity$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickLinkListener
            public final void onLinkClick(String str) {
                SplashActivity.m2575$r8$lambda$k7sG1UUheT0kTOWw5qigdtOhIU(this.f$0, str);
            }
        }).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.activities.SplashActivity.4
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCancelTextClick() {
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.PRIVACY_POLICY, false);
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, true);
                SplashActivity.this.showPrivacyPolicyAgain();
                SplashActivity.this.incognitoModeApiClient.postAppIncognitoModeStatisticsUrl(IncognitoModeApiClientImpl.FIRST_POPUP_BTN_REJECT);
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCloseButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.PRIVACY_POLICY, true);
                SharedPreferenceUtility.putBoolean(SplashActivity.this.context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, false);
                SharedPreferenceUtility.putInt(SplashActivity.this.context, Utils.PRIVATE_POLICY_ACP_VERSION, Math.max(TncDialog.getAcpTncVersion(SplashActivity.this.acpUtils), 33));
                SplashActivity.this.executeNextTask();
                SplashActivity.this.incognitoModeApiClient.postAppIncognitoModeStatisticsUrl(IncognitoModeApiClientImpl.FIRST_POPUP_BTN_AGREE);
            }
        }).show();
        this.showLocalPrivacyPolicy = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    @Subscribe
    public void onAcpDataEvent(ACPAPIClient.AcpDataEvent acpDataEvent) {
        acpDataEvent.isSuccess();
        navigateToNextActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        ((ParkLibComponentProvider) getApplication()).getParkLibComponent().inject(this);
        super.onCreate(bundle);
        if (!isTaskRoot() && getIntent().hasCategory("android.intent.category.LAUNCHER") && getIntent().getAction() != null && "android.intent.action.MAIN".equals(getIntent().getAction())) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        setContentView(R.layout.activity_splash);
        initCommonTasks();
        handlerPrivacyPolicyAndPermission();
        this.syncFacilityViewModel.startSyncFacilityWork();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        try {
            this.bus.unregister(this);
        } catch (IllegalArgumentException e) {
            ExceptionHandler.illegalArgument(e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        this.bus.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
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
}
