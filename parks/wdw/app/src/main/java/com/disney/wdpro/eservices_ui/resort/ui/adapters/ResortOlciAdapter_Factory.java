package com.disney.wdpro.eservices_ui.resort.ui.adapters;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortOlciAdapter_Factory implements jm0.e<ResortOlciAdapter> {

    private static final class InstanceHolder {
        static final ResortOlciAdapter_Factory INSTANCE = new ResortOlciAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ResortOlciAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResortOlciAdapter newInstance() {
        return new ResortOlciAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortOlciAdapter m379get() {
        return newInstance();
    }
}
