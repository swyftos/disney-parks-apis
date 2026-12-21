package org.jivesoftware.smack.tcp;

import org.jivesoftware.smack.SmackConfiguration;
import org.jivesoftware.smack.initializer.UrlInitializer;
import org.jivesoftware.smack.sm.StreamManagementModuleDescriptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class TCPInitializer extends UrlInitializer {
    static {
        SmackConfiguration.addModule(StreamManagementModuleDescriptor.class);
        SmackConfiguration.addModule(XmppTcpTransportModuleDescriptor.class);
    }

    @Override // org.jivesoftware.smack.initializer.UrlInitializer
    protected String getProvidersUri() {
        return "classpath:org.jivesoftware.smack.tcp/smacktcp.providers";
    }
}
