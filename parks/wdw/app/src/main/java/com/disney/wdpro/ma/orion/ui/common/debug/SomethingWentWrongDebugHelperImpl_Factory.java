package com.disney.wdpro.ma.orion.ui.common.debug;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class SomethingWentWrongDebugHelperImpl_Factory implements e<SomethingWentWrongDebugHelperImpl> {
    private final j<o> crashHelperProvider;

    private SomethingWentWrongDebugHelperImpl_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static SomethingWentWrongDebugHelperImpl_Factory create(j<o> jVar) {
        return new SomethingWentWrongDebugHelperImpl_Factory(jVar);
    }

    public static SomethingWentWrongDebugHelperImpl newInstance(o oVar) {
        return new SomethingWentWrongDebugHelperImpl(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SomethingWentWrongDebugHelperImpl m49get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
