package com.disney.wdpro.mmdp.changetheme.custom.selection;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class DesignSelectionBehavior_Factory implements e<DesignSelectionBehavior> {

    private static final class InstanceHolder {
        static final DesignSelectionBehavior_Factory INSTANCE = new DesignSelectionBehavior_Factory();

        private InstanceHolder() {
        }
    }

    public static DesignSelectionBehavior_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DesignSelectionBehavior newInstance() {
        return new DesignSelectionBehavior();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DesignSelectionBehavior m23get() {
        return newInstance();
    }
}
