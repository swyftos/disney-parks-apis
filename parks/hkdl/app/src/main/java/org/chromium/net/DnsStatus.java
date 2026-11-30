package org.chromium.net;

import internal.org.jni_zero.CalledByNative;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class DnsStatus {
    private final List<InetAddress> a;
    private final boolean b;
    private final String c;
    private final String d;

    public DnsStatus(List<InetAddress> list, boolean z, String str, String str2) {
        this.a = list;
        this.b = z;
        this.c = str == null ? "" : str;
        this.d = str2 == null ? "" : str2;
    }

    @CalledByNative
    public byte[][] getDnsServers() {
        byte[][] bArr = new byte[this.a.size()][];
        for (int i = 0; i < this.a.size(); i++) {
            bArr[i] = this.a.get(i).getAddress();
        }
        return bArr;
    }

    @CalledByNative
    public boolean getPrivateDnsActive() {
        return this.b;
    }

    @CalledByNative
    public String getPrivateDnsServerName() {
        return this.c;
    }

    @CalledByNative
    public String getSearchDomains() {
        return this.d;
    }
}
