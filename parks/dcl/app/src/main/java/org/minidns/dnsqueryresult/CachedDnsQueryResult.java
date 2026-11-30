package org.minidns.dnsqueryresult;

import org.minidns.dnsmessage.DnsMessage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CachedDnsQueryResult extends DnsQueryResult {
    protected final DnsQueryResult cachedDnsQueryResult;

    protected CachedDnsQueryResult(DnsMessage dnsMessage, DnsQueryResult dnsQueryResult) {
        super(DnsQueryResult.QueryMethod.cachedDirect, dnsMessage, dnsQueryResult.response);
        this.cachedDnsQueryResult = dnsQueryResult;
    }
}
