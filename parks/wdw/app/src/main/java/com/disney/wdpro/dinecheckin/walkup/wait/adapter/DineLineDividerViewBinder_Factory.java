package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

/* JADX INFO: loaded from: classes36.dex */
public final class DineLineDividerViewBinder_Factory implements jm0.e<DineLineDividerViewBinder> {

    private static final class InstanceHolder {
        static final DineLineDividerViewBinder_Factory INSTANCE = new DineLineDividerViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static DineLineDividerViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DineLineDividerViewBinder newInstance() {
        return new DineLineDividerViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineLineDividerViewBinder m224get() {
        return newInstance();
    }
}
