package com.disney.wdpro.eservices_ui.key.jobs;

import android.annotation.SuppressLint;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.eservices_ui.commons.utils.ServiceContent;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020$H\u0016J\u0014\u00102\u001a\u0004\u0018\u0001032\b\u00101\u001a\u0004\u0018\u00010$H\u0005J\u0014\u00104\u001a\u0004\u0018\u0001052\b\u00101\u001a\u0004\u0018\u00010$H\u0005J\u001a\u00106\u001a\u00020/2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u000105H\u0002J\u0010\u0010:\u001a\u00020,2\u0006\u00101\u001a\u00020$H\u0016J\b\u0010;\u001a\u00020/H\u0002J\b\u0010<\u001a\u00020,H\u0002J\b\u0010=\u001a\u00020/H\u0016J\u0010\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020/H\u0002J\u0012\u0010B\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010$H\u0007R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b+\u0010-¨\u0006E"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/jobs/ActivationService;", "Landroid/app/job/JobService;", "Lcom/assaabloy/mobilekeys/api/MobileKeysCallback;", "<init>", "()V", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "getMobileKeys", "()Lcom/assaabloy/mobilekeys/api/MobileKeys;", "setMobileKeys", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;)V", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "setPreferencesUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "resortKeyManager", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "getResortKeyManager", "()Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "setResortKeyManager", "(Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;)V", "keyAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "getKeyAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "setKeyAnalyticsUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;)V", "jobParams", "Landroid/app/job/JobParameters;", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "isEndpointSetupComplete", "", "()Z", "onCreate", "", "onStartJob", "params", "getReservationNumber", "", "getParams", "Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "executeJob", "jobIdentifier", "Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;", "serviceContent", "onStopJob", "updateKeys", "keysFetched", "handleMobileKeysTransactionCompleted", "handleMobileKeysTransactionFailed", "exception", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "setDeviceDeactivated", "setJobParameters", "jobParameters", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"SpecifyJobSchedulerIdRange"})
@Instrumented
public class ActivationService extends JobService implements MobileKeysCallback {
    public static final int ACTIVATION_JOB_ID = 28897;
    public static final int DEACTIVATION_JOB_ID = 28896;
    public static final int KEYS_REMOVAL_JOB_ID = 28898;

    @NotNull
    public static final String TRAVEL_PLAN_SEGMENT_ID = "TravelPlanSegmentId";

    @NotNull
    public static final String USER_SWID_ID = "swid";

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public Gson gson;

    @Nullable
    private JobParameters jobParams;

    @Inject
    public KeyAnalyticsUtils keyAnalyticsUtils;

    @Inject
    public MobileKeys mobileKeys;

    @Inject
    public PreferencesUtils preferencesUtils;

    @Inject
    public ResortKeyManager resortKeyManager;

    private final void executeJob(JobIdentifier jobIdentifier, ServiceContent serviceContent) {
        getResortKeyManager().serviceTrack(serviceContent, jobIdentifier);
        updateKeys();
    }

    private final boolean keysFetched() {
        try {
            List listListMobileKeys = getMobileKeys().listMobileKeys();
            if (listListMobileKeys != null) {
                return !listListMobileKeys.isEmpty();
            }
        } catch (MobileKeysException unused) {
        }
        return false;
    }

    private final void setDeviceDeactivated() {
        JobParameters jobParameters = this.jobParams;
        if (jobParameters == null || jobParameters.getJobId() != 28896) {
            return;
        }
        getPreferencesUtils().setDeviceDeactivated();
    }

