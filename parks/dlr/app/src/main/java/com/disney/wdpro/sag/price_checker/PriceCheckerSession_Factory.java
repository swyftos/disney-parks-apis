package com.disney.wdpro.sag.price_checker;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerSession_Factory implements tk0.e<PriceCheckerSession> {

    private static final class InstanceHolder {
        static final PriceCheckerSession_Factory INSTANCE = new PriceCheckerSession_Factory();

        private InstanceHolder() {
        }
    }

    public static PriceCheckerSession_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PriceCheckerSession newInstance() {
        return new PriceCheckerSession();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceCheckerSession m264get() {
        return newInstance();
    }
}
