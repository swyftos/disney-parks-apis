package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OrchestratorConnectionManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionManagerConfig;", "", "", "ttl", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTtl", "()J", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConnectionManagerConfig {
    private final long ttl;

    public ConnectionManagerConfig() {
        this(0L, 1, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConnectionManagerConfig) && this.ttl == ((ConnectionManagerConfig) other).ttl;
    }

    public int hashCode() {
        return Long.hashCode(this.ttl);
    }

    public String toString() {
        return "ConnectionManagerConfig(ttl=" + this.ttl + ')';
    }

    public ConnectionManagerConfig(long j) {
        this.ttl = j;
    }

    public /* synthetic */ ConnectionManagerConfig(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS : j);
    }
}
