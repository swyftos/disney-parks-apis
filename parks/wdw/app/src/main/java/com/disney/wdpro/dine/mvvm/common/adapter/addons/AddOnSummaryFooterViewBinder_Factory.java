package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnSummaryFooterViewBinder_Factory implements e<AddOnSummaryFooterViewBinder> {

    private static final class InstanceHolder {
        static final AddOnSummaryFooterViewBinder_Factory INSTANCE = new AddOnSummaryFooterViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryFooterViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryFooterViewBinder newInstance() {
        return new AddOnSummaryFooterViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryFooterViewBinder m277get() {
        return newInstance();
    }
}
