package org.minidns.source;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
