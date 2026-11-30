package com.disney.wdpro.ma.support.connectivity.errors;

import com.coroutines.InMobileRootLogCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/errors/NoConnectionException;", "Ljava/lang/Exception;", "<init>", "()V", "ma-connectivity_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class NoConnectionException extends Exception {
    public NoConnectionException() {
        super("No internet connection detected");
    }
}
