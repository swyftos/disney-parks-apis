package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.twilio.voice.EventGroupType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.packet.Message;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: compiled from: WorkgroupChat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupChat;", "Lorg/jivesoftware/smack/Manager;", "Lorg/jivesoftware/smack/XMPPConnection;", EventGroupType.CONNECTION_EVENT_GROUP, "Lorg/jxmpp/jid/EntityBareJid;", "jid", "<init>", "(Lorg/jivesoftware/smack/XMPPConnection;Lorg/jxmpp/jid/EntityBareJid;)V", "Lorg/jivesoftware/smack/packet/Message;", "message", "", "send", "(Lorg/jivesoftware/smack/packet/Message;)V", "Lorg/jxmpp/jid/EntityBareJid;", "getJid", "()Lorg/jxmpp/jid/EntityBareJid;", "Lorg/jxmpp/jid/EntityFullJid;", "lockedResource", "Lorg/jxmpp/jid/EntityFullJid;", "getLockedResource$dcl_onboard_chat_release", "()Lorg/jxmpp/jid/EntityFullJid;", "setLockedResource$dcl_onboard_chat_release", "(Lorg/jxmpp/jid/EntityFullJid;)V", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkgroupChat extends Manager {
    private final EntityBareJid jid;
    private volatile EntityFullJid lockedResource;

    /* JADX INFO: compiled from: WorkgroupChat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Message.Type.values().length];
            try {
                iArr[Message.Type.groupchat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkgroupChat(XMPPConnection connection, EntityBareJid jid) {
        super(connection);
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(jid, "jid");
        this.jid = jid;
    }

    public final void send(Message message) throws SmackException.NotConnectedException, InterruptedException {
        Intrinsics.checkNotNullParameter(message, "message");
        Message.Type type = message.getType();
        if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) != 1) {
            throw new IllegalArgumentException("Message must be of type 'groupchat'");
        }
        Jid jid = this.lockedResource;
        if (jid == null) {
            jid = this.jid;
        }
        message.setTo(jid);
        connection().sendStanza(message);
    }
}
