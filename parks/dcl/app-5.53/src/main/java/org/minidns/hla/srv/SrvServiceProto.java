package org.minidns.hla.srv;

import org.minidns.dnslabel.DnsLabel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SrvServiceProto {
    public final DnsLabel proto;
    public final DnsLabel service;

    public SrvServiceProto(DnsLabel dnsLabel, DnsLabel dnsLabel2) {
        this.service = dnsLabel;
        this.proto = dnsLabel2;
    }
}
