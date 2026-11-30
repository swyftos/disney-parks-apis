package com.disney.id.android.dagger;

import com.disney.id.android.SWID;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideSWIDFactory implements e<SWID> {
    private final OneIDModule module;

    public OneIDModule_ProvideSWIDFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideSWIDFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideSWIDFactory(oneIDModule);
    }

    public static SWID provideSWID(OneIDModule oneIDModule) {
        return (SWID) i.e(oneIDModule.provideSWID());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SWID m56get() {
        return provideSWID(this.module);
    }
}
