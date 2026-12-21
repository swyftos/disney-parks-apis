package org.jivesoftware.smackx.iot.discovery;

import org.jivesoftware.smackx.iot.IoTException;
import org.jivesoftware.smackx.iot.discovery.element.IoTClaimed;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IoTClaimedException extends IoTException {
    private static final long serialVersionUID = 1;
    private final IoTClaimed iotClaimed;

    public IoTClaimedException(IoTClaimed ioTClaimed) {
        this.iotClaimed = ioTClaimed;
    }

    public IoTClaimed getIoTClaimed() {
        return this.iotClaimed;
    }
}
