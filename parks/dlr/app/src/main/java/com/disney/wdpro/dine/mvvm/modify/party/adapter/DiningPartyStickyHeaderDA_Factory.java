package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DiningPartyStickyHeaderDA_Factory implements e<DiningPartyStickyHeaderDA> {

    private static final class InstanceHolder {
        static final DiningPartyStickyHeaderDA_Factory INSTANCE = new DiningPartyStickyHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static DiningPartyStickyHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DiningPartyStickyHeaderDA newInstance() {
        return new DiningPartyStickyHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningPartyStickyHeaderDA m338get() {
        return newInstance();
    }
}
