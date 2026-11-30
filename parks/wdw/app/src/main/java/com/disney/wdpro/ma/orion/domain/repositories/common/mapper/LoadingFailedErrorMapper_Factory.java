package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class LoadingFailedErrorMapper_Factory implements e<LoadingFailedErrorMapper> {

    private static final class InstanceHolder {
        static final LoadingFailedErrorMapper_Factory INSTANCE = new LoadingFailedErrorMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static LoadingFailedErrorMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoadingFailedErrorMapper newInstance() {
        return new LoadingFailedErrorMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadingFailedErrorMapper m19get() {
        return newInstance();
    }
}
