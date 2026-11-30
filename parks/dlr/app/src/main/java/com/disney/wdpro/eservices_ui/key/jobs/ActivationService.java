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
import com.disney.wdpro.httpclient.authentication.f;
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

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0011\u0010P\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bP\u0010\u000f¨\u0006R"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/jobs/ActivationService;", "Landroid/app/job/JobService;", "Lcom/assaabloy/mobilekeys/api/MobileKeysCallback;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;", "jobIdentifier", "Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "serviceContent", "", "executeJob", "(Lcom/disney/wdpro/eservices_ui/key/jobs/JobIdentifier;Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;)V", "updateKeys", "", "keysFetched", "()Z", "setDeviceDeactivated", "onCreate", "Landroid/app/job/JobParameters;", "params", "onStartJob", "(Landroid/app/job/JobParameters;)Z", "", "getReservationNumber", "(Landroid/app/job/JobParameters;)Ljava/lang/String;", "getParams", "(Landroid/app/job/JobParameters;)Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "onStopJob", "handleMobileKeysTransactionCompleted", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "exception", "handleMobileKeysTransactionFailed", "(Lcom/assaabloy/mobilekeys/api/MobileKeysException;)V", "jobParameters", "setJobParameters", "(Landroid/app/job/JobParameters;)V", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "getMobileKeys", "()Lcom/assaabloy/mobilekeys/api/MobileKeys;", "setMobileKeys", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;)V", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "setPreferencesUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "resortKeyManager", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "getResortKeyManager", "()Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "setResortKeyManager", "(Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;)V", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "keyAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "getKeyAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "setKeyAnalyticsUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;)V", "jobParams", "Landroid/app/job/JobParameters;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "isEndpointSetupComplete", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public f authenticationManager;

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
        if (getPreferencesUtils().isUserRegistered(getAuthenticationManager().m()) && isEndpointSetupComplete()) {
            getMobileKeys().endpointUpdate(this);
        }
    }

    @NotNull
    public final f getAuthenticationManager() {
        f fVar = this.authenticationManager;
        if (fVar != null) {
            return fVar;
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

    public final void setAuthenticationManager(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.authenticationManager = fVar;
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
