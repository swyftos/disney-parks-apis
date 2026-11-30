package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", "connectionData", "Lct/a;", "operatingStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;Lct/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", "a", "()Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", "Lct/a;", "b", "()Lct/a;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class g {

    @NotNull
    private final ConnectionData connectionData;

    @NotNull
    private final ct.a operatingStatus;

    public g(@NotNull ConnectionData connectionData, @NotNull ct.a aVar) {
        Intrinsics.checkNotNullParameter(connectionData, "connectionData");
        Intrinsics.checkNotNullParameter(aVar, "operatingStatus");
        this.connectionData = connectionData;
        this.operatingStatus = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ConnectionData getConnectionData() {
        return this.connectionData;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ct.a getOperatingStatus() {
        return this.operatingStatus;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return Intrinsics.areEqual(this.connectionData, gVar.connectionData) && this.operatingStatus == gVar.operatingStatus;
    }

    public int hashCode() {
        return (this.connectionData.hashCode() * 31) + this.operatingStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "bondingState: " + this.connectionData.getBondingState() + " , connectionStatus: " + this.connectionData.getConnectionState() + ", operatingStatus: " + this.operatingStatus;
    }
}
