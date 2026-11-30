package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import android.os.Handler;
import android.os.HandlerThread;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardProviderImpl;", "Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardProvider;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "isOnProperty", "", "()Z", "setOnProperty", "(Z)V", "isLoggedIn", "setLoggedIn", "getVirtualQueueDashboardDataModel", "", "callback", "Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardListener;", "loadDashboard", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueDashboardProviderImpl implements VirtualQueueDashboardProvider {
    public static final long RETRY_DELAY = 10000;
    private boolean isLoggedIn;
    private boolean isOnProperty;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Inject
    public VirtualQueueDashboardProviderImpl(@NotNull RemoteConfiguration remoteConfiguration, @NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.remoteConfiguration = remoteConfiguration;
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVirtualQueueDashboardDataModel$lambda$0(boolean z, VirtualQueueDashboardProviderImpl virtualQueueDashboardProviderImpl, VirtualQueueDashboardListener virtualQueueDashboardListener) {
        if (z) {
            virtualQueueDashboardProviderImpl.loadDashboard(virtualQueueDashboardListener);
        }
    }

    private final boolean loadDashboard(VirtualQueueDashboardListener callback) {
        this.vqThemer.refreshDocuments(CollectionsKt.emptyList());
        VirtualQueueDashboardDataModelImpl virtualQueueDashboardDataModelImpl = new VirtualQueueDashboardDataModelImpl(this.vqThemer);
        VirtualQueueDashboardDataRefreshResult virtualQueueDashboardDataRefreshResult = new VirtualQueueDashboardDataRefreshResult(virtualQueueDashboardDataModelImpl.getHasValidData(), virtualQueueDashboardDataModelImpl);
        t<VirtualQueueDashboardDataRefreshResult> tVar = new t<VirtualQueueDashboardDataRefreshResult>() { // from class: com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProviderImpl$loadDashboard$response$1
        };
        tVar.setResult(virtualQueueDashboardDataRefreshResult);
        tVar.setResult(virtualQueueDashboardDataModelImpl.getHasValidData());
        callback.onChange(tVar);
        return virtualQueueDashboardDataModelImpl.getHasValidData();
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider
    public void getVirtualQueueDashboardDataModel(@NotNull final VirtualQueueDashboardListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean bool = (Boolean) this.remoteConfiguration.getAsType(VirtualQueueConstants.RC_ENABLE_VQ_DASHBOARD_ENTRY_POINT, Boolean.TYPE);
        boolean zLoadDashboard = false;
        final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (zBooleanValue) {
            zLoadDashboard = loadDashboard(callback);
        } else {
            t<VirtualQueueDashboardDataRefreshResult> tVar = new t<VirtualQueueDashboardDataRefreshResult>() { // from class: com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProviderImpl$getVirtualQueueDashboardDataModel$response$1
            };
            VirtualQueueThemer virtualQueueThemer = null;
            tVar.setResult(new VirtualQueueDashboardDataRefreshResult(false, new VirtualQueueDashboardDataModelImpl(virtualQueueThemer, 1, virtualQueueThemer)));
            tVar.setResult(false);
            callback.onChange(tVar);
        }
        if (zLoadDashboard) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("GetDashboardDataThread");
        handlerThread.start();
        new Handler(handlerThread.getLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.manager.dashboard.a
            @Override // java.lang.Runnable
            public final void run() {
                VirtualQueueDashboardProviderImpl.getVirtualQueueDashboardDataModel$lambda$0(zBooleanValue, this, callback);
            }
        }, RETRY_DELAY);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider
    /* JADX INFO: renamed from: isLoggedIn, reason: from getter */
    public boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider
    /* JADX INFO: renamed from: isOnProperty, reason: from getter */
    public boolean getIsOnProperty() {
        return this.isOnProperty;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider
    public void setLoggedIn(boolean z) {
        this.isLoggedIn = z;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardProvider
    public void setOnProperty(boolean z) {
        this.isOnProperty = z;
    }
}
