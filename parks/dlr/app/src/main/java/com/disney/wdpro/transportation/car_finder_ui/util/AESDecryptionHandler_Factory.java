package com.disney.wdpro.transportation.car_finder_ui.util;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class AESDecryptionHandler_Factory implements tk0.e<AESDecryptionHandler> {
    private final j<Context> contextProvider;

    private AESDecryptionHandler_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AESDecryptionHandler_Factory create(j<Context> jVar) {
        return new AESDecryptionHandler_Factory(jVar);
    }

    public static AESDecryptionHandler newInstance(Context context) {
        return new AESDecryptionHandler(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AESDecryptionHandler m94get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
