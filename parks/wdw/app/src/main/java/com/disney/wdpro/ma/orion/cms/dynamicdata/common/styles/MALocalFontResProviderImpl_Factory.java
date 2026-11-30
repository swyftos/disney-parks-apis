package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles;

import jm0.e;

/* JADX INFO: loaded from: classes9.dex */
public final class MALocalFontResProviderImpl_Factory implements e<MALocalFontResProviderImpl> {

    private static final class InstanceHolder {
        static final MALocalFontResProviderImpl_Factory INSTANCE = new MALocalFontResProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MALocalFontResProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MALocalFontResProviderImpl newInstance() {
        return new MALocalFontResProviderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALocalFontResProviderImpl m27get() {
        return newInstance();
    }
}
