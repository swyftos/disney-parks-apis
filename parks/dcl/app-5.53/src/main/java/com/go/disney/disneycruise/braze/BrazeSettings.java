package com.go.disney.disneycruise.braze;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.R$raw;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrazeSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/braze/BrazeSettings;", "", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;Landroid/content/Context;)V", "", "resId", "Ljava/io/Reader;", "readFile", "(I)Ljava/io/Reader;", "", "environment", "", "saveCurrentEnvironmentToPreferences", "(Ljava/lang/String;)V", "readCurrentEnvironmentFromPreferences", "()Ljava/lang/String;", "getDefaultEnvironmentAndSave", "getDefaultEnvironment", "Lcom/go/disney/disneycruise/braze/BrazeEnvironment;", "getDefaultBrazeEnvironment", "()Lcom/go/disney/disneycruise/braze/BrazeEnvironment;", "getEnvironment", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Landroid/content/Context;", "", "availableEnvironments", "Ljava/util/Map;", "value", "currentEnvironment", "Ljava/lang/String;", "getCurrentEnvironment", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class BrazeSettings {
    private final Map<String, BrazeEnvironment> availableEnvironments;
    private final Context context;
    private String currentEnvironment;
    private final ParkAppConfiguration parkAppConfiguration;
    public static final int $stable = 8;

    @Inject
    public BrazeSettings(ParkAppConfiguration parkAppConfiguration, Context context) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        this.parkAppConfiguration = parkAppConfiguration;
        this.context = context;
        this.availableEnvironments = (Map) GsonInstrumentation.fromJson(new Gson(), readFile(R$raw.environments_braze), new TypeToken<Map<String, ? extends BrazeEnvironment>>() { // from class: com.go.disney.disneycruise.braze.BrazeSettings$mapType$1
        }.getType());
        String currentEnvironmentFromPreferences = readCurrentEnvironmentFromPreferences();
        this.currentEnvironment = currentEnvironmentFromPreferences == null ? getDefaultEnvironmentAndSave() : currentEnvironmentFromPreferences;
    }

    private final Reader readFile(int resId) {
        InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(resId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return new InputStreamReader(inputStreamOpenRawResource, StandardCharsets.UTF_8);
    }

    private final void saveCurrentEnvironmentToPreferences(String environment) {
        this.context.getSharedPreferences("dclBrazeSettings", 0).edit().putString("current_env", environment).apply();
    }

    private final String readCurrentEnvironmentFromPreferences() {
        return this.context.getSharedPreferences("dclBrazeSettings", 0).getString("current_env", null);
    }

    private final String getDefaultEnvironmentAndSave() {
        String defaultEnvironment = getDefaultEnvironment();
        if (!this.availableEnvironments.containsKey(defaultEnvironment)) {
            throw new IllegalArgumentException("The selected default environment is not available.");
        }
        saveCurrentEnvironmentToPreferences(defaultEnvironment);
        return defaultEnvironment;
    }

    private final String getDefaultEnvironment() {
        if (!Intrinsics.areEqual("release", this.parkAppConfiguration.getAppBuildInfo())) {
            String string = this.context.getResources().getString(R$string.default_braze_environment);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getResources().getString(R$string.production_level_env);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final BrazeEnvironment getEnvironment() {
        BrazeEnvironment brazeEnvironment = this.availableEnvironments.get(this.currentEnvironment);
        return brazeEnvironment == null ? getDefaultBrazeEnvironment() : brazeEnvironment;
    }

    private final BrazeEnvironment getDefaultBrazeEnvironment() {
        String string = this.context.getString(R$string.default_braze_api_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.default_braze_fcm_sender_id);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new BrazeEnvironment(string, string2);
    }
}
