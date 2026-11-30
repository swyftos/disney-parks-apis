package com.disney.wdpro.dine.mvvm.modify.party.di;

import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyActivityModule_ProvideUpdatePartyNavigator$dine_ui_releaseFactory implements e<UpdatePartyNavigator> {
    private final UpdatePartyActivityModule module;
    private final j<UpdatePartyNavigatorImpl> updatePartyNavigatorImplProvider;

    private UpdatePartyActivityModule_ProvideUpdatePartyNavigator$dine_ui_releaseFactory(UpdatePartyActivityModule updatePartyActivityModule, j<UpdatePartyNavigatorImpl> jVar) {
        this.module = updatePartyActivityModule;
        this.updatePartyNavigatorImplProvider = jVar;
    }

    public static UpdatePartyActivityModule_ProvideUpdatePartyNavigator$dine_ui_releaseFactory create(UpdatePartyActivityModule updatePartyActivityModule, j<UpdatePartyNavigatorImpl> jVar) {
        return new UpdatePartyActivityModule_ProvideUpdatePartyNavigator$dine_ui_releaseFactory(updatePartyActivityModule, jVar);
    }

    public static UpdatePartyNavigator provideUpdatePartyNavigator$dine_ui_release(UpdatePartyActivityModule updatePartyActivityModule, UpdatePartyNavigatorImpl updatePartyNavigatorImpl) {
        return (UpdatePartyNavigator) i.e(updatePartyActivityModule.provideUpdatePartyNavigator$dine_ui_release(updatePartyNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyNavigator m342get() {
        return provideUpdatePartyNavigator$dine_ui_release(this.module, (UpdatePartyNavigatorImpl) this.updatePartyNavigatorImplProvider.get());
    }
}
