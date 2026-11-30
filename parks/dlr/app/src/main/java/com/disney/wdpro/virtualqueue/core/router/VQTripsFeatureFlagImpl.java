package com.disney.wdpro.virtualqueue.core.router;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQConfigurationRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQRawCmsConfiguration;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlagImpl;", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;", "configRepository", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "vqSecretConfig", "<init>", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;)V", "", "isTripsCreatePartyEnabled", "()Z", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/configuration/VQConfigurationRepository;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/virtualqueue/core/settings/VQSecretConfig;", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VQTripsFeatureFlagImpl implements VQTripsFeatureFlag {

    @NotNull
    private static final String TAG = "VQTripsFeatureFlag";

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final VQConfigurationRepository configRepository;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final VQSecretConfig vqSecretConfig;
    public static final int $stable = 8;

    @Inject
    public VQTripsFeatureFlagImpl(@NotNull VQConfigurationRepository vQConfigurationRepository, @NotNull RemoteConfiguration remoteConfiguration, @NotNull a aVar, @NotNull VQSecretConfig vQSecretConfig) {
        Intrinsics.checkNotNullParameter(vQConfigurationRepository, "configRepository");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(vQSecretConfig, "vqSecretConfig");
        this.configRepository = vQConfigurationRepository;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.vqSecretConfig = vQSecretConfig;
    }

    @Override // com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag
    public boolean isTripsCreatePartyEnabled() {
        if (this.vqSecretConfig.getVqPartyRacEnabled()) {
            return true;
        }
        try {
            VQRawCmsConfiguration configuration = this.configRepository.getConfiguration();
            String minAppVersionForTripsFeature = configuration != null ? configuration.getMinAppVersionForTripsFeature() : null;
            boolean z = (minAppVersionForTripsFeature == null || minAppVersionForTripsFeature.length() == 0 || !this.appVersionUtils.b(minAppVersionForTripsFeature, false)) ? false : true;
            String str = (String) this.remoteConfiguration.getAsType(VirtualQueueConstants.RC_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR, String.class);
            return z && (str != null && str.length() != 0 && this.appVersionUtils.b(str, false));
        } catch (Exception unused) {
            return false;
        }
    }
}
