package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class LoaderMapper_Factory implements e<LoaderMapper> {

    private static final class InstanceHolder {
        static final LoaderMapper_Factory INSTANCE = new LoaderMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static LoaderMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoaderMapper newInstance() {
        return new LoaderMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoaderMapper m18get() {
        return newInstance();
    }
}
