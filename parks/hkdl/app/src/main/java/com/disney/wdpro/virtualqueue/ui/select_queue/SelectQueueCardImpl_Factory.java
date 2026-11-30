package com.disney.wdpro.virtualqueue.ui.select_queue;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class SelectQueueCardImpl_Factory implements dl0.e<SelectQueueCardImpl> {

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
    public SelectQueueCardImpl m288get() {
        return newInstance();
    }
}
