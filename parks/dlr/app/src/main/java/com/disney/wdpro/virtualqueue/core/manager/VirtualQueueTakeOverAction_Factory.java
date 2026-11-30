package com.disney.wdpro.virtualqueue.core.manager;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueTakeOverAction_Factory implements tk0.e<VirtualQueueTakeOverAction> {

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
    public VirtualQueueTakeOverAction m171get() {
        return newInstance();
    }
}
