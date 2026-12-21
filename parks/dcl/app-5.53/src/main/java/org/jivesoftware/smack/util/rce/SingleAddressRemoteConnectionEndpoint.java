package org.jivesoftware.smack.util.rce;

import java.net.InetAddress;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface SingleAddressRemoteConnectionEndpoint extends RemoteConnectionEndpoint {
    InetAddress getInetAddress();

    @Override // org.jivesoftware.smack.util.rce.RemoteConnectionEndpoint
    default Collection<? extends InetAddress> getInetAddresses() {
        return Collections.singletonList(getInetAddress());
    }
}
