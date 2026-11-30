package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.conflict.ConflictGuestAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ConflictFragmentModule_ProvideConflictGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<ConflictGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final ConflictFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private ConflictFragmentModule_ProvideConflictGuestAdapterFactory$virtual_queue_lib_releaseFactory(ConflictFragmentModule conflictFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2) {
        this.module = conflictFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static ConflictFragmentModule_ProvideConflictGuestAdapterFactory$virtual_queue_lib_releaseFactory create(ConflictFragmentModule conflictFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2) {
        return new ConflictFragmentModule_ProvideConflictGuestAdapterFactory$virtual_queue_lib_releaseFactory(conflictFragmentModule, jVar, jVar2);
    }

    public static ConflictGuestAdapter.Factory provideConflictGuestAdapterFactory$virtual_queue_lib_release(ConflictFragmentModule conflictFragmentModule, LinkedGuestUtils linkedGuestUtils, n nVar) {
        return (ConflictGuestAdapter.Factory) i.e(conflictFragmentModule.provideConflictGuestAdapterFactory$virtual_queue_lib_release(linkedGuestUtils, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictGuestAdapter.Factory m135get() {
        return provideConflictGuestAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
