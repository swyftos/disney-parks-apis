package com.twilio.twilsock.client;

import com.twilio.util.ErrorInfo;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: TwilsockTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockTransportListener;", "", "onMessageReceived", "", EventKeys.DATA, "", "onTransportConnected", "onTransportDisconnected", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface TwilsockTransportListener {
    void onMessageReceived(byte[] data);

    void onTransportConnected();

    void onTransportDisconnected(ErrorInfo errorInfo);
}
