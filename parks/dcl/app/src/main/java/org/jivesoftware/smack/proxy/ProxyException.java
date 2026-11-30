package org.jivesoftware.smack.proxy;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class ProxyException extends IOException {
    private static final long serialVersionUID = 1;

    public ProxyException(ProxyInfo.ProxyType proxyType, String str) {
        super("Proxy Exception " + proxyType.toString() + " : " + str);
    }

    public ProxyException(ProxyInfo.ProxyType proxyType) {
        super("Proxy Exception " + proxyType.toString() + " : Unknown Error");
    }
}
