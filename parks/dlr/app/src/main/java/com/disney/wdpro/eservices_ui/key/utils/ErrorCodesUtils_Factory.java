package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.eservices_ui.key.mobilekeys.ReaderPayloadHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ErrorCodesUtils_Factory implements e<ErrorCodesUtils> {
    private final j<ReaderPayloadHelper> readerPayloadHelperProvider;

    private ErrorCodesUtils_Factory(j<ReaderPayloadHelper> jVar) {
        this.readerPayloadHelperProvider = jVar;
    }

    public static ErrorCodesUtils_Factory create(j<ReaderPayloadHelper> jVar) {
        return new ErrorCodesUtils_Factory(jVar);
    }

    public static ErrorCodesUtils newInstance(ReaderPayloadHelper readerPayloadHelper) {
        return new ErrorCodesUtils(readerPayloadHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorCodesUtils m90get() {
        return newInstance((ReaderPayloadHelper) this.readerPayloadHelperProvider.get());
    }
}
