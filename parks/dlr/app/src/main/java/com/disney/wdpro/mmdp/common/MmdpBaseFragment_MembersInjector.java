package com.disney.wdpro.mmdp.common;

import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpBaseFragment_MembersInjector implements sk0.b<MmdpBaseFragment> {
    private final j<HeaderActions> baseHeaderActionsProvider;

    private MmdpBaseFragment_MembersInjector(j<HeaderActions> jVar) {
        this.baseHeaderActionsProvider = jVar;
    }

    public static sk0.b<MmdpBaseFragment> create(j<HeaderActions> jVar) {
        return new MmdpBaseFragment_MembersInjector(jVar);
    }

    public static void injectBaseHeaderActions(MmdpBaseFragment mmdpBaseFragment, HeaderActions headerActions) {
        mmdpBaseFragment.baseHeaderActions = headerActions;
    }

    public void injectMembers(MmdpBaseFragment mmdpBaseFragment) {
        injectBaseHeaderActions(mmdpBaseFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
    }
}
