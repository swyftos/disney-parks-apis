package com.go.disney.disneycruise.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.LaunchTimeMeter;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.PermissionsHelper;
import com.go.disney.disneycruise.util.workers.AnimationLoadWorker;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public abstract class DclBaseSplashActivity extends AppCompatActivity implements CoroutineScope, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    AdobeAnalyticsHelper adobeAnalyticsHelper;
    private AlarmManager alarmManager;
    private PermissionsHelper alarmPermissionsHelper;

    @Inject
    AppMetricsHelper appMetricsHelper;
    private String currentBuildType;
    private DclSettings dclSettings;

    @Inject
    GpsConnectionHelper gpsConnectionHelper;

    @Inject
    GtmConfig gtmConfig;

    @Inject
    protected LaunchTimeMeter launchTimeMeter;
    private PermissionsHelper locationPermissionsHelper;

    @Inject
    protected NetworkConnectionHelper networkConnectionHelper;
    private PermissionsHelper notificationPermissionsHelper;
    private ShipNetworkViewModel shipNetworkViewModel;

    @Inject
    protected WorkManager workManager;
    private final PermissionsHelper.Callback locationPermissionHelperCallback = new PermissionsHelper.Callback() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity.1
        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRequestRequired() {
            DclBaseSplashActivity.this.showLocationPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionGranted() {
            if (!DclBaseSplashActivity.this.isLocationProviderEnable()) {
                DclBaseSplashActivity.this.askToTurnLocationOnAlert();
            } else {
                DclBaseSplashActivity.this.updateNetworkDataAnalytics();
                DclBaseSplashActivity.this.checkNotificationPermissions();
            }
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionDenied() {
            DclBaseSplashActivity.this.checkNotificationPermissions();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRationaleRequired() {
            DclBaseSplashActivity.this.showLocationPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionDisabled() {
            if ("release".equals(DclBaseSplashActivity.this.currentBuildType) || !DclBaseSplashActivity.this.firstLaunch) {
                DclBaseSplashActivity.this.checkNotificationPermissions();
            }
        }
    };
    private final PermissionsHelper.Callback notificationPermissionHelperCallback = new PermissionsHelper.Callback() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity.2
        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRequestRequired() {
            DclBaseSplashActivity.this.showNotificationPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionGranted() {
            if (Build.VERSION.SDK_INT >= 33) {
                DclBaseSplashActivity.this.checkAlarmNotifications();
            }
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionDenied() {
            if (Build.VERSION.SDK_INT >= 33) {
                DclBaseSplashActivity.this.checkAlarmNotifications();
            }
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRationaleRequired() {
            DclBaseSplashActivity.this.showNotificationPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        @SuppressLint({"NewApi"})
        public void onPermissionDisabled() {
            if ("release".equals(DclBaseSplashActivity.this.currentBuildType) || (!DclBaseSplashActivity.this.firstLaunch && Build.VERSION.SDK_INT >= 33)) {
                DclBaseSplashActivity.this.checkAlarmNotifications();
            }
        }
    };
    private final PermissionsHelper.Callback alarmPermissionHelperCallback = new PermissionsHelper.Callback() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity.3
        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRequestRequired() {
            DclBaseSplashActivity.this.showAlarmPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionGranted() {
            DclBaseSplashActivity.this.checkShipNetwork();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionDenied() {
            DclBaseSplashActivity.this.checkShipNetwork();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionRationaleRequired() {
            DclBaseSplashActivity.this.showAlarmPermissionsRationale();
        }

        @Override // com.go.disney.disneycruise.util.PermissionsHelper.Callback
        public void onPermissionDisabled() {
            if ("release".equals(DclBaseSplashActivity.this.currentBuildType) || DclBaseSplashActivity.this.dclSettings.getSetting("isSecretDialogPopulated", null) != null) {
                DclBaseSplashActivity.this.checkShipNetwork();
            }
        }
    };
    private final Job job = SupervisorKt.SupervisorJob(null);
    private boolean firstLaunch = false;
    private boolean splashScreenLoadingFinished = false;
    private boolean isNavToSecretSettings = false;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    protected abstract AppVoyageState getCurrentOnBoardState();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    protected abstract void showNextScreen();

    protected abstract void updateNetworkDataAnalytics();

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getIO().plus(this.job);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = super.getTheme();
        theme.applyStyle(R$style.AppTheme_Polaris_SplashScreen, true);
        return theme;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DclBaseSplashActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "DclBaseSplashActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DclBaseSplashActivity#onCreate", null);
        }
        super.onCreate(bundle);
        setContentView(R$layout.activity_splash_screen);
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) getApplication()).getDclCommonsComponent();
        dclCommonsComponent.inject(this);
        this.dclSettings = dclCommonsComponent.provideDclSettings();
        this.currentBuildType = dclCommonsComponent.provideApplicationConfiguration().getAppBuildInfo();
        this.shipNetworkViewModel = ShipNetworkViewModel.INSTANCE.getInstance(this);
        this.launchTimeMeter.startCountingLaunchTime();
        this.locationPermissionsHelper = new PermissionsHelper(this, "android.permission.ACCESS_FINE_LOCATION");
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.notificationPermissionsHelper = new PermissionsHelper(this, "android.permission.POST_NOTIFICATIONS");
        }
        if (i >= 33) {
            this.alarmManager = (AlarmManager) getSystemService("alarm");
            this.alarmPermissionsHelper = new PermissionsHelper(this, "android.permission.SCHEDULE_EXACT_ALARM");
        }
        setPowerSaveModeStateToNewRelic();
        preloadAnimationForNextScreen();
        if (!"release".equals(this.currentBuildType) && this.dclSettings.getSetting("isSecretDialogPopulated", null) == null) {
            showSecretSettingsConfirmDialog();
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        this.isNavToSecretSettings = false;
        this.shipNetworkViewModel.isConnectedToShipNetwork().observe(this, new Observer() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onStart$0((Boolean) obj);
            }
        });
        this.adobeAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.SPLASH_STATE);
        fetchGtmConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$0(Boolean bool) {
        onSplashScreenLoadingFinished();
    }

    private void showSecretSettingsConfirmDialog() {
        this.firstLaunch = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R$string.secret_setting_title_dialog_splash_screen));
        builder.setMessage(getString(R$string.secret_setting_description_dialog_splash_screen));
        builder.setCancelable(false);
        builder.setPositiveButton(getString(R$string.go_button), new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showSecretSettingsConfirmDialog$1(dialogInterface, i);
            }
        });
        builder.setNegativeButton(getString(R$string.cancel_button), new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showSecretSettingsConfirmDialog$2(dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSecretSettingsConfirmDialog$1(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.dclSettings.putSetting("isSecretDialogPopulated", "secretSettingPopulated");
        startActivity(new Intent(this, (Class<?>) AboutAppActivity.class));
        this.isNavToSecretSettings = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSecretSettingsConfirmDialog$2(DialogInterface dialogInterface, int i) {
        checkLocationPermissions();
        this.dclSettings.putSetting("isSecretDialogPopulated", "secretSettingPopulated");
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkShipNetwork() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getApplication().getSystemService(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.CONNECTIVITY);
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            this.shipNetworkViewModel.setNotConnectedToShipNetwork();
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities != null && networkCapabilities.hasTransport(1) && !this.gtmConfig.isForceAtHomeEnabled()) {
            this.shipNetworkViewModel.fetchVoyageStatus();
            return;
        }
        if (networkCapabilities != null && networkCapabilities.hasTransport(4) && this.networkConnectionHelper.isWiFiEnabled() && !this.gtmConfig.isForceAtHomeEnabled()) {
            this.shipNetworkViewModel.fetchVoyageStatus();
        } else {
            this.shipNetworkViewModel.setNotConnectedToShipNetwork();
        }
    }

    private void fetchGtmConfig() {
        this.gtmConfig.fetch(new GtmConfig.OnFetchListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda5
            @Override // com.go.disney.disneycruise.settings.GtmConfig.OnFetchListener
            public final void onFinished() {
                this.f$0.lambda$fetchGtmConfig$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchGtmConfig$3() {
        this.launchTimeMeter.stopAndTrackLaunchTime();
        if ("release".equals(this.currentBuildType) || this.dclSettings.getSetting("isSecretDialogPopulated", null) != null) {
            checkLocationPermissions();
        }
    }

    private void checkLocationPermissions() {
        this.locationPermissionsHelper.check(this.locationPermissionHelperCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNotificationPermissions() {
        PermissionsHelper permissionsHelper = this.notificationPermissionsHelper;
        if (permissionsHelper != null) {
            permissionsHelper.check(this.notificationPermissionHelperCallback);
        } else {
            checkShipNetwork();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAlarmNotifications() {
        if (this.notificationPermissionsHelper != null && !this.alarmManager.canScheduleExactAlarms()) {
            this.alarmPermissionsHelper.check(this.alarmPermissionHelperCallback);
        } else {
            checkShipNetwork();
        }
    }

    private void requestLocationPermissions() {
        this.locationPermissionsHelper.request(1, this.locationPermissionHelperCallback);
    }

    private void requestNotificationPermissions() {
        PermissionsHelper permissionsHelper = this.notificationPermissionsHelper;
        if (permissionsHelper != null) {
            permissionsHelper.request(2, this.notificationPermissionHelperCallback);
        }
    }

    private void requestAlarmPermissions() {
        if (this.alarmPermissionsHelper != null) {
            startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAlarmPermissionsRationale() {
        showPermissionRationale(getString(R$string.alarm_permission_request_message_title, getString(R$string.app_name)), getString(R$string.alarm_permission_request_message_body, getString(R$string.app_name)), R$string.alarm_permission_go_to_settings, R$string.permission_not_allow_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showAlarmPermissionsRationale$4(dialogInterface, i);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showAlarmPermissionsRationale$5(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAlarmPermissionsRationale$4(DialogInterface dialogInterface, int i) {
        requestAlarmPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAlarmPermissionsRationale$5(DialogInterface dialogInterface, int i) {
        checkShipNetwork();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLocationPermissionsRationale() {
        showPermissionRationale(getString(R$string.location_permission_request_message_title, getString(R$string.app_name)), getString(R$string.location_permission_request_message_body), new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showLocationPermissionsRationale$6(dialogInterface, i);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showLocationPermissionsRationale$7(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLocationPermissionsRationale$6(DialogInterface dialogInterface, int i) {
        requestLocationPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLocationPermissionsRationale$7(DialogInterface dialogInterface, int i) {
        checkNotificationPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotificationPermissionsRationale() {
        showPermissionRationale(getString(R$string.notification_permission_request_message_title, getString(R$string.app_name)), getString(R$string.notification_permission_request_message_body), new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showNotificationPermissionsRationale$8(dialogInterface, i);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showNotificationPermissionsRationale$9(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotificationPermissionsRationale$8(DialogInterface dialogInterface, int i) {
        requestNotificationPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotificationPermissionsRationale$9(DialogInterface dialogInterface, int i) {
        checkShipNetwork();
    }

    private void showPermissionRationale(String str, String str2, int i, int i2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(false);
        TextView textView = (TextView) View.inflate(this, R$layout.textview_alertdialog_title, null).findViewById(R$id.alert_dialog_title);
        textView.setText(str);
        builder.setCustomTitle(textView);
        builder.setMessage(str2);
        builder.setPositiveButton(i, onClickListener);
        builder.setNegativeButton(i2, onClickListener2);
        if (isFinishing()) {
            return;
        }
        builder.show();
    }

    private void showPermissionRationale(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        showPermissionRationale(str, str2, R$string.permission_allow_button, R$string.permission_not_allow_button, onClickListener, onClickListener2);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionsHelper permissionsHelper;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            this.locationPermissionsHelper.onRequestPermissionResult(i, strArr, iArr);
        } else {
            if (i != 2 || (permissionsHelper = this.notificationPermissionsHelper) == null) {
                return;
            }
            permissionsHelper.onRequestPermissionResult(i, strArr, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLocationProviderEnable() {
        return this.gpsConnectionHelper.isGpsEnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void askToTurnLocationOnAlert() {
        LocationRequest locationRequest = new LocationRequest();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        locationRequest.setInterval(timeUnit.toMillis(60L));
        locationRequest.setFastestInterval(timeUnit.toMillis(30L));
        locationRequest.setPriority(104);
        Task<LocationSettingsResponse> taskCheckLocationSettings = LocationServices.getSettingsClient((Activity) this).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(locationRequest).build());
        taskCheckLocationSettings.addOnFailureListener(this, new OnFailureListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f$0.lambda$askToTurnLocationOnAlert$10(exc);
            }
        });
        taskCheckLocationSettings.addOnSuccessListener(this, new OnSuccessListener() { // from class: com.go.disney.disneycruise.app.DclBaseSplashActivity$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f$0.lambda$askToTurnLocationOnAlert$11((LocationSettingsResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$askToTurnLocationOnAlert$10(Exception exc) {
        int statusCode = ((ApiException) exc).getStatusCode();
        if (statusCode == 6) {
            try {
                new ResolvableApiException(((ApiException) exc).getStatus()).startResolutionForResult(this, 1);
            } catch (IntentSender.SendIntentException unused) {
            }
        } else if (statusCode == 8502) {
            checkNotificationPermissions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$askToTurnLocationOnAlert$11(LocationSettingsResponse locationSettingsResponse) {
        checkNotificationPermissions();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if ("release".equals(this.currentBuildType) || !this.firstLaunch) {
            checkShipNetwork();
        }
    }

    protected void onSplashScreenLoadingFinished() {
        if (this.splashScreenLoadingFinished || this.isNavToSecretSettings) {
            return;
        }
        this.splashScreenLoadingFinished = true;
        this.firstLaunch = false;
        showNextScreen();
    }

    private void preloadAnimationForNextScreen() {
        OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(AnimationLoadWorker.class);
        Data.Builder builder2 = new Data.Builder();
        builder2.putString("onBoardStateName", getCurrentOnBoardState().name());
        builder.setInputData(builder2.build());
        WorkManager.getInstance(this).enqueueUniqueWork("AnimationLoadWorker", ExistingWorkPolicy.KEEP, builder.build());
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        if ("release".equals(this.currentBuildType) || !this.firstLaunch) {
            finish();
        }
    }

    private void setPowerSaveModeStateToNewRelic() {
        this.appMetricsHelper.setLowPowerModeState(((PowerManager) getSystemService("power")).isPowerSaveMode());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.job.cancel(null);
        super.onDestroy();
    }
}
