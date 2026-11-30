package com.disney.wdpro.commons.monitor;

import android.text.TextUtils;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.google.common.base.Optional;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReachabilityUrlProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/monitor/ReachabilityUrlProvider;", "", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/google/common/base/Optional;", "Lcom/disney/wdpro/commons/settings/ReachabilityUrlSecretConfig;", "commonsEnvironment", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "(Lcom/google/common/base/Optional;Lcom/disney/wdpro/commons/CommonsEnvironment;)V", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/CommonsEnvironment;", "getConfig", "()Lcom/google/common/base/Optional;", "provideReachabilityUrl", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ReachabilityUrlProvider {
    private final CommonsEnvironment commonsEnvironment;
    private final Optional<ReachabilityUrlSecretConfig> config;

    @Inject
    public ReachabilityUrlProvider(Optional<ReachabilityUrlSecretConfig> optional, CommonsEnvironment commonsEnvironment) {
        Intrinsics.checkNotNullParameter(optional, ConfigurationDownloader.CONFIG_CACHE_NAME);
        Intrinsics.checkNotNullParameter(commonsEnvironment, "commonsEnvironment");
        this.config = optional;
        this.commonsEnvironment = commonsEnvironment;
    }

    public final Optional<ReachabilityUrlSecretConfig> getConfig() {
        return this.config;
    }

    public final CommonsEnvironment getCommonsEnvironment() {
        return this.commonsEnvironment;
    }

    public final String provideReachabilityUrl() {
        if (this.config.isPresent() && !TextUtils.isEmpty(((ReachabilityUrlSecretConfig) this.config.get()).getReachabilityUrl())) {
            return ((ReachabilityUrlSecretConfig) this.config.get()).getReachabilityUrl();
        }
        if (!TextUtils.isEmpty(this.commonsEnvironment.getReachabilityUrl())) {
            String reachabilityUrl = this.commonsEnvironment.getReachabilityUrl();
            Intrinsics.checkNotNullExpressionValue(reachabilityUrl, "commonsEnvironment.reachabilityUrl");
            return reachabilityUrl;
        }
        String serviceBaseUrl = this.commonsEnvironment.getServiceBaseUrl();
        Intrinsics.checkNotNullExpressionValue(serviceBaseUrl, "commonsEnvironment.serviceBaseUrl");
        return serviceBaseUrl;
    }
}
