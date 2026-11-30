package org.jivesoftware.smackx.workgroup.agent;

import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smackx.search.ReportedData;
import org.jivesoftware.smackx.workgroup.packet.TranscriptSearch;
import org.jivesoftware.smackx.xdata.form.FillableForm;
import org.jivesoftware.smackx.xdata.form.Form;
import org.jxmpp.jid.DomainBareJid;

/* JADX INFO: loaded from: classes7.dex */
public class TranscriptSearchManager {
    private final XMPPConnection connection;

    public TranscriptSearchManager(XMPPConnection xMPPConnection) {
        this.connection = xMPPConnection;
    }

    public Form getSearchForm(DomainBareJid domainBareJid) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        TranscriptSearch transcriptSearch = new TranscriptSearch();
        transcriptSearch.setType(IQ.Type.get);
        transcriptSearch.setTo(domainBareJid);
        return Form.from((TranscriptSearch) this.connection.createStanzaCollectorAndSend(transcriptSearch).nextResultOrThrow());
    }

    public ReportedData submitSearch(DomainBareJid domainBareJid, FillableForm fillableForm) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        TranscriptSearch transcriptSearch = new TranscriptSearch();
        transcriptSearch.setType(IQ.Type.get);
        transcriptSearch.setTo(domainBareJid);
        transcriptSearch.addExtension(fillableForm.getDataFormToSubmit());
        return ReportedData.getReportedDataFrom((TranscriptSearch) this.connection.createStanzaCollectorAndSend(transcriptSearch).nextResultOrThrow());
    }
}
