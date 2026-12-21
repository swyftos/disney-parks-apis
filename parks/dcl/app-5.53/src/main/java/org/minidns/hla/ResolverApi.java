package org.minidns.hla;

import java.io.IOException;
import org.minidns.AbstractDnsClient;
import org.minidns.dnslabel.DnsLabel;
import org.minidns.dnsmessage.Question;
import org.minidns.dnsname.DnsName;
import org.minidns.hla.srv.SrvServiceProto;
import org.minidns.iterative.ReliableDnsClient;
import org.minidns.record.Data;
import org.minidns.record.Record;
import org.minidns.record.SRV;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ResolverApi {
    public static final ResolverApi INSTANCE = new ResolverApi(new ReliableDnsClient());
    private final AbstractDnsClient dnsClient;

    public ResolverApi(AbstractDnsClient abstractDnsClient) {
        this.dnsClient = abstractDnsClient;
    }

    public final <D extends Data> ResolverResult<D> resolve(DnsName dnsName, Class<D> cls) throws IOException {
        return resolve(new Question(dnsName, Record.TYPE.getType(cls)));
    }

    public <D extends Data> ResolverResult<D> resolve(Question question) throws IOException {
        return new ResolverResult<>(question, this.dnsClient.query(question), null);
    }

    public SrvResolverResult resolveSrv(DnsName dnsName) throws IOException {
        int labelCount = dnsName.getLabelCount();
        if (labelCount < 3) {
            throw new IllegalArgumentException();
        }
        DnsLabel label = dnsName.getLabel(labelCount - 1);
        int i = labelCount - 2;
        return resolveSrv(dnsName.stripToLabels(i), new SrvServiceProto(label, dnsName.getLabel(i)));
    }

    public SrvResolverResult resolveSrv(DnsName dnsName, SrvServiceProto srvServiceProto) throws IOException {
        return new SrvResolverResult(resolve(DnsName.from(srvServiceProto.service, srvServiceProto.proto, dnsName), SRV.class), srvServiceProto, this);
    }

    public final AbstractDnsClient getClient() {
        return this.dnsClient;
    }
}
