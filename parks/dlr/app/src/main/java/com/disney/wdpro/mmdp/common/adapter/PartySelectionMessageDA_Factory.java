package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class PartySelectionMessageDA_Factory implements e<PartySelectionMessageDA> {

    private static final class InstanceHolder {
        static final PartySelectionMessageDA_Factory INSTANCE = new PartySelectionMessageDA_Factory();

        private InstanceHolder() {
        }
    }

    public static PartySelectionMessageDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PartySelectionMessageDA newInstance() {
        return new PartySelectionMessageDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectionMessageDA m47get() {
        return newInstance();
    }
}
