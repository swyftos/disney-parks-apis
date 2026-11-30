package com.disney.wdpro.dlr.settings;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0003¨\u0006\t"}, d2 = {"toFlutterMap", "", "", "", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "applyFlutterSetting", "", "key", "value", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DLRSecretConfigFlutterBridgeKt {
    public static final void applyFlutterSetting(@NotNull DLRSecretConfig dLRSecretConfig, @NotNull String str, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(dLRSecretConfig, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        DLRSecretConfigFlutterBridge.applyFlutterSetting(dLRSecretConfig, str, obj);
    }

    @NotNull
    public static final Map<String, Object> toFlutterMap(@NotNull DLRSecretConfig dLRSecretConfig) {
        Intrinsics.checkNotNullParameter(dLRSecretConfig, "<this>");
        return DLRSecretConfigFlutterBridge.toFlutterMap(dLRSecretConfig);
    }
}
