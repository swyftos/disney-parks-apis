package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class ServerRequest {
    private static final String POST_KEY = "REQ_POST";
    private static final String POST_PATH_KEY = "REQ_POST_PATH";
    private static final Defines.RequestPath[] initializationAndEventRoutes = {Defines.RequestPath.RegisterInstall, Defines.RequestPath.RegisterOpen, Defines.RequestPath.ContentEvent, Defines.RequestPath.TrackStandardEvent, Defines.RequestPath.TrackCustomEvent};
    public boolean constructError_;
    private final Context context_;
    protected long creation_ts;
    public int currentRetryCount;
    private final Set<PROCESS_WAIT_LOCK> locks_;
    private JSONObject params_;
    protected final PrefHelper prefHelper_;
    private long queueWaitTime_;
    final Defines.RequestPath requestPath_;
    protected String uuid;

    public enum BRANCH_API_VERSION {
        V1,
        V1_LATD,
        V2
    }

    public enum PROCESS_WAIT_LOCK {
        SDK_INIT_WAIT_LOCK,
        GAID_FETCH_WAIT_LOCK,
        INTENT_PENDING_WAIT_LOCK,
        USER_SET_WAIT_LOCK,
        INSTALL_REFERRER_FETCH_WAIT_LOCK,
        USER_AGENT_STRING_LOCK
    }

    public abstract void clearCallbacks();

    public abstract boolean handleErrors(Context context);

    public abstract void handleFailure(int i, String str);

    public boolean isGAdsParamsRequired() {
        return true;
    }

    public abstract boolean isGetRequest();

    public abstract void onRequestSucceeded(ServerResponse serverResponse, Branch branch);

    protected boolean prepareExecuteWithoutTracking() {
        return false;
    }

    protected boolean shouldAddDMAParams() {
        return false;
    }

    public boolean shouldRetryOnFail() {
        return false;
    }

    protected boolean shouldUpdateLimitFacebookTracking() {
        return false;
    }

    public ServerRequest(Context context, Defines.RequestPath requestPath) {
        this(requestPath, new JSONObject(), context);
    }

    protected ServerRequest(Defines.RequestPath requestPath, JSONObject jSONObject, Context context) {
        this.creation_ts = 0L;
        this.queueWaitTime_ = 0L;
        this.constructError_ = false;
        this.currentRetryCount = 0;
        BranchLogger.v("ServerRequest constructor");
        this.context_ = context;
        this.requestPath_ = requestPath;
        this.params_ = jSONObject;
        this.prefHelper_ = PrefHelper.getInstance(context);
        this.locks_ = new HashSet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.creation_ts = jCurrentTimeMillis;
        this.uuid = getRequestUuid(formatUnixEpochToDateFormat(jCurrentTimeMillis));
    }

    private String formatUnixEpochToDateFormat(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("-yyyyMMddHH", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    private String getRequestUuid(String str) {
        return UUID.randomUUID().toString() + str;
    }

    void addDMAParams() {
        if (this.prefHelper_.isDMAParamsInitialized()) {
            try {
                if (getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V1) {
                    this.params_.put(Defines.Jsonkey.DMA_EEA.getKey(), this.prefHelper_.getEEARegion());
                    this.params_.put(Defines.Jsonkey.DMA_Ad_Personalization.getKey(), this.prefHelper_.getAdPersonalizationConsent());
                    this.params_.put(Defines.Jsonkey.DMA_Ad_User_Data.getKey(), this.prefHelper_.getAdUserDataUsageConsent());
                } else {
                    JSONObject jSONObjectOptJSONObject = this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey());
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put(Defines.Jsonkey.DMA_EEA.getKey(), this.prefHelper_.getEEARegion());
                        jSONObjectOptJSONObject.put(Defines.Jsonkey.DMA_Ad_Personalization.getKey(), this.prefHelper_.getAdPersonalizationConsent());
                        jSONObjectOptJSONObject.put(Defines.Jsonkey.DMA_Ad_User_Data.getKey(), this.prefHelper_.getAdUserDataUsageConsent());
                    }
                }
            } catch (JSONException e) {
                BranchLogger.d(e.getMessage());
            }
        }
    }

    private void addConsumerProtectionAttributionLevel() {
        if (this.prefHelper_.isAttributionLevelInitialized()) {
            try {
                if (getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V1) {
                    this.params_.put(Defines.Jsonkey.Consumer_Protection_Attribution_Level.getKey(), this.prefHelper_.getConsumerProtectionAttributionLevel().toString());
                    return;
                }
                JSONObject jSONObjectOptJSONObject = this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey());
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put(Defines.Jsonkey.Consumer_Protection_Attribution_Level.getKey(), this.prefHelper_.getConsumerProtectionAttributionLevel().toString());
                }
            } catch (JSONException e) {
                BranchLogger.d(e.getMessage());
            }
        }
    }

    public final String getRequestPath() {
        return this.requestPath_.getPath();
    }

    public String getRequestUrl() {
        return this.prefHelper_.getAPIBaseUrl() + this.requestPath_.getPath();
    }

    protected void setPost(JSONObject jSONObject) throws JSONException {
        BranchLogger.v("setPost " + jSONObject);
        this.params_ = jSONObject;
        if (getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V1) {
            DeviceInfo.getInstance().updateRequestWithV1Params(this, this.params_);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            this.params_.put(Defines.Jsonkey.UserData.getKey(), jSONObject2);
            DeviceInfo.getInstance().updateRequestWithV2Params(this, this.prefHelper_, jSONObject2);
        }
        this.params_.put(Defines.Jsonkey.Debug.getKey(), Branch.isDeviceIDFetchDisabled());
    }

    public JSONObject getPost() {
        return this.params_;
    }

    public JSONObject getPostWithInstrumentationValues(ConcurrentHashMap<String, String> concurrentHashMap) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (this.params_ != null) {
                    JSONObject jSONObject2 = this.params_;
                    if (jSONObject2 instanceof JSONObject) {
                        string = JSONObjectInstrumentation.toString(jSONObject2);
                    } else {
                        string = jSONObject2.toString();
                    }
                    JSONObject jSONObject3 = new JSONObject(string);
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject3.get(next));
                    }
                }
                if (concurrentHashMap.size() <= 0) {
                    return jSONObject;
                }
                JSONObject jSONObject4 = new JSONObject();
                try {
                    for (String str : concurrentHashMap.keySet()) {
                        jSONObject4.put(str, concurrentHashMap.get(str));
                        concurrentHashMap.remove(str);
                    }
                    jSONObject.put(Defines.Jsonkey.Branch_Instrumentation.getKey(), jSONObject4);
                    return jSONObject;
                } catch (JSONException e) {
                    BranchLogger.w("Caught JSONException " + e.getMessage());
                    return jSONObject;
                }
            } catch (JSONException e2) {
                BranchLogger.d(e2.getMessage());
                return jSONObject;
            }
        } catch (ConcurrentModificationException unused) {
            return this.params_;
        } catch (Exception e3) {
            BranchLogger.v("ServerRequest " + this + " getPostWithInstrumentationValues caught exception: " + e3.getMessage());
            return jSONObject;
        }
    }

    public JSONObject getGetParams() {
        return this.params_;
    }

    protected void addGetParam(String str, String str2) {
        try {
            this.params_.put(str, str2);
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(POST_KEY, this.params_);
            jSONObject.put(POST_PATH_KEY, this.requestPath_.getPath());
            return jSONObject;
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
            return null;
        }
    }

    public static ServerRequest fromJSON(JSONObject jSONObject, Context context) throws JSONException {
        JSONObject jSONObject2;
        String string = "";
        try {
            jSONObject2 = jSONObject.has(POST_KEY) ? jSONObject.getJSONObject(POST_KEY) : null;
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
        try {
            if (jSONObject.has(POST_PATH_KEY)) {
                string = jSONObject.getString(POST_PATH_KEY);
            }
        } catch (JSONException e2) {
            BranchLogger.w("Caught JSONException " + e2.getMessage());
        }
        boolean z = true;
        try {
            if (jSONObject.has("INITIATED_BY_CLIENT")) {
                z = jSONObject.getBoolean("INITIATED_BY_CLIENT");
            }
        } catch (JSONException e3) {
            BranchLogger.w("Caught JSONException " + e3.getMessage());
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return getExtendedServerRequest(string, jSONObject2, context, z);
    }

    private static ServerRequest getExtendedServerRequest(String str, JSONObject jSONObject, Context context, boolean z) {
        if (str.equalsIgnoreCase(Defines.RequestPath.GetURL.getPath())) {
            return new ServerRequestCreateUrl(Defines.RequestPath.GetURL, jSONObject, context);
        }
        if (str.equalsIgnoreCase(Defines.RequestPath.RegisterInstall.getPath())) {
            return new ServerRequestRegisterInstall(Defines.RequestPath.RegisterInstall, jSONObject, context, z);
        }
        if (str.equalsIgnoreCase(Defines.RequestPath.RegisterOpen.getPath())) {
            return new ServerRequestRegisterOpen(Defines.RequestPath.RegisterOpen, jSONObject, context, z);
        }
        return null;
    }

    void updateGAdsParams() {
        BRANCH_API_VERSION branchRemoteAPIVersion = getBranchRemoteAPIVersion();
        int lATVal = DeviceInfo.getInstance().getSystemObserver().getLATVal();
        String aid = DeviceInfo.getInstance().getSystemObserver().getAID();
        if (!TextUtils.isEmpty(aid) && (this.prefHelper_.getConsumerProtectionAttributionLevel() == Defines.BranchAttributionLevel.FULL || !this.prefHelper_.isAttributionLevelInitialized())) {
            updateAdvertisingIdsObject(aid);
            replaceHardwareIdOnValidAdvertisingId();
        }
        try {
            if (branchRemoteAPIVersion == BRANCH_API_VERSION.V1) {
                this.params_.put(Defines.Jsonkey.LATVal.getKey(), lATVal);
                if (!TextUtils.isEmpty(aid)) {
                    if (!SystemObserver.isHuaweiMobileServicesAvailable(this.context_) && (this.prefHelper_.getConsumerProtectionAttributionLevel() == Defines.BranchAttributionLevel.FULL || !this.prefHelper_.isAttributionLevelInitialized())) {
                        this.params_.put(Defines.Jsonkey.GoogleAdvertisingID.getKey(), aid);
                    }
                    this.params_.remove(Defines.Jsonkey.UnidentifiedDevice.getKey());
                    return;
                }
                if (payloadContainsDeviceIdentifiers(this.params_) || this.params_.optBoolean(Defines.Jsonkey.UnidentifiedDevice.getKey())) {
                    return;
                }
                this.params_.put(Defines.Jsonkey.UnidentifiedDevice.getKey(), true);
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(Defines.Jsonkey.LimitedAdTracking.getKey(), lATVal);
                if (!TextUtils.isEmpty(aid)) {
                    if (!SystemObserver.isHuaweiMobileServicesAvailable(this.context_) && (this.prefHelper_.getConsumerProtectionAttributionLevel() == Defines.BranchAttributionLevel.FULL || !this.prefHelper_.isAttributionLevelInitialized())) {
                        jSONObjectOptJSONObject.put(Defines.Jsonkey.AAID.getKey(), aid);
                    }
                    jSONObjectOptJSONObject.remove(Defines.Jsonkey.UnidentifiedDevice.getKey());
                    return;
                }
                if (payloadContainsDeviceIdentifiers(jSONObjectOptJSONObject) || jSONObjectOptJSONObject.optBoolean(Defines.Jsonkey.UnidentifiedDevice.getKey())) {
                    return;
                }
                jSONObjectOptJSONObject.put(Defines.Jsonkey.UnidentifiedDevice.getKey(), true);
            }
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private void updateAdvertisingIdsObject(String str) {
        String key;
        try {
            if (SystemObserver.isFireOSDevice()) {
                key = Defines.Jsonkey.FireAdId.getKey();
            } else if (SystemObserver.isHuaweiMobileServicesAvailable(Branch.getInstance().getApplicationContext())) {
                key = Defines.Jsonkey.OpenAdvertisingID.getKey();
            } else {
                key = Defines.Jsonkey.AAID.getKey();
            }
            this.params_.put(Defines.Jsonkey.AdvertisingIDs.getKey(), new JSONObject().put(key, str));
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private void replaceHardwareIdOnValidAdvertisingId() {
        try {
            SystemObserver.UniqueId hardwareID = DeviceInfo.getInstance().getHardwareID();
            this.params_.put(Defines.Jsonkey.HardwareID.getKey(), hardwareID.getId());
            this.params_.put(Defines.Jsonkey.IsHardwareIDReal.getKey(), hardwareID.isReal());
            if (this.params_.has(Defines.Jsonkey.UserData.getKey())) {
                JSONObject jSONObject = this.params_.getJSONObject(Defines.Jsonkey.UserData.getKey());
                if (jSONObject.has(Defines.Jsonkey.AndroidID.getKey())) {
                    jSONObject.put(Defines.Jsonkey.AndroidID.getKey(), hardwareID.getId());
                }
            }
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private boolean payloadContainsDeviceIdentifiers(JSONObject jSONObject) {
        return jSONObject.has(Defines.Jsonkey.AndroidID.getKey()) || jSONObject.has(Defines.Jsonkey.RandomizedDeviceToken.getKey());
    }

    private void updateDeviceInfo() {
        JSONObject jSONObjectOptJSONObject;
        if (getBranchRemoteAPIVersion() != BRANCH_API_VERSION.V2 || (jSONObjectOptJSONObject = this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey())) == null) {
            return;
        }
        try {
            jSONObjectOptJSONObject.put(Defines.Jsonkey.DeveloperIdentity.getKey(), this.prefHelper_.getIdentity());
            jSONObjectOptJSONObject.put(Defines.Jsonkey.RandomizedDeviceToken.getKey(), this.prefHelper_.getRandomizedDeviceToken());
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private void updateRequestMetadata() {
        try {
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = this.prefHelper_.getRequestMetadata().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, this.prefHelper_.getRequestMetadata().get(next));
            }
            JSONObject jSONObjectOptJSONObject = this.params_.optJSONObject(Defines.Jsonkey.Metadata.getKey());
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectOptJSONObject.get(next2));
                }
            }
            if ((this instanceof ServerRequestRegisterInstall) && this.prefHelper_.getInstallMetadata().length() > 0) {
                Iterator<String> itKeys3 = this.prefHelper_.getInstallMetadata().keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    this.params_.putOpt(next3, this.prefHelper_.getInstallMetadata().get(next3));
                }
            }
            this.params_.put(Defines.Jsonkey.Metadata.getKey(), jSONObject);
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException. Could not merge metadata, ignoring user metadata. " + e.getMessage());
        }
    }

    private void updateLimitFacebookTracking() {
        boolean zIsAppTrackingLimited;
        JSONObject jSONObjectOptJSONObject = getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V1 ? this.params_ : this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey());
        if (jSONObjectOptJSONObject == null || !(zIsAppTrackingLimited = this.prefHelper_.isAppTrackingLimited())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(Defines.Jsonkey.limitFacebookTracking.getKey(), Boolean.valueOf(zIsAppTrackingLimited));
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private void updateDisableAdNetworkCallouts() {
        boolean adNetworkCalloutsDisabled;
        JSONObject jSONObjectOptJSONObject = getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V1 ? this.params_ : this.params_.optJSONObject(Defines.Jsonkey.UserData.getKey());
        if (jSONObjectOptJSONObject == null || !(adNetworkCalloutsDisabled = this.prefHelper_.getAdNetworkCalloutsDisabled())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(Defines.Jsonkey.DisableAdNetworkCallouts.getKey(), Boolean.valueOf(adNetworkCalloutsDisabled));
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
        }
    }

    private boolean prioritizeLinkAttribution(JSONObject jSONObject) {
        return Branch.isReferringLinkAttributionForPreinstalledAppsEnabled() && jSONObject.has(Defines.Jsonkey.LinkIdentifier.getKey());
    }

    private void removePreinstallData(JSONObject jSONObject) {
        jSONObject.remove(Defines.PreinstallKey.partner.getKey());
        jSONObject.remove(Defines.PreinstallKey.campaign.getKey());
        jSONObject.remove(Defines.Jsonkey.GooglePlayInstallReferrer.getKey());
    }

    void doFinalUpdateOnMainThread() {
        BranchLogger.v("doFinalUpdateOnMainThread");
        updateRequestMetadata();
        if (shouldUpdateLimitFacebookTracking()) {
            updateLimitFacebookTracking();
        }
        if (shouldAddDMAParams()) {
            addDMAParams();
        }
        addConsumerProtectionAttributionLevel();
        addClientRequestParameters();
    }

    private void addClientRequestParameters() {
        if (this.prefHelper_ != null) {
            try {
                this.params_.put(Defines.Jsonkey.Branch_Sdk_Request_Creation_Time_Stamp.getKey(), this.creation_ts);
                this.params_.put(Defines.Jsonkey.Branch_Sdk_Request_Uuid.getKey(), this.uuid);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    void doFinalUpdateOnBackgroundThread() {
        BranchLogger.v("doFinalUpdateOnBackgroundThread");
        if (this instanceof ServerRequestInitSession) {
            ((ServerRequestInitSession) this).updateLinkReferrerParams();
            if (prioritizeLinkAttribution(this.params_)) {
                removePreinstallData(this.params_);
            }
        }
        updateDeviceInfo();
        updateDisableAdNetworkCallouts();
        if (isGAdsParamsRequired()) {
            updateGAdsParams();
        }
    }

    protected boolean doesAppHasInternetPermission(Context context) {
        int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("android.permission.INTERNET");
        if (iCheckCallingOrSelfPermission != 0) {
            BranchLogger.v("Trouble executing your request. Please add 'android.permission.INTERNET' in your applications manifest file");
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    public void onRequestQueued() {
        this.queueWaitTime_ = System.currentTimeMillis();
    }

    public long getQueueWaitTime() {
        if (this.queueWaitTime_ > 0) {
            return System.currentTimeMillis() - this.queueWaitTime_;
        }
        return 0L;
    }

    public void addProcessWaitLock(PROCESS_WAIT_LOCK process_wait_lock) {
        if (process_wait_lock != null) {
            this.locks_.add(process_wait_lock);
        }
    }

    public void removeProcessWaitLock(PROCESS_WAIT_LOCK process_wait_lock) {
        this.locks_.remove(process_wait_lock);
    }

    public String printWaitLocks() {
        try {
            return Arrays.toString(this.locks_.toArray());
        } catch (ConcurrentModificationException unused) {
            BranchLogger.w("ConcurrentModificationException in printWaitLocks - queue modified during iteration.");
            return "[concurrent-modification]";
        }
    }

    public boolean isWaitingOnProcessToFinish() {
        return this.locks_.size() > 0;
    }

    public void onPreExecute() {
        BranchLogger.v("onPreExecute " + this);
        if ((this instanceof ServerRequestRegisterOpen) || (this instanceof ServerRequestLogEvent)) {
            try {
                ReferringUrlUtility referringUrlUtility = new ReferringUrlUtility(this.prefHelper_);
                referringUrlUtility.parseReferringURL(this.prefHelper_.getExternalIntentUri());
                if (this.prefHelper_.getConsumerProtectionAttributionLevel() == Defines.BranchAttributionLevel.FULL || !this.prefHelper_.isAttributionLevelInitialized()) {
                    JSONObject uRLQueryParamsForRequest = referringUrlUtility.getURLQueryParamsForRequest(this);
                    Iterator<String> itKeys = uRLQueryParamsForRequest.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.params_.put(next, uRLQueryParamsForRequest.get(next));
                    }
                }
            } catch (Exception e) {
                BranchLogger.e("Caught exception in onPreExecute: " + e.getMessage() + " stacktrace " + BranchLogger.stackTraceToString(e));
            }
        }
    }

    protected void updateEnvironment(Context context, JSONObject jSONObject) {
        try {
            String key = (DeviceInfo.getInstance().isPackageInstalled() ? Defines.Jsonkey.NativeApp : Defines.Jsonkey.InstantApp).getKey();
            if (getBranchRemoteAPIVersion() == BRANCH_API_VERSION.V2) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Defines.Jsonkey.UserData.getKey());
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put(Defines.Jsonkey.Environment.getKey(), key);
                    return;
                }
                return;
            }
            jSONObject.put(Defines.Jsonkey.Environment.getKey(), key);
        } catch (Exception e) {
            BranchLogger.d(e.getMessage());
        }
    }

    public BRANCH_API_VERSION getBranchRemoteAPIVersion() {
        return BRANCH_API_VERSION.V1;
    }

    boolean isInitializationOrEventRequest() {
        for (Defines.RequestPath requestPath : initializationAndEventRoutes) {
            if (requestPath.equals(this.requestPath_)) {
                return true;
            }
        }
        return false;
    }
}
