package com.disney.wdpro.virtualqueue.ui.leave_queue;

import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class LeaveQueueMainAdapter_Factory_Factory implements e<LeaveQueueMainAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterFactoryProvider;

    private LeaveQueueMainAdapter_Factory_Factory(j<LinkedGuestUtils> jVar, j<SelectLinkedGuestAdapter.Factory> jVar2) {
        this.linkedGuestUtilsProvider = jVar;
        this.selectLinkedGuestAdapterFactoryProvider = jVar2;
    }

    public static LeaveQueueMainAdapter_Factory_Factory create(j<LinkedGuestUtils> jVar, j<SelectLinkedGuestAdapter.Factory> jVar2) {
        return new LeaveQueueMainAdapter_Factory_Factory(jVar, jVar2);
    }

    public static LeaveQueueMainAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils, SelectLinkedGuestAdapter.Factory factory) {
        return new LeaveQueueMainAdapter.Factory(linkedGuestUtils, factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LeaveQueueMainAdapter.Factory m267get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterFactoryProvider.get());
    }
}
