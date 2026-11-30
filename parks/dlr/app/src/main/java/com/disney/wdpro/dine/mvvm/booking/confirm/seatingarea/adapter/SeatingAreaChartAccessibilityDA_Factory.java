package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaChartAccessibilityDA_Factory implements e<SeatingAreaChartAccessibilityDA> {

    private static final class InstanceHolder {
        static final SeatingAreaChartAccessibilityDA_Factory INSTANCE = new SeatingAreaChartAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SeatingAreaChartAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SeatingAreaChartAccessibilityDA newInstance() {
        return new SeatingAreaChartAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaChartAccessibilityDA m181get() {
        return newInstance();
    }
}
