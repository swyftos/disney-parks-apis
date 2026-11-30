package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActionsImpl;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCardAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCardImpl;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\b\u0010\u000b\u001a\u00020\fH\u0007J%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/HubLandingFragmentModule;", "", "<init>", "()V", "providePeekViewActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "peekViewActionsImpl", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActionsImpl;", "providePeekViewActions$virtual_queue_lib_release", "provideSelectQueueCard", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;", "provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "actions", "provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release", "provideSelectQueueMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "secretTapAdapterFactory", "selectQueueCardAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;", "provideSelectQueueMainAdapterFactory$virtual_queue_lib_release", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HubLandingFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final PeekViewActions providePeekViewActions$virtual_queue_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull PeekViewActionsImpl peekViewActionsImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(peekViewActionsImpl, "peekViewActionsImpl");
        Object objCreateProxy = proxyFactory.createProxy(peekViewActionsImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PeekViewActions) objCreateProxy;
    }

    @NotNull
    public final SelectQueueCard provideSelectQueueCard() {
        return new SelectQueueCardImpl();
    }

    @NotNull
    public final SelectQueueMainAdapter.Factory provideSelectQueueMainAdapterFactory$virtual_queue_lib_release(@NotNull VirtualQueueSecretTapAdapter.Factory secretTapAdapterFactory, @NotNull SelectQueueCardAdapter.Factory selectQueueCardAdapterFactory) {
        Intrinsics.checkNotNullParameter(secretTapAdapterFactory, "secretTapAdapterFactory");
        Intrinsics.checkNotNullParameter(selectQueueCardAdapterFactory, "selectQueueCardAdapterFactory");
        return new SelectQueueMainAdapter.Factory(secretTapAdapterFactory, selectQueueCardAdapterFactory);
    }

    @NotNull
    public final VirtualQueueSecretTapAdapter.Factory provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(@NotNull VirtualQueueThemer vqThemer, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull PeekViewActions actions) {
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new VirtualQueueSecretTapAdapter.Factory(vqThemer, virtualQueueAnalytics, actions);
    }
}
