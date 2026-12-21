package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smackx.workgroup.packet.UserID;
import org.jivesoftware.smackx.xdata.packet.DataForm;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: compiled from: WorkgroupStatusManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/JoinQueuePacket;", "Lorg/jivesoftware/smack/packet/IQ;", "Lorg/jxmpp/jid/EntityBareJid;", "workgroup", "Lorg/jivesoftware/smackx/xdata/packet/DataForm;", "answerForm", "Lorg/jxmpp/jid/Jid;", "userID", "Lorg/jivesoftware/smack/XMPPConnection;", "connection", "<init>", "(Lorg/jxmpp/jid/EntityBareJid;Lorg/jivesoftware/smackx/xdata/packet/DataForm;Lorg/jxmpp/jid/Jid;Lorg/jivesoftware/smack/XMPPConnection;)V", "Lorg/jivesoftware/smack/packet/IQ$IQChildElementXmlStringBuilder;", "buf", "getIQChildElementBuilder", "(Lorg/jivesoftware/smack/packet/IQ$IQChildElementXmlStringBuilder;)Lorg/jivesoftware/smack/packet/IQ$IQChildElementXmlStringBuilder;", "Lorg/jxmpp/jid/Jid;", "Lorg/jivesoftware/smack/XMPPConnection;", "getConnection", "()Lorg/jivesoftware/smack/XMPPConnection;", "form", "Lorg/jivesoftware/smackx/xdata/packet/DataForm;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class JoinQueuePacket extends IQ {
    private final XMPPConnection connection;
    private final DataForm form;
    private final Jid userID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinQueuePacket(EntityBareJid entityBareJid, DataForm dataForm, Jid jid, XMPPConnection xMPPConnection) {
        super("join-queue", "http://jabber.org/protocol/workgroup");
        Intrinsics.checkNotNullParameter(entityBareJid, "workgroup");
        Intrinsics.checkNotNullParameter(dataForm, "answerForm");
        Intrinsics.checkNotNullParameter(jid, "userID");
        Intrinsics.checkNotNullParameter(xMPPConnection, "connection");
        this.userID = jid;
        this.connection = xMPPConnection;
        setTo(entityBareJid);
        setType(IQ.Type.set);
        this.form = dataForm;
        addExtension(dataForm);
    }

    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.rightAngleBracket();
        buf.append("<queue-notifications/>");
        if (this.connection.isAnonymous()) {
            buf.append(new UserID(this.userID).toXML(XmlEnvironment.EMPTY));
        }
        buf.append(this.form.toXML(XmlEnvironment.EMPTY));
        return buf;
    }
}
