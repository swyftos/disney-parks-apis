package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public DiningPartyStickyHeaderDA m404get() {
        return newInstance();
    }
}
