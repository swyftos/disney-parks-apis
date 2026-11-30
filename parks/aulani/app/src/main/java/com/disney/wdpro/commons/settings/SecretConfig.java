package com.disney.wdpro.commons.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.dlog.DLog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: SecretConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 82\u00020\u0001:\u000389:B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J-\u0010-\u001a\u0002H.\"\b\b\u0000\u0010.*\u00020\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H.002\u0006\u0010\u0002\u001a\u00020\u0003H\u0012¢\u0006\u0002\u00101J\u0017\u00102\u001a\u0002H.\"\b\b\u0000\u0010.*\u00020\u0000H\u0016¢\u0006\u0002\u00103J\u0017\u00104\u001a\u0002H.\"\b\b\u0000\u0010.*\u00020\u0000H\u0016¢\u0006\u0002\u00103J\u0012\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020\nH\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u000e\u0010\u001b\u001a\u00020\u001cX\u0092\u000e¢\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R$\u0010$\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R$\u0010'\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u001d@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R$\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u000f¨\u0006;"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig;", "", "context", "Landroid/content/Context;", "preferencesName", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "value", "", "displayPropertyBoundsEnabled", "getDisplayPropertyBoundsEnabled", "()Z", "setDisplayPropertyBoundsEnabled", "(Z)V", "localCouchbaseEnabled", "getLocalCouchbaseEnabled", "setLocalCouchbaseEnabled", "localCouchbaseUrl", "getLocalCouchbaseUrl", "()Ljava/lang/String;", "setLocalCouchbaseUrl", "(Ljava/lang/String;)V", "locationMock", "getLocationMock", "setLocationMock", AssuranceConstants.AssuranceEventType.LOG, "Lcom/disney/wdpro/commons/settings/SecretConfig$Log;", "", "logLevel", "getLogLevel", "()I", "setLogLevel", "(I)V", "getPreferencesName", "selectedEnvironment", "getSelectedEnvironment", "setSelectedEnvironment", "serviceTimeout", "getServiceTimeout", "setServiceTimeout", "softLaunchEnabled", "getSoftLaunchEnabled", "setSoftLaunchEnabled", "deserialize", "T", "ofClass", "Ljava/lang/Class;", "(Ljava/lang/Class;Landroid/content/Context;)Lcom/disney/wdpro/commons/settings/SecretConfig;", "fetch", "()Lcom/disney/wdpro/commons/settings/SecretConfig;", "restoreDefault", "save", "", "runSynchronous", "Companion", "FeatureState", "Log", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class SecretConfig {
    private static final String CURRENT_ENV = "current_env";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PREFS_NAME = "settings";
    private final transient Context context;
    private boolean displayPropertyBoundsEnabled;
    private boolean localCouchbaseEnabled;
    private String localCouchbaseUrl;
    private String locationMock;
    private Log log;
    private final transient String preferencesName;
    private String selectedEnvironment;
    private int serviceTimeout;
    private boolean softLaunchEnabled;

    /* JADX WARN: Illegal instructions before constructor call */
    public SecretConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = null;
        this(context, str, 2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretConfig deserialize$lambda$0(SecretConfig secretConfig, Type type) {
        Intrinsics.checkNotNullParameter(secretConfig, "$thisSecretConfig");
        return secretConfig;
    }

    public SecretConfig(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "preferencesName");
        this.context = context;
        this.preferencesName = str;
        this.log = new Log();
        this.selectedEnvironment = "";
        String string = getContext().getString(R.string.default_couchbase_url);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.default_couchbase_url)");
        this.localCouchbaseUrl = string;
    }

    public Context getContext() {
        return this.context;
    }

    public /* synthetic */ SecretConfig(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? PREFS_NAME : str);
    }

    public String getPreferencesName() {
        return this.preferencesName;
    }

    public String getSelectedEnvironment() {
        return this.selectedEnvironment;
    }

    public void setSelectedEnvironment(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.selectedEnvironment = str;
        save(true);
    }

    public int getServiceTimeout() {
        return this.serviceTimeout;
    }

    public void setServiceTimeout(int i) {
        this.serviceTimeout = i;
        save$default(this, false, 1, null);
    }

    public boolean getSoftLaunchEnabled() {
        return this.softLaunchEnabled;
    }

    public void setSoftLaunchEnabled(boolean z) {
        this.softLaunchEnabled = z;
        save$default(this, false, 1, null);
    }

    public boolean getDisplayPropertyBoundsEnabled() {
        return this.displayPropertyBoundsEnabled;
    }

    public void setDisplayPropertyBoundsEnabled(boolean z) {
        this.displayPropertyBoundsEnabled = z;
        save$default(this, false, 1, null);
    }

    public int getLogLevel() {
        return this.log.getLevel();
    }

    public void setLogLevel(int i) {
        this.log.setLevel$android_ref_commons_release(i);
        save$default(this, false, 1, null);
    }

    public String getLocationMock() {
        return this.locationMock;
    }

    public void setLocationMock(String str) {
        this.locationMock = str;
        save$default(this, false, 1, null);
    }

    public boolean getLocalCouchbaseEnabled() {
        return this.localCouchbaseEnabled;
    }

    public void setLocalCouchbaseEnabled(boolean z) {
        this.localCouchbaseEnabled = z;
        save$default(this, false, 1, null);
    }

    public String getLocalCouchbaseUrl() {
        return this.localCouchbaseUrl;
    }

    public void setLocalCouchbaseUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.localCouchbaseUrl = str;
        save$default(this, false, 1, null);
    }

    /* JADX INFO: compiled from: SecretConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig$Log;", "", "()V", "level", "", "getLevel$android_ref_commons_release", "()I", "setLevel$android_ref_commons_release", "(I)V", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    private static final class Log {
        private int level;

        /* JADX INFO: renamed from: getLevel$android_ref_commons_release, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public final void setLevel$android_ref_commons_release(int i) {
            this.level = i;
        }
    }

    public <T extends SecretConfig> T fetch() {
        T t = (T) deserialize(getClass(), getContext());
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.wdpro.commons.settings.SecretConfig.fetch");
        return t;
    }

    public static /* synthetic */ void save$default(SecretConfig secretConfig, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        secretConfig.save(z);
    }

    public void save(boolean runSynchronous) {
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences(getPreferencesName(), 0).edit();
        Gson gson = new Gson();
        SharedPreferences.Editor editorPutString = editorEdit.putString(CURRENT_ENV, !(gson instanceof Gson) ? gson.toJson(this) : GsonInstrumentation.toJson(gson, this));
        if (runSynchronous) {
            editorPutString.commit();
        } else {
            editorPutString.apply();
        }
        DLog.d("Config saved to preferences", this);
    }

    public <T extends SecretConfig> T restoreDefault() {
        getContext().getApplicationContext().getSharedPreferences(getPreferencesName(), 0).edit().clear().apply();
        DLog.d("Config preferences cleared", this);
        return (T) fetch();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends SecretConfig> T deserialize(Class<T> ofClass, Context context) {
        String string = context.getApplicationContext().getSharedPreferences(getPreferencesName(), 0).getString(CURRENT_ENV, null);
        if (string == null) {
            string = INSTANCE.getRawAsString(context, R.raw.default_config);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.disney.wdpro.commons.settings.SecretConfig.deserialize");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(getClass(), new InstanceCreator() { // from class: com.disney.wdpro.commons.settings.SecretConfig$$ExternalSyntheticLambda0
            public final Object createInstance(Type type) {
                return SecretConfig.deserialize$lambda$0(this.f$0, type);
            }
        }).create();
        if (gsonCreate instanceof Gson) {
            GsonInstrumentation.fromJson(gsonCreate, string, ofClass);
            return this;
        }
        gsonCreate.fromJson(string, ofClass);
        return this;
    }

    /* JADX INFO: compiled from: SecretConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig$Companion;", "", "()V", "CURRENT_ENV", "", "PREFS_NAME", "getRawAsString", "context", "Landroid/content/Context;", "resId", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getRawAsString(Context context, int resId) {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "context.resources.openRawResource(resId)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        }
    }

    /* JADX INFO: compiled from: SecretConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "REMOTE_CONFIG", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum FeatureState {
        ENABLED,
        DISABLED,
        REMOTE_CONFIG;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final List<String> stateNames;

        @JvmStatic
        public static final FeatureState from(String str) {
            return INSTANCE.from(str);
        }

        public static final List<String> getStateNames() {
            return INSTANCE.getStateNames();
        }

        static {
            FeatureState[] featureStateArrValues = values();
            ArrayList arrayList = new ArrayList(featureStateArrValues.length);
            for (FeatureState featureState : featureStateArrValues) {
                arrayList.add(featureState.name());
            }
            stateNames = arrayList;
        }

        /* JADX INFO: compiled from: SecretConfig.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState$Companion;", "", "()V", "stateNames", "", "", "getStateNames$annotations", "getStateNames", "()Ljava/util/List;", "from", "Lcom/disney/wdpro/commons/settings/SecretConfig$FeatureState;", "stateName", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public static /* synthetic */ void getStateNames$annotations() {
            }

            private Companion() {
            }

            public final List<String> getStateNames() {
                return FeatureState.stateNames;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0021 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:11:0x0022  */
            @JvmStatic
            public final FeatureState from(String stateName) {
                Intrinsics.checkNotNullParameter(stateName, "stateName");
                for (FeatureState featureState : FeatureState.values()) {
                    if (Intrinsics.areEqual(featureState.name(), stateName)) {
                        if (featureState != null) {
                            return featureState;
                        }
                        throw new IllegalArgumentException("The " + stateName + " doesn't correspond to any of the FeatureState enum values");
                    }
                }
                featureState = null;
                if (featureState != null) {
                    return featureState;
                }
                throw new IllegalArgumentException("The " + stateName + " doesn't correspond to any of the FeatureState enum values");
            }
        }
    }
}
