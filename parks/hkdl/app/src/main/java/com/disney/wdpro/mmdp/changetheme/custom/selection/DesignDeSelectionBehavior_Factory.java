package com.disney.wdpro.mmdp.changetheme.custom.selection;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class DesignDeSelectionBehavior_Factory implements e<DesignDeSelectionBehavior> {

    private static final class InstanceHolder {
        static final DesignDeSelectionBehavior_Factory INSTANCE = new DesignDeSelectionBehavior_Factory();

        private InstanceHolder() {
        }
    }

    public static DesignDeSelectionBehavior_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DesignDeSelectionBehavior newInstance() {
        return new DesignDeSelectionBehavior();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DesignDeSelectionBehavior m22get() {
        return newInstance();
    }
}
