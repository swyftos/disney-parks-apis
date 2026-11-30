package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.leave_queue.LeaveQueueMainAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class LeaveQueueFragmentModule_ProvideLeaveQueueMainAdapterFactory$virtual_queue_lib_releaseFactory implements e<LeaveQueueMainAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final LeaveQueueFragmentModule module;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterFactoryProvider;

    private LeaveQueueFragmentModule_ProvideLeaveQueueMainAdapterFactory$virtual_queue_lib_releaseFactory(LeaveQueueFragmentModule leaveQueueFragmentModule, j<LinkedGuestUtils> jVar, j<SelectLinkedGuestAdapter.Factory> jVar2) {
        this.module = leaveQueueFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
        this.selectLinkedGuestAdapterFactoryProvider = jVar2;
    }

    public static LeaveQueueFragmentModule_ProvideLeaveQueueMainAdapterFactory$virtual_queue_lib_releaseFactory create(LeaveQueueFragmentModule leaveQueueFragmentModule, j<LinkedGuestUtils> jVar, j<SelectLinkedGuestAdapter.Factory> jVar2) {
        return new LeaveQueueFragmentModule_ProvideLeaveQueueMainAdapterFactory$virtual_queue_lib_releaseFactory(leaveQueueFragmentModule, jVar, jVar2);
    }

    public static LeaveQueueMainAdapter.Factory provideLeaveQueueMainAdapterFactory$virtual_queue_lib_release(LeaveQueueFragmentModule leaveQueueFragmentModule, LinkedGuestUtils linkedGuestUtils, SelectLinkedGuestAdapter.Factory factory) {
        return (LeaveQueueMainAdapter.Factory) i.e(leaveQueueFragmentModule.provideLeaveQueueMainAdapterFactory$virtual_queue_lib_release(linkedGuestUtils, factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LeaveQueueMainAdapter.Factory m132get() {
        return provideLeaveQueueMainAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterFactoryProvider.get());
    }
}
