package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smackx.workgroup.packet.QueueUpdate;
import org.jivesoftware.smackx.workgroup.packet.UserID;
import org.jivesoftware.smackx.workgroup.packet.WorkgroupInformation;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityJid;

/* JADX INFO: compiled from: WorkgroupStatusManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/RequestQueueStatusPacket;", "Lorg/jivesoftware/smack/packet/IQ;", WorkgroupInformation.ELEMENT_NAME, "Lorg/jxmpp/jid/EntityBareJid;", UserID.ELEMENT_NAME, "Lorg/jxmpp/jid/EntityJid;", "<init>", "(Lorg/jxmpp/jid/EntityBareJid;Lorg/jxmpp/jid/EntityJid;)V", "getIQChildElementBuilder", "Lorg/jivesoftware/smack/packet/IQ$IQChildElementXmlStringBuilder;", "buf", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestQueueStatusPacket extends IQ {
    private final EntityJid user;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RequestQueueStatusPacket(EntityBareJid workgroup, EntityJid entityJid) {
        super(QueueUpdate.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
        Intrinsics.checkNotNullParameter(workgroup, "workgroup");
        this.user = entityJid;
        setTo(workgroup);
        setType(IQ.Type.get);
        setFrom(entityJid);
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.rightAngleBracket();
        if (this.user != null) {
            buf.append("<jid>").append((CharSequence) this.user).append("</jid>");
        }
        return buf;
    }
}
