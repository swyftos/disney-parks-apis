package com.disney.cruise.disneycruise.fcm;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenMigrationEncrypt;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegistrationIntentService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/cruise/disneycruise/fcm/RegistrationIntentService;", "Landroid/app/job/JobService;", "<init>", "()V", "fcmTokenData", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "fcmTokenMigrationEncrypt", "Lcom/go/disney/disneycruise/fcm/FcmTokenMigrationEncrypt;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "adobeAnalyticsHelper", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "guestApiClient", "Lcom/go/disney/disneycruise/onboard/remote/GuestApiClient;", "notificationsSettings", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "universalNotificationWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "onCreate", "", "onStartJob", "", "jobParameters", "Landroid/app/job/JobParameters;", "onStopJob", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class RegistrationIntentService extends JobService {
    private AdobeAnalyticsHelper adobeAnalyticsHelper;
    private FcmTokenData fcmTokenData;
    private FcmTokenMigrationEncrypt fcmTokenMigrationEncrypt;
    private GuestApiClient guestApiClient;
    private GuestData guestData;
    private NotificationsSettings notificationsSettings;
    private OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private UniversalNotificationWrapper universalNotificationWrapper;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DclOnBoardCommonsComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = application.getDclOnBoardCommonsComponent();
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
        this.adobeAnalyticsHelper = dclOnBoardCommonsComponent.provideAdobeAnalyticsHelper();
        this.guestApiClient = dclOnBoardCommonsComponent.provideGuestApiClient();
        this.fcmTokenData = dclOnBoardCommonsComponent.provideFcmTokenData();
        this.fcmTokenMigrationEncrypt = dclOnBoardCommonsComponent.provideFcmTokenMigrationEncrypt();
        this.notificationsSettings = dclOnBoardCommonsComponent.provideNotificationsSettings();
        this.onBoardMetricsAnalyticsHelper = dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper();
        this.universalNotificationWrapper = dclOnBoardCommonsComponent.provideUniversalNotificationsWrapper();
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        Intrinsics.checkNotNullParameter(jobParameters, "jobParameters");
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.disney.cruise.disneycruise.fcm.RegistrationIntentService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RegistrationIntentService.onStartJob$lambda$0(jobParameters, this);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStartJob$lambda$0(JobParameters jobParameters, RegistrationIntentService registrationIntentService) {
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = null;
        try {
            try {
                String string = jobParameters.getExtras().getString("KEY_FCM_TOKEN");
                String str = "";
                if (string == null) {
                    string = "";
                }
                String string2 = jobParameters.getExtras().getString("KEY_FCM_ID");
                if (string2 != null) {
                    str = string2;
                }
                LogInstrumentation.d("RegIntentService", string);
                if (!TextUtils.isEmpty(string)) {
                    AdobeAnalyticsHelper adobeAnalyticsHelper = registrationIntentService.adobeAnalyticsHelper;
                    if (adobeAnalyticsHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adobeAnalyticsHelper");
                        adobeAnalyticsHelper = null;
                    }
                    adobeAnalyticsHelper.setPushIdentifier(string);
                    FcmTokenMigrationEncrypt fcmTokenMigrationEncrypt = registrationIntentService.fcmTokenMigrationEncrypt;
                    if (fcmTokenMigrationEncrypt == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fcmTokenMigrationEncrypt");
                        fcmTokenMigrationEncrypt = null;
                    }
                    fcmTokenMigrationEncrypt.removeKeyIfExists("firebase_token");
                    FcmTokenData fcmTokenData = registrationIntentService.fcmTokenData;
                    if (fcmTokenData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fcmTokenData");
                        fcmTokenData = null;
                    }
                    fcmTokenData.setToken(string);
                    if (!TextUtils.isEmpty(str)) {
                        FcmTokenData fcmTokenData2 = registrationIntentService.fcmTokenData;
                        if (fcmTokenData2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("fcmTokenData");
                            fcmTokenData2 = null;
                        }
                        fcmTokenData2.setId(str);
                    }
                }
            } catch (Exception e) {
                OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper2 = registrationIntentService.onBoardMetricsAnalyticsHelper;
                if (onBoardMetricsAnalyticsHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                } else {
                    onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper2;
                }
                onBoardMetricsAnalyticsHelper.recordHandledException(e);
                LogInstrumentation.d("RegIntentService", "Failed to complete token refresh", e);
            }
            registrationIntentService.jobFinished(jobParameters, false);
            LocalBroadcastManager.getInstance(registrationIntentService).sendBroadcast(new Intent("registrationComplete"));
        } catch (Throwable th) {
            registrationIntentService.jobFinished(jobParameters, false);
            throw th;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        Intrinsics.checkNotNullParameter(jobParameters, "jobParameters");
        FcmTokenData fcmTokenData = this.fcmTokenData;
        if (fcmTokenData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fcmTokenData");
            fcmTokenData = null;
        }
        return TextUtils.isEmpty(fcmTokenData.getToken());
    }
}
