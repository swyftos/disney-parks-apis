package org.minidns.source;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDnsDataSource implements DnsDataSource {
    protected int udpPayloadSize = 1024;
    protected int timeout = 5000;
    private QueryMode queryMode = QueryMode.dontCare;

    public enum QueryMode {
        dontCare,
        udpTcp,
        tcp
    }

    @Override // org.minidns.source.DnsDataSource
    public int getUdpPayloadSize() {
        return this.udpPayloadSize;
    }

    public QueryMode getQueryMode() {
        return this.queryMode;
    }
}
