package com.disney.wdpro.virtualqueue.core.di.module;

import android.content.Context;
import android.graphics.Point;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.commons.deeplink.f;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActionsImpl;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001f\u0010 JQ\u0010.\u001a\u00020+2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$2\b\b\u0001\u0010'\u001a\u00020&2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001eH\u0001¢\u0006\u0004\b,\u0010-J\u001f\u00104\u001a\u0002012\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020+H\u0001¢\u0006\u0004\b2\u00103J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020:2\u0006\u00106\u001a\u000205H\u0007¢\u0006\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/MyQueueFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActionsImpl;", "peekViewActionsImpl", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "providePeekViewActions$virtual_queue_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActionsImpl;)Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "providePeekViewActions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "actions", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;)Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$Factory;", "providesPartyGuestAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$Factory;", "providesPartyGuestAdapterFactory", "partyGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;", "providesPartyListAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$Factory;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;", "providesPartyListAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Landroid/graphics/Point;", "screenSize", "Lcom/disney/wdpro/commons/deeplink/f;", "deepLinkConfig", "partyListAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PositionAdapter$Factory;", "providesPositionAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Landroid/graphics/Point;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/commons/deeplink/f;Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PositionAdapter$Factory;", "providesPositionAdapterFactory", "secretTapFactory", "positionAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "providesQueuesPositionsAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/my_queues/PositionAdapter$Factory;)Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "providesQueuesPositionsAdapterFactory", "Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;", "fragment", "Landroidx/recyclerview/widget/LinearLayoutManager;", "provideLinearLayoutManager", "(Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;)Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "providePtrMyQueuesHeader", "(Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyQueueFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final LinearLayoutManager provideLinearLayoutManager(@NotNull MyQueuesFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new LinearLayoutManager(fragment.requireContext());
    }

    @NotNull
    public final PeekViewActions providePeekViewActions$virtual_queue_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull PeekViewActionsImpl peekViewActionsImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(peekViewActionsImpl, "peekViewActionsImpl");
        Object objCreateProxy = proxyFactory.createProxy(peekViewActionsImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PeekViewActions) objCreateProxy;
    }

    @NotNull
    public final PtrMyQueuesHeader providePtrMyQueuesHeader(@NotNull MyQueuesFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new PtrMyQueuesHeader(contextRequireContext);
    }

    @NotNull
    public final VirtualQueueSecretTapAdapter.Factory provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(@NotNull VirtualQueueThemer vqThemer, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull PeekViewActions actions) {
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new VirtualQueueSecretTapAdapter.Factory(vqThemer, virtualQueueAnalytics, actions);
    }

    @NotNull
    public final PartyGuestAdapter.Factory providesPartyGuestAdapterFactory$virtual_queue_lib_release(@NotNull n parkAppConfiguration, @NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        return new PartyGuestAdapter.Factory(parkAppConfiguration, linkedGuestUtils);
    }

    @NotNull
    public final PartyListAdapter.Factory providesPartyListAdapterFactory$virtual_queue_lib_release(@NotNull PartyGuestAdapter.Factory partyGuestAdapterFactory) {
        Intrinsics.checkNotNullParameter(partyGuestAdapterFactory, "partyGuestAdapterFactory");
        return new PartyListAdapter.Factory(partyGuestAdapterFactory);
    }

    @NotNull
    public final PositionAdapter.Factory providesPositionAdapterFactory$virtual_queue_lib_release(@NotNull PicassoUtils picassoUtils, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull n parkAppConfiguration, @NotNull FacilityUtils facilityUtils, @Named("ScreenSize") @NotNull Point screenSize, @NotNull VirtualQueueThemer vqThemer, @NotNull f deepLinkConfig, @NotNull PartyListAdapter.Factory partyListAdapterFactory) {
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(deepLinkConfig, "deepLinkConfig");
        Intrinsics.checkNotNullParameter(partyListAdapterFactory, "partyListAdapterFactory");
        return new PositionAdapter.Factory(picassoUtils, virtualQueueAnalytics, parkAppConfiguration, facilityUtils, screenSize, vqThemer, deepLinkConfig, partyListAdapterFactory);
    }

    @NotNull
    public final QueuesPositionsAdapter.Factory providesQueuesPositionsAdapterFactory$virtual_queue_lib_release(@NotNull VirtualQueueSecretTapAdapter.Factory secretTapFactory, @NotNull PositionAdapter.Factory positionAdapterFactory) {
        Intrinsics.checkNotNullParameter(secretTapFactory, "secretTapFactory");
        Intrinsics.checkNotNullParameter(positionAdapterFactory, "positionAdapterFactory");
        return new QueuesPositionsAdapter.Factory(secretTapFactory, positionAdapterFactory);
    }
}
