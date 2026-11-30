package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListStickyHeaderDA_Factory implements e<WalkUpListStickyHeaderDA> {

    private static final class InstanceHolder {
        static final WalkUpListStickyHeaderDA_Factory INSTANCE = new WalkUpListStickyHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static WalkUpListStickyHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WalkUpListStickyHeaderDA newInstance() {
        return new WalkUpListStickyHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListStickyHeaderDA m190get() {
        return newInstance();
    }
}
