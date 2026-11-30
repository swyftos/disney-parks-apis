package com.disney.wdpro.mmdp.manage.factory;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesViewFactoryImpl_Factory implements e<MmdpManagePassesViewFactoryImpl> {
    private final j<MmdpPassItemFactory> passItemFactoryProvider;

    private MmdpManagePassesViewFactoryImpl_Factory(j<MmdpPassItemFactory> jVar) {
        this.passItemFactoryProvider = jVar;
    }

    public static MmdpManagePassesViewFactoryImpl_Factory create(j<MmdpPassItemFactory> jVar) {
        return new MmdpManagePassesViewFactoryImpl_Factory(jVar);
    }

    public static MmdpManagePassesViewFactoryImpl newInstance(MmdpPassItemFactory mmdpPassItemFactory) {
        return new MmdpManagePassesViewFactoryImpl(mmdpPassItemFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesViewFactoryImpl m247get() {
        return newInstance((MmdpPassItemFactory) this.passItemFactoryProvider.get());
    }
}
