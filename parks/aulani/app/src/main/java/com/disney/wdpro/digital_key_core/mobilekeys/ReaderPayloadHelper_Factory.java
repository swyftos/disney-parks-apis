package com.disney.wdpro.digital_key_core.mobilekeys;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ReaderPayloadHelper_Factory implements Factory<ReaderPayloadHelper> {
    private static final ReaderPayloadHelper_Factory INSTANCE = new ReaderPayloadHelper_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderPayloadHelper m490get() {
        return provideInstance();
    }

    public static ReaderPayloadHelper provideInstance() {
        return new ReaderPayloadHelper();
    }

    public static ReaderPayloadHelper_Factory create() {
        return INSTANCE;
    }

    public static ReaderPayloadHelper newReaderPayloadHelper() {
        return new ReaderPayloadHelper();
    }
}
