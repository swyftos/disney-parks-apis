package com.disney.wdpro.mmdp.manage.navigator;

import com.disney.wdpro.aligator.c;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesAligatorNavigationHelper_Factory implements e<MmdpManagePassesAligatorNavigationHelper> {
    private final j<c> navigatorProvider;

    private MmdpManagePassesAligatorNavigationHelper_Factory(j<c> jVar) {
        this.navigatorProvider = jVar;
    }

    public static MmdpManagePassesAligatorNavigationHelper_Factory create(j<c> jVar) {
        return new MmdpManagePassesAligatorNavigationHelper_Factory(jVar);
    }

    public static MmdpManagePassesAligatorNavigationHelper newInstance(c cVar) {
        return new MmdpManagePassesAligatorNavigationHelper(cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesAligatorNavigationHelper m249get() {
        return newInstance((c) this.navigatorProvider.get());
    }
}
