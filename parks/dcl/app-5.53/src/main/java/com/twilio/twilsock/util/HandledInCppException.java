package com.twilio.twilsock.util;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: HandledInCppException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/twilio/twilsock/util/HandledInCppException;", "Ljava/util/concurrent/CancellationException;", "Lio/ktor/utils/io/CancellationException;", "()V", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandledInCppException extends CancellationException {
    public HandledInCppException() {
        super("Reply has been handled on CPP level");
    }
}
