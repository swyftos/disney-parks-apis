package com.disney.hkdlcore.networks;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ErrorMessageHelper_Factory implements e<ErrorMessageHelper> {
    private final j<Context> applicationContextProvider;

    private ErrorMessageHelper_Factory(j<Context> jVar) {
        this.applicationContextProvider = jVar;
    }

    public static ErrorMessageHelper_Factory create(j<Context> jVar) {
        return new ErrorMessageHelper_Factory(jVar);
    }

    public static ErrorMessageHelper newInstance(Context context) {
        return new ErrorMessageHelper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ErrorMessageHelper m330get() {
        return newInstance((Context) this.applicationContextProvider.get());
    }
}
