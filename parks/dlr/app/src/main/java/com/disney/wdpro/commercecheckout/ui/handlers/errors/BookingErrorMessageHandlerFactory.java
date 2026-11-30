package com.disney.wdpro.commercecheckout.ui.handlers.errors;

import com.disney.wdpro.httpclient.e;
import com.disney.wdpro.httpclient.j0;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class BookingErrorMessageHandlerFactory {
    private Map<Class, ErrorMessageHandler> errorHandlerMap;

    @Inject
    public BookingErrorMessageHandlerFactory() {
        HashMap map = new HashMap();
        this.errorHandlerMap = map;
        map.put(j0.class, new UnSuccessStatusExceptionMessageHandler());
        this.errorHandlerMap.put(IOException.class, new IOExceptionMessageHandler());
        this.errorHandlerMap.put(ConnectException.class, new IOExceptionMessageHandler());
        this.errorHandlerMap.put(UnknownHostException.class, new IOExceptionMessageHandler());
        this.errorHandlerMap.put(SocketTimeoutException.class, new IOExceptionMessageHandler());
        this.errorHandlerMap.put(SocketException.class, new IOExceptionMessageHandler());
        this.errorHandlerMap.put(e.a.class, new IOExceptionMessageHandler());
    }

    public ErrorMessageHandler getErrorHandler(Throwable th) {
        ErrorMessageHandler errorMessageHandler = this.errorHandlerMap.get(th.getClass());
        return errorMessageHandler != null ? errorMessageHandler : new UnknownErrorMessageHandler();
    }
}
