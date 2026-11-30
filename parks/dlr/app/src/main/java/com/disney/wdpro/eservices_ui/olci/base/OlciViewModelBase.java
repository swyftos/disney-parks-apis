package com.disney.wdpro.eservices_ui.olci.base;

import androidx.lifecycle.d0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/base/OlciViewModelBase;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;)V", "", "hasNetworkConnection", "()Z", "", "startNetworkMonitoring", "()V", "stopNetworkMonitoring", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OlciViewModelBase extends r1 implements d0 {
    public static final int $stable = 8;

    @NotNull
    private final v reachabilityMonitor;

    public OlciViewModelBase(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.reachabilityMonitor = vVar;
    }

    @NotNull
    public final v getReachabilityMonitor() {
        return this.reachabilityMonitor;
    }

    protected final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    public final void startNetworkMonitoring() {
        this.reachabilityMonitor.z();
    }

    public final void stopNetworkMonitoring() {
        this.reachabilityMonitor.A();
    }
}
