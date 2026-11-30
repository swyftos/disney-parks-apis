package com.disney.wdpro.digital_key_core.services;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.digital_key_core.di.DigitalKeyDaggerWrapper;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtilsKt;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.dlog.DLog;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0016\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J\b\u0010-\u001a\u00020+H\u0016J\u0012\u0010.\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000201H\u0002J\b\u00103\u001a\u00020+H\u0016J\u0012\u00104\u001a\u0002012\b\u00105\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u00106\u001a\u0002012\b\u00105\u001a\u0004\u0018\u00010\u0011H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00068"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/ActivationService;", "Landroid/app/job/JobService;", "Lcom/assaabloy/mobilekeys/api/MobileKeysCallback;", "()V", "deviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "getDeviceUtils", "()Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "setDeviceUtils", "(Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;)V", "errorCodeUtils", "Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "getErrorCodeUtils", "()Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "setErrorCodeUtils", "(Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;)V", "jobParams", "Landroid/app/job/JobParameters;", "getJobParams", "()Landroid/app/job/JobParameters;", "setJobParams", "(Landroid/app/job/JobParameters;)V", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "getMobileKeys", "()Lcom/assaabloy/mobilekeys/api/MobileKeys;", "setMobileKeys", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;)V", "mobileKeysException", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "newRelicUtils", "Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "getNewRelicUtils", "()Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "setNewRelicUtils", "(Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;)V", "preferencesUtils", "Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "setPreferencesUtils", "(Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;)V", "activateDevice", "", "deactivateDevice", "handleMobileKeysTransactionCompleted", "handleMobileKeysTransactionFailed", "exception", "hasKeysOnDevice", "", "isEndpointSetupComplete", "onCreate", "onStartJob", "params", "onStopJob", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class ActivationService extends JobService implements MobileKeysCallback {
    public static final int ACTIVATION_JOB_ID = 28897;
    public static final int DEACTIVATION_JOB_ID = 28896;

    @Inject
    public DeviceUtils deviceUtils;

    @Inject
    public ErrorCodeUtils errorCodeUtils;
    public JobParameters jobParams;

    @Inject
    public MobileKeys mobileKeys;
    private MobileKeysException mobileKeysException;

    @Inject
    public NewRelicUtils newRelicUtils;

    @Inject
    public PreferencesUtils preferencesUtils;

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        return true;
    }

    public final MobileKeys getMobileKeys() {
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            return mobileKeys;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileKeys");
        return null;
    }

    public final void setMobileKeys(MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(mobileKeys, "<set-?>");
        this.mobileKeys = mobileKeys;
    }

    public final PreferencesUtils getPreferencesUtils() {
        PreferencesUtils preferencesUtils = this.preferencesUtils;
        if (preferencesUtils != null) {
            return preferencesUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferencesUtils");
        return null;
    }

    public final void setPreferencesUtils(PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "<set-?>");
        this.preferencesUtils = preferencesUtils;
    }

    public final DeviceUtils getDeviceUtils() {
        DeviceUtils deviceUtils = this.deviceUtils;
        if (deviceUtils != null) {
            return deviceUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceUtils");
        return null;
    }

    public final void setDeviceUtils(DeviceUtils deviceUtils) {
        Intrinsics.checkNotNullParameter(deviceUtils, "<set-?>");
        this.deviceUtils = deviceUtils;
    }

    public final NewRelicUtils getNewRelicUtils() {
        NewRelicUtils newRelicUtils = this.newRelicUtils;
        if (newRelicUtils != null) {
            return newRelicUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("newRelicUtils");
        return null;
    }

    public final void setNewRelicUtils(NewRelicUtils newRelicUtils) {
        Intrinsics.checkNotNullParameter(newRelicUtils, "<set-?>");
        this.newRelicUtils = newRelicUtils;
    }

    public final ErrorCodeUtils getErrorCodeUtils() {
        ErrorCodeUtils errorCodeUtils = this.errorCodeUtils;
        if (errorCodeUtils != null) {
            return errorCodeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorCodeUtils");
        return null;
    }

    public final void setErrorCodeUtils(ErrorCodeUtils errorCodeUtils) {
        Intrinsics.checkNotNullParameter(errorCodeUtils, "<set-?>");
        this.errorCodeUtils = errorCodeUtils;
    }

    public final JobParameters getJobParams() {
        JobParameters jobParameters = this.jobParams;
        if (jobParameters != null) {
            return jobParameters;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jobParams");
        return null;
    }

    public final void setJobParams(JobParameters jobParameters) {
        Intrinsics.checkNotNullParameter(jobParameters, "<set-?>");
        this.jobParams = jobParameters;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DigitalKeyDaggerWrapper.getDigitalKeyComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        Intrinsics.checkNotNull(params);
        setJobParams(params);
        int jobId = params.getJobId();
        if (jobId == 28896) {
            deactivateDevice();
            return true;
        }
        if (jobId == 28897) {
            activateDevice();
            return true;
        }
        DLog.d("Unknown jobId", new Object[0]);
        return true;
    }

    public final void activateDevice() {
        getMobileKeys().endpointUpdate(this);
    }

    public final void deactivateDevice() {
        getPreferencesUtils().setDeviceDeactivated();
    }

    private final boolean isEndpointSetupComplete() {
        try {
            return getMobileKeys().isEndpointSetupComplete();
        } catch (MobileKeysException e) {
            DLog.d(e.getErrorCode() + ": " + e.getCauseMessage(), new Object[0]);
            return false;
        }
    }

    private final boolean hasKeysOnDevice() {
        try {
            List<MobileKey> listListMobileKeys = getMobileKeys().listMobileKeys();
            return !(listListMobileKeys == null || listListMobileKeys.isEmpty());
        } catch (MobileKeysException e) {
            this.mobileKeysException = e;
            DLog.d("No keys found on device", new Object[0]);
            return false;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
    public void handleMobileKeysTransactionCompleted() {
        if (!isEndpointSetupComplete()) {
            getPreferencesUtils().removeUserPreferences();
            return;
        }
        String string = getJobParams().getExtras().getString("swid");
        String string2 = getJobParams().getExtras().getString("reservationNumber");
        String string3 = getJobParams().getExtras().getString("facilityId");
        if (!hasKeysOnDevice()) {
            getPreferencesUtils().setActivationNeeded(true);
            NewRelicUtils newRelicUtils = getNewRelicUtils();
            String code = getErrorCodeUtils().getLocalKeysAbsenceError().getCode();
            MobileKeysException mobileKeysException = this.mobileKeysException;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            NewRelicUtils.trackError$default(newRelicUtils, string, string2, string3, NewRelicUtils.MISSING_KEYS, code, ErrorCodeUtilsKt.getNoLocalKeysErrorMessage(mobileKeysException, applicationContext), null, null, 192, null);
            this.mobileKeysException = null;
        } else {
            getNewRelicUtils().trackDigitalKeyDownloadSuccessEvent(string, string2, string3, getDeviceUtils().getDeviceId());
        }
        jobFinished(getJobParams(), false);
    }

    @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
    public void handleMobileKeysTransactionFailed(MobileKeysException exception) {
        getPreferencesUtils().setActivationNeeded(true);
        jobFinished(getJobParams(), false);
    }
}
