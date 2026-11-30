package com.disney.wdpro.virtualqueue.core.interfaces;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class QueueStateManagementImpl_Factory implements e<QueueStateManagementImpl> {

    private static final class InstanceHolder {
        static final QueueStateManagementImpl_Factory INSTANCE = new QueueStateManagementImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static QueueStateManagementImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static QueueStateManagementImpl newInstance() {
        return new QueueStateManagementImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueueStateManagementImpl m182get() {
        return newInstance();
    }
}
