package com.disney.wdpro.mmdp.manage.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpYourPassesSectionHeaderAdapter_Factory implements e<MmdpYourPassesSectionHeaderAdapter> {

    private static final class InstanceHolder {
        static final MmdpYourPassesSectionHeaderAdapter_Factory INSTANCE = new MmdpYourPassesSectionHeaderAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpYourPassesSectionHeaderAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpYourPassesSectionHeaderAdapter newInstance() {
        return new MmdpYourPassesSectionHeaderAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpYourPassesSectionHeaderAdapter m227get() {
        return newInstance();
    }
}
