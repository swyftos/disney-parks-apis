package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideGuestDigitalPass$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<GuestDigitalPassDelegateAdapter> implProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideGuestDigitalPass$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<GuestDigitalPassDelegateAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.implProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideGuestDigitalPass$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<GuestDigitalPassDelegateAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideGuestDigitalPass$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideGuestDigitalPass$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, GuestDigitalPassDelegateAdapter guestDigitalPassDelegateAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideGuestDigitalPass$mmdp_lib_release(guestDigitalPassDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m236get() {
        return provideGuestDigitalPass$mmdp_lib_release(this.module, (GuestDigitalPassDelegateAdapter) this.implProvider.get());
    }
}
