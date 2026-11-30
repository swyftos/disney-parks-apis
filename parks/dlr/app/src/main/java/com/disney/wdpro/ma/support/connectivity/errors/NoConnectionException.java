package com.disney.wdpro.ma.support.connectivity.errors;

import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/errors/NoConnectionException;", "Ljava/lang/Exception;", "<init>", "()V", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NoConnectionException extends Exception {
    public NoConnectionException() {
        super("No internet connection detected");
    }
}
