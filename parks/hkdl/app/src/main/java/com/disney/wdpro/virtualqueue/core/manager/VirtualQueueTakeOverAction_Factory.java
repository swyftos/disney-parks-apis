package com.disney.wdpro.virtualqueue.core.manager;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueTakeOverAction_Factory implements dl0.e<VirtualQueueTakeOverAction> {

    private static final class InstanceHolder {
        static final VirtualQueueTakeOverAction_Factory INSTANCE = new VirtualQueueTakeOverAction_Factory();

        private InstanceHolder() {
        }
    }

    public static VirtualQueueTakeOverAction_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VirtualQueueTakeOverAction newInstance() {
        return new VirtualQueueTakeOverAction();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueTakeOverAction m188get() {
        return newInstance();
    }
}
