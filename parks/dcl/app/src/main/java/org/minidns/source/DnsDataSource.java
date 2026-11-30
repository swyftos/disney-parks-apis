package org.minidns.source;

import java.io.IOException;
import java.net.InetAddress;
import org.minidns.dnsmessage.DnsMessage;
import org.minidns.dnsqueryresult.DnsQueryResult;

/* JADX INFO: loaded from: classes3.dex */
public interface DnsDataSource {

    public interface OnResponseCallback {
        void onResponse(DnsMessage dnsMessage, DnsQueryResult dnsQueryResult);
    }

    int getUdpPayloadSize();

    DnsQueryResult query(DnsMessage dnsMessage, InetAddress inetAddress, int i) throws IOException;
}
