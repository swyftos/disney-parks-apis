package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaChartDA_Factory implements e<SeatingAreaChartDA> {

    private static final class InstanceHolder {
        static final SeatingAreaChartDA_Factory INSTANCE = new SeatingAreaChartDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SeatingAreaChartDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SeatingAreaChartDA newInstance() {
        return new SeatingAreaChartDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaChartDA m182get() {
        return newInstance();
    }
}
