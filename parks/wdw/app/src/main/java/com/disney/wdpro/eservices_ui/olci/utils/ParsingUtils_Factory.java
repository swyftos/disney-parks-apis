package com.disney.wdpro.eservices_ui.olci.utils;

import jm0.e;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsingUtils_Factory implements e<ParsingUtils> {

    private static final class InstanceHolder {
        static final ParsingUtils_Factory INSTANCE = new ParsingUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static ParsingUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParsingUtils newInstance() {
        return new ParsingUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParsingUtils m261get() {
        return newInstance();
    }
}
