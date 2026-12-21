package com.disney.wdpro.commons.monitor;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.google.common.base.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReachabilityUrlProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/monitor/ReachabilityUrlProvider;", "", "Lcom/google/common/base/Optional;", "Lcom/disney/wdpro/commons/settings/ReachabilityUrlSecretConfig;", "config", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "commonsEnvironment", "<init>", "(Lcom/google/common/base/Optional;Lcom/disney/wdpro/commons/CommonsEnvironment;)V", "Lcom/google/common/base/Optional;", "getConfig", "()Lcom/google/common/base/Optional;", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/CommonsEnvironment;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ReachabilityUrlProvider {
    private final CommonsEnvironment commonsEnvironment;
    private final Optional<ReachabilityUrlSecretConfig> config;

    @Inject
    public ReachabilityUrlProvider(Optional<ReachabilityUrlSecretConfig> optional, CommonsEnvironment commonsEnvironment) {
        Intrinsics.checkNotNullParameter(optional, "config");
        Intrinsics.checkNotNullParameter(commonsEnvironment, "commonsEnvironment");
        this.config = optional;
        this.commonsEnvironment = commonsEnvironment;
    }
}
