package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitOptions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR@\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/InitOptions;", "", "()V", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/adobe/marketing/mobile/ConfigType;", "getConfig$core_phoneRelease", "()Lcom/adobe/marketing/mobile/ConfigType;", "setConfig$core_phoneRelease", "(Lcom/adobe/marketing/mobile/ConfigType;)V", "value", "", "", "lifecycleAdditionalContextData", "getLifecycleAdditionalContextData", "()Ljava/util/Map;", "setLifecycleAdditionalContextData", "(Ljava/util/Map;)V", "lifecycleAutomaticTrackingEnabled", "", "getLifecycleAutomaticTrackingEnabled", "()Z", "setLifecycleAutomaticTrackingEnabled", "(Z)V", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class InitOptions {
    private Map<String, String> lifecycleAdditionalContextData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private boolean lifecycleAutomaticTrackingEnabled = true;
    private /* synthetic */ ConfigType config = ConfigType.Bundled.INSTANCE;

    @JvmStatic
    public static final InitOptions configureWithAppID(String str) {
        return INSTANCE.configureWithAppID(str);
    }

    @JvmStatic
    public static final InitOptions configureWithFileInAssets(String str) {
        return INSTANCE.configureWithFileInAssets(str);
    }

    @JvmStatic
    public static final InitOptions configureWithFileInPath(String str) {
        return INSTANCE.configureWithFileInPath(str);
    }

    public final boolean getLifecycleAutomaticTrackingEnabled() {
        return this.lifecycleAutomaticTrackingEnabled;
    }

    public final void setLifecycleAutomaticTrackingEnabled(boolean z) {
        this.lifecycleAutomaticTrackingEnabled = z;
    }

    public final Map<String, String> getLifecycleAdditionalContextData() {
        return this.lifecycleAdditionalContextData;
    }

    public final void setLifecycleAdditionalContextData(Map<String, String> map) {
        this.lifecycleAdditionalContextData = map != null ? MapsKt.toMap(map) : null;
    }

    /* JADX INFO: renamed from: getConfig$core_phoneRelease, reason: from getter */
    public final ConfigType getConfig() {
        return this.config;
    }

    public final void setConfig$core_phoneRelease(ConfigType configType) {
        Intrinsics.checkNotNullParameter(configType, "<set-?>");
        this.config = configType;
    }

    /* JADX INFO: compiled from: InitOptions.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/InitOptions$Companion;", "", "()V", "configureWithAppID", "Lcom/adobe/marketing/mobile/InitOptions;", "appID", "", "configureWithFileInAssets", "filePath", "configureWithFileInPath", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final InitOptions configureWithAppID(String appID) {
            Intrinsics.checkNotNullParameter(appID, "appID");
            InitOptions initOptions = new InitOptions();
            initOptions.setConfig$core_phoneRelease(new ConfigType.AppID(appID));
            return initOptions;
        }

        @JvmStatic
        public final InitOptions configureWithFileInPath(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            InitOptions initOptions = new InitOptions();
            initOptions.setConfig$core_phoneRelease(new ConfigType.FileInPath(filePath));
            return initOptions;
        }

        @JvmStatic
        public final InitOptions configureWithFileInAssets(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            InitOptions initOptions = new InitOptions();
            initOptions.setConfig$core_phoneRelease(new ConfigType.FileInAssets(filePath));
            return initOptions;
        }
    }
}
