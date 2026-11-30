package com.disney.wdpro.ma.support.avatar.mapper;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MAAvatarMapper_Factory implements e<MAAvatarMapper> {
    private final j<o> crashHelperProvider;

    private MAAvatarMapper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static MAAvatarMapper_Factory create(j<o> jVar) {
        return new MAAvatarMapper_Factory(jVar);
    }

    public static MAAvatarMapper newInstance(o oVar) {
        return new MAAvatarMapper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAvatarMapper m9get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
