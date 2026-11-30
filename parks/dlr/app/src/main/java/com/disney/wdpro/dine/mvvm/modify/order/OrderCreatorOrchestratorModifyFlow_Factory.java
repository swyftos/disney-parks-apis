package com.disney.wdpro.dine.mvvm.modify.order;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class OrderCreatorOrchestratorModifyFlow_Factory implements e<OrderCreatorOrchestratorModifyFlow> {
    private final j<Context> contextProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<DineCrashHelper> dineCrashHelperProvider;
    private final j<ModifyReservationManager> modifyReservationManagerProvider;

    private OrderCreatorOrchestratorModifyFlow_Factory(j<ModifyReservationManager> jVar, j<DineConfiguration> jVar2, j<DineDateTimeResourceWrapper> jVar3, j<DineCrashHelper> jVar4, j<Context> jVar5) {
        this.modifyReservationManagerProvider = jVar;
        this.dineConfigurationProvider = jVar2;
        this.dateTimeResourceWrapperProvider = jVar3;
        this.dineCrashHelperProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static OrderCreatorOrchestratorModifyFlow_Factory create(j<ModifyReservationManager> jVar, j<DineConfiguration> jVar2, j<DineDateTimeResourceWrapper> jVar3, j<DineCrashHelper> jVar4, j<Context> jVar5) {
        return new OrderCreatorOrchestratorModifyFlow_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrderCreatorOrchestratorModifyFlow newInstance(ModifyReservationManager modifyReservationManager, DineConfiguration dineConfiguration, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, DineCrashHelper dineCrashHelper, Context context) {
        return new OrderCreatorOrchestratorModifyFlow(modifyReservationManager, dineConfiguration, dineDateTimeResourceWrapper, dineCrashHelper, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderCreatorOrchestratorModifyFlow m334get() {
        return newInstance((ModifyReservationManager) this.modifyReservationManagerProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
