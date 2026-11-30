package com.disney.wdpro.virtualqueue.ui.select_queue;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectQueueCardImpl_Factory implements tk0.e<SelectQueueCardImpl> {

    private static final class InstanceHolder {
        static final SelectQueueCardImpl_Factory INSTANCE = new SelectQueueCardImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SelectQueueCardImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectQueueCardImpl newInstance() {
        return new SelectQueueCardImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectQueueCardImpl m274get() {
        return newInstance();
    }
}
