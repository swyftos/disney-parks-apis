package com.disney.wdpro.ma.support.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MADefaultDiffUtilItemCallback_Factory implements e<MADefaultDiffUtilItemCallback> {

    private static final class InstanceHolder {
        static final MADefaultDiffUtilItemCallback_Factory INSTANCE = new MADefaultDiffUtilItemCallback_Factory();

        private InstanceHolder() {
        }
    }

    public static MADefaultDiffUtilItemCallback_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MADefaultDiffUtilItemCallback newInstance() {
        return new MADefaultDiffUtilItemCallback();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultDiffUtilItemCallback m87get() {
        return newInstance();
    }
}
