package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DietaryRequestsHeaderDescriptionDA_Factory implements tk0.e<DietaryRequestsHeaderDescriptionDA> {

    private static final class InstanceHolder {
        static final DietaryRequestsHeaderDescriptionDA_Factory INSTANCE = new DietaryRequestsHeaderDescriptionDA_Factory();

        private InstanceHolder() {
        }
    }

    public static DietaryRequestsHeaderDescriptionDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DietaryRequestsHeaderDescriptionDA newInstance() {
        return new DietaryRequestsHeaderDescriptionDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DietaryRequestsHeaderDescriptionDA m447get() {
        return newInstance();
    }
}
