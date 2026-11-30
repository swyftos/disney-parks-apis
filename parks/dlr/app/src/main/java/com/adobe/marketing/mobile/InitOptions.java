package com.adobe.marketing.mobile;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nRF\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/InitOptions;", "", "<init>", "()V", "", "a", "Z", "getLifecycleAutomaticTrackingEnabled", "()Z", "setLifecycleAutomaticTrackingEnabled", "(Z)V", "lifecycleAutomaticTrackingEnabled", "", "", "value", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "setLifecycleAdditionalContextData", "(Ljava/util/Map;)V", "lifecycleAdditionalContextData", "Lcom/adobe/marketing/mobile/ConfigType;", "c", "Lcom/adobe/marketing/mobile/ConfigType;", "getConfig$core_phoneRelease", "()Lcom/adobe/marketing/mobile/ConfigType;", "setConfig$core_phoneRelease", "(Lcom/adobe/marketing/mobile/ConfigType;)V", "config", "d", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InitOptions {
    public static final int e = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private Map<String, String> lifecycleAdditionalContextData;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean lifecycleAutomaticTrackingEnabled = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private /* synthetic */ ConfigType config = ConfigType.Bundled.a;

    @Nullable
    public final Map<String, String> a() {
        return this.lifecycleAdditionalContextData;
    }
}
