package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class LoaderMessageDA_Factory implements e<LoaderMessageDA> {

    private static final class InstanceHolder {
        static final LoaderMessageDA_Factory INSTANCE = new LoaderMessageDA_Factory();

        private InstanceHolder() {
        }
    }

    public static LoaderMessageDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoaderMessageDA newInstance() {
        return new LoaderMessageDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoaderMessageDA m185get() {
        return newInstance();
    }
}
