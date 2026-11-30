package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.ble.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondingState", "Lot/a;", "connectionState", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/m;Lot/a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "a", "()Lcom/disney/wdpro/hawkeye/headless/ble/m;", "Lot/a;", "b", "()Lot/a;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class ConnectionData {

    @NotNull
    private final m bondingState;

    @NotNull
    private final ot.a connectionState;

    public ConnectionData(@NotNull m mVar, @NotNull ot.a aVar) {
        Intrinsics.checkNotNullParameter(mVar, "bondingState");
        Intrinsics.checkNotNullParameter(aVar, "connectionState");
        this.bondingState = mVar;
        this.connectionState = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final m getBondingState() {
        return this.bondingState;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ot.a getConnectionState() {
        return this.connectionState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionData)) {
            return false;
        }
        ConnectionData connectionData = (ConnectionData) other;
        return this.bondingState == connectionData.bondingState && Intrinsics.areEqual(this.connectionState, connectionData.connectionState);
    }

    public int hashCode() {
        return (this.bondingState.hashCode() * 31) + this.connectionState.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConnectionData(bondingState=" + this.bondingState + ", connectionState=" + this.connectionState + ")";
    }
}
