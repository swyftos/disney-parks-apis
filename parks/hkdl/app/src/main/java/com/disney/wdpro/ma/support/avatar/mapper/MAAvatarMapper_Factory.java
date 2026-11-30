package com.disney.wdpro.ma.support.avatar.mapper;

import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MAAvatarMapper_Factory implements e<MAAvatarMapper> {
    private final j<n> crashHelperProvider;

    private MAAvatarMapper_Factory(j<n> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static MAAvatarMapper_Factory create(j<n> jVar) {
        return new MAAvatarMapper_Factory(jVar);
    }

    public static MAAvatarMapper newInstance(n nVar) {
        return new MAAvatarMapper(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAvatarMapper m6get() {
        return newInstance((n) this.crashHelperProvider.get());
    }
}
