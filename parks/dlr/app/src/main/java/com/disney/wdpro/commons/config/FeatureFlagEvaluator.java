package com.disney.wdpro.commons.config;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;", "", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", "", "flagName", "", "evaluateFlag", "(Ljava/lang/String;)Z", "inverse", "evaluate", "(Ljava/lang/String;Z)Z", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FeatureFlagEvaluator {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @Inject
    public FeatureFlagEvaluator(@NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    public static /* synthetic */ boolean evaluate$default(FeatureFlagEvaluator featureFlagEvaluator, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return featureFlagEvaluator.evaluate(str, z);
    }

    private final boolean evaluateFlag(String flagName) {
        Boolean asBoolean = RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, flagName);
        if (!(asBoolean != null ? asBoolean.booleanValue() : false)) {
            return false;
        }
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, flagName + "_minAppVersion");
        if (asString != null && !this.appVersionUtils.b(asString, false)) {
            return false;
        }
        String asString2 = RemoteConfigurationKt.getAsString(this.remoteConfiguration, flagName + "_maxAppVersion");
        return asString2 == null || this.appVersionUtils.a(asString2, false);
    }

    public final boolean evaluate(@Nullable String flagName, boolean inverse) {
        if (flagName == null || StringsKt.isBlank(flagName)) {
            return !inverse;
        }
        boolean zEvaluateFlag = evaluateFlag(flagName);
        if (inverse) {
            return !zEvaluateFlag;
        }
        return zEvaluateFlag;
    }
}
