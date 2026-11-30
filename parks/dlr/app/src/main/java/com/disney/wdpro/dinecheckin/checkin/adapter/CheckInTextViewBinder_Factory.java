package com.disney.wdpro.dinecheckin.checkin.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInTextViewBinder_Factory implements e<CheckInTextViewBinder> {

    private static final class InstanceHolder {
        static final CheckInTextViewBinder_Factory INSTANCE = new CheckInTextViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckInTextViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckInTextViewBinder newInstance() {
        return new CheckInTextViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInTextViewBinder m11get() {
        return newInstance();
    }
}