    private final void updateKeys() {
        if (getPreferencesUtils().isUserRegistered(getAuthenticationManager().getUserEmail()) && isEndpointSetupComplete()) {
            getMobileKeys().endpointUpdate(this);
        }
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @NotNull
    public final Gson getGson() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    @NotNull
    public final KeyAnalyticsUtils getKeyAnalyticsUtils() {
        KeyAnalyticsUtils keyAnalyticsUtils = this.keyAnalyticsUtils;
        if (keyAnalyticsUtils != null) {
            return keyAnalyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyAnalyticsUtils");
        return null;
    }

    @NotNull
    public final MobileKeys getMobileKeys() {
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            return mobileKeys;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileKeys");
        return null;
    }

    @Nullable
    protected final ServiceContent getParams(@Nullable JobParameters params) {
        PersistableBundle extras;
        String string = (params == null || (extras = params.getExtras()) == null) ? null : extras.getString(ActivationAction.KEY_CONTENT);
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.wdpro.eservices_ui.key.jobs.ActivationService$getParams$mapType$1
        }.getType();
        Gson gson = getGson();
        Map mapEmptyMap = (Map) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (string == null) {
            return null;
        }
        String str = (String) mapEmptyMap.get(TRAVEL_PLAN_SEGMENT_ID);
        String str2 = (String) mapEmptyMap.get("swid");
        return new ServiceContent(str, str2 != null ? StringsKt.replace$default(str2, "$", "", false, 4, (Object) null) : null);
    }

    @NotNull
    public final PreferencesUtils getPreferencesUtils() {
        PreferencesUtils preferencesUtils = this.preferencesUtils;
        if (preferencesUtils != null) {
            return preferencesUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferencesUtils");
        return null;
    }

    @Nullable
    protected final String getReservationNumber(@Nullable JobParameters params) {
        PersistableBundle extras;
        String string = (params == null || (extras = params.getExtras()) == null) ? null : extras.getString(ActivationAction.KEY_CONTENT);
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.wdpro.eservices_ui.key.jobs.ActivationService$getReservationNumber$mapType$1
        }.getType();
        Gson gson = getGson();
        Map map = (Map) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
        if (string == null || map == null) {
            return null;
        }
        return (String) map.get(TRAVEL_PLAN_SEGMENT_ID);
    }

    @NotNull
    public final ResortKeyManager getResortKeyManager() {
        ResortKeyManager resortKeyManager = this.resortKeyManager;
        if (resortKeyManager != null) {
            return resortKeyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resortKeyManager");
        return null;
    }

    public void handleMobileKeysTransactionCompleted() {
        if (!keysFetched()) {
            setDeviceDeactivated();
            getPreferencesUtils().setActivationNeeded();
        }
        if (!isEndpointSetupComplete()) {
            getPreferencesUtils().removeUserPreferences();
        } else {
            getResortKeyManager().digitalKeyDownloadSuccessTrack(getReservationNumber(this.jobParams));
            jobFinished(this.jobParams, false);
        }
    }

    public void handleMobileKeysTransactionFailed(@NotNull MobileKeysException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        getPreferencesUtils().setActivationNeeded();
        jobFinished(this.jobParams, false);
        getResortKeyManager().errorSilentPushTrack(getReservationNumber(this.jobParams), exception);
    }

    public final boolean isEndpointSetupComplete() {
        try {
            return getMobileKeys().isEndpointSetupComplete();
        } catch (MobileKeysException e) {
            MobileKeysApiErrorCode errorCode = e.getErrorCode();
            e.getCauseMessage();
            Objects.toString(errorCode);
            return false;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider");
        ((ResortKeyComponentProvider) applicationContext).getResortKeyComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.jobParams = params;
        ServiceContent params2 = getParams(params);
        switch (params.getJobId()) {
            case DEACTIVATION_JOB_ID /* 28896 */:
                executeJob(JobIdentifier.DEACTIVATE_DEVICE, params2);
                break;
            case ACTIVATION_JOB_ID /* 28897 */:
                executeJob(JobIdentifier.ACTIVATE_DEVICE, params2);
                break;
            case KEYS_REMOVAL_JOB_ID /* 28898 */:
                updateKeys();
                break;
        }
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NotNull JobParameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    public final void setAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setGson(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final void setJobParameters(@Nullable JobParameters jobParameters) {
        this.jobParams = jobParameters;
    }

    public final void setKeyAnalyticsUtils(@NotNull KeyAnalyticsUtils keyAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(keyAnalyticsUtils, "<set-?>");
        this.keyAnalyticsUtils = keyAnalyticsUtils;
    }

    public final void setMobileKeys(@NotNull MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(mobileKeys, "<set-?>");
        this.mobileKeys = mobileKeys;
    }

    public final void setPreferencesUtils(@NotNull PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "<set-?>");
        this.preferencesUtils = preferencesUtils;
    }

    public final void setResortKeyManager(@NotNull ResortKeyManager resortKeyManager) {
        Intrinsics.checkNotNullParameter(resortKeyManager, "<set-?>");
        this.resortKeyManager = resortKeyManager;
    }
}
