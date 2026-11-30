package com.disney.wdpro.commons.monitor;

import android.text.TextUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/monitor/x;", "", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/commons/settings/d;", com.disney.wdpro.dash.dao.t.CONFIG_PROPERTY, "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "<init>", "(Lcom/google/common/base/p;Lcom/disney/wdpro/commons/j;)V", "", "a", "()Ljava/lang/String;", "Lcom/google/common/base/p;", "getConfig", "()Lcom/google/common/base/p;", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x {

    @NotNull
    private final com.disney.wdpro.commons.j commonsEnvironment;

    @NotNull
    private final com.google.common.base.p<com.disney.wdpro.commons.settings.d> config;

    @Inject
    public x(@NotNull com.google.common.base.p<com.disney.wdpro.commons.settings.d> pVar, @NotNull com.disney.wdpro.commons.j jVar) {
        Intrinsics.checkNotNullParameter(pVar, com.disney.wdpro.dash.dao.t.CONFIG_PROPERTY);
        Intrinsics.checkNotNullParameter(jVar, "commonsEnvironment");
        this.config = pVar;
        this.commonsEnvironment = jVar;
    }

    @NotNull
    public final String a() {
        if (this.config.d() && !TextUtils.isEmpty(((com.disney.wdpro.commons.settings.d) this.config.c()).getReachabilityUrl())) {
            return ((com.disney.wdpro.commons.settings.d) this.config.c()).getReachabilityUrl();
        }
        if (TextUtils.isEmpty(this.commonsEnvironment.getReachabilityUrl())) {
            String serviceBaseUrl = this.commonsEnvironment.getServiceBaseUrl();
            Intrinsics.checkNotNullExpressionValue(serviceBaseUrl, "getServiceBaseUrl(...)");
            return serviceBaseUrl;
        }
        String reachabilityUrl = this.commonsEnvironment.getReachabilityUrl();
        Intrinsics.checkNotNullExpressionValue(reachabilityUrl, "getReachabilityUrl(...)");
        return reachabilityUrl;
    }
}
