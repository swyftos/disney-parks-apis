package com.disney.wdpro.mmdp.common;

import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpBaseFragment_MembersInjector implements bl0.b<MmdpBaseFragment> {
    private final j<HeaderActions> baseHeaderActionsProvider;

    private MmdpBaseFragment_MembersInjector(j<HeaderActions> jVar) {
        this.baseHeaderActionsProvider = jVar;
    }

    public static bl0.b<MmdpBaseFragment> create(j<HeaderActions> jVar) {
        return new MmdpBaseFragment_MembersInjector(jVar);
    }

    public static void injectBaseHeaderActions(MmdpBaseFragment mmdpBaseFragment, HeaderActions headerActions) {
        mmdpBaseFragment.baseHeaderActions = headerActions;
    }

    public void injectMembers(MmdpBaseFragment mmdpBaseFragment) {
        injectBaseHeaderActions(mmdpBaseFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
    }
}
