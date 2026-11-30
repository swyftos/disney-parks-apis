package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class SectionTitleDA_Factory implements e<SectionTitleDA> {

    private static final class InstanceHolder {
        static final SectionTitleDA_Factory INSTANCE = new SectionTitleDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SectionTitleDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SectionTitleDA newInstance() {
        return new SectionTitleDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SectionTitleDA m49get() {
        return newInstance();
    }
}
