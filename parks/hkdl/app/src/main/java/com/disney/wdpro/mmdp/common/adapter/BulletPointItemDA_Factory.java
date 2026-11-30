package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class BulletPointItemDA_Factory implements e<BulletPointItemDA> {

    private static final class InstanceHolder {
        static final BulletPointItemDA_Factory INSTANCE = new BulletPointItemDA_Factory();

        private InstanceHolder() {
        }
    }

    public static BulletPointItemDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BulletPointItemDA newInstance() {
        return new BulletPointItemDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BulletPointItemDA m36get() {
        return newInstance();
    }
}
