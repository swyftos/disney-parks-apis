package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.twilio.voice.EventGroupType;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jivesoftware.smack.AsyncButOrdered;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaCollector;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.filter.OrFilter;
import org.jivesoftware.smack.filter.StanzaTypeFilter;
import org.jivesoftware.smack.iqrequest.AbstractIqRequestHandler;
import org.jivesoftware.smack.iqrequest.IQRequestHandler;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.packet.StanzaError;
import org.jivesoftware.smack.packet.UnparsedIQ;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jivesoftware.smackx.workgroup.MetaData;
import org.jivesoftware.smackx.workgroup.WorkgroupInvitation;
import org.jivesoftware.smackx.workgroup.packet.DepartQueuePacket;
import org.jivesoftware.smackx.workgroup.packet.QueueUpdate;
import org.jivesoftware.smackx.workgroup.packet.SessionID;
import org.jivesoftware.smackx.workgroup.packet.WorkgroupInformation;
import org.jivesoftware.smackx.xdata.FormField;
import org.jivesoftware.smackx.xdata.packet.DataForm;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: compiled from: WorkgroupStatusManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ?2\u00020\u0001:\u0001?B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J5\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010$J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u00109\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager;", "Lorg/jivesoftware/smack/StanzaListener;", "<init>", "()V", "", "setSyncStanzaListener", "Lorg/jxmpp/jid/EntityBareJid;", WorkgroupInformation.ELEMENT_NAME, "Lorg/jivesoftware/smack/packet/Stanza;", "createWorkgroupStatusStanza", "(Lorg/jxmpp/jid/EntityBareJid;)Lorg/jivesoftware/smack/packet/Stanza;", "", "", "", "metadata", "Lorg/jivesoftware/smackx/xdata/packet/DataForm;", "createForm", "(Ljava/util/Map;)Lorg/jivesoftware/smackx/xdata/packet/DataForm;", "Lorg/jivesoftware/smack/packet/IQ;", IQ.IQ_ELEMENT, "manageIQStanza", "(Lorg/jivesoftware/smack/packet/IQ;)V", "Lorg/jivesoftware/smack/packet/ExtensionElement;", "queueStatus", "workgroupId", "manageUpdateQueueStatus", "(Lorg/jivesoftware/smack/packet/ExtensionElement;Ljava/lang/String;)V", "", "isNotFoundInQueueError", "(Lorg/jivesoftware/smack/packet/IQ;)Z", "Lorg/jivesoftware/smack/packet/Message;", "message", "manageMessageStanza", "(Lorg/jivesoftware/smack/packet/Message;)V", "removeSyncStanzaListener", "requestWorkgroupStatus", "(Lorg/jxmpp/jid/EntityBareJid;)V", "Lorg/jxmpp/jid/Jid;", "userID", "requestJoinQueue", "(Lorg/jxmpp/jid/Jid;Lorg/jxmpp/jid/EntityBareJid;Ljava/util/Map;)V", "departQueue", "packet", "processStanza", "(Lorg/jivesoftware/smack/packet/Stanza;)V", "Lorg/jivesoftware/smack/AsyncButOrdered;", "asyncButOrdered", "Lorg/jivesoftware/smack/AsyncButOrdered;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusListener;", "getListener", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusListener;", "setListener", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusListener;)V", "Lorg/jivesoftware/smack/XMPPConnection;", "value", EventGroupType.CONNECTION_EVENT_GROUP, "Lorg/jivesoftware/smack/XMPPConnection;", "getConnection", "()Lorg/jivesoftware/smack/XMPPConnection;", "setConnection", "(Lorg/jivesoftware/smack/XMPPConnection;)V", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWorkgroupStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkgroupStatusManager.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,273:1\n216#2,2:274\n*S KotlinDebug\n*F\n+ 1 WorkgroupStatusManager.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager\n*L\n120#1:274,2\n*E\n"})
public final class WorkgroupStatusManager implements StanzaListener {
    private static final String DEBUG_TAG = "smack-" + WorkgroupStatusManager.class.getSimpleName();
    private static final OrFilter MESSAGE_FILTER = new OrFilter(new StanzaTypeFilter(IQ.class), WorkgroupStatusFilter.INSTANCE.getINSTANCE());
    private final AsyncButOrdered<Stanza> asyncButOrdered = new AsyncButOrdered<>();
    private XMPPConnection connection;
    public WorkgroupStatusListener listener;

    @Inject
    public WorkgroupStatusManager() {
    }

    public final WorkgroupStatusListener getListener() {
        WorkgroupStatusListener workgroupStatusListener = this.listener;
        if (workgroupStatusListener != null) {
            return workgroupStatusListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return null;
    }

    public final void setListener(WorkgroupStatusListener workgroupStatusListener) {
        Intrinsics.checkNotNullParameter(workgroupStatusListener, "<set-?>");
        this.listener = workgroupStatusListener;
    }

    public final void setConnection(XMPPConnection xMPPConnection) {
        if (xMPPConnection != null) {
            this.connection = xMPPConnection;
            setSyncStanzaListener();
        }
    }

    private final void setSyncStanzaListener() {
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection != null) {
            xMPPConnection.addSyncStanzaListener(this, MESSAGE_FILTER);
            final IQ.Type type = IQ.Type.get;
            final IQRequestHandler.Mode mode = IQRequestHandler.Mode.async;
            xMPPConnection.registerIQRequestHandler(new AbstractIqRequestHandler(type, mode) { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusManager$setSyncStanzaListener$1$1
                @Override // org.jivesoftware.smack.iqrequest.AbstractIqRequestHandler, org.jivesoftware.smack.iqrequest.IQRequestHandler
                public IQ handleIQRequest(IQ iqRequest) {
                    Intrinsics.checkNotNullParameter(iqRequest, "iqRequest");
                    UnparsedIQ unparsedIQ = (UnparsedIQ) iqRequest;
                    Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default(unparsedIQ.getContent().toString(), "<position>", (String) null, 2, (Object) null), "</position>", (String) null, 2, (Object) null));
                    if (intOrNull != null) {
                        WorkgroupStatusManager workgroupStatusManager = this.this$0;
                        workgroupStatusManager.getListener().workgroupStatusUpdate(unparsedIQ.getFrom().toString(), intOrNull.intValue());
                    }
                    IQ iqCreateResultIQ = IQ.createResultIQ(iqRequest);
                    Intrinsics.checkNotNullExpressionValue(iqCreateResultIQ, "createResultIQ(...)");
                    return iqCreateResultIQ;
                }
            });
        }
    }

    public final void removeSyncStanzaListener() {
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection != null) {
            xMPPConnection.removeSyncStanzaListener(this);
        }
    }

    private final Stanza createWorkgroupStatusStanza(EntityBareJid workgroup) {
        XMPPConnection xMPPConnection = this.connection;
        return new RequestQueueStatusPacket(workgroup, xMPPConnection != null ? xMPPConnection.getUser() : null);
    }

    public final void requestWorkgroupStatus(EntityBareJid workgroup) throws SmackException.NotConnectedException, InterruptedException {
        Intrinsics.checkNotNullParameter(workgroup, "workgroup");
        LogInstrumentation.d(DEBUG_TAG, "Request Queue status: " + ((Object) workgroup));
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection != null) {
            xMPPConnection.sendStanza(createWorkgroupStatusStanza(workgroup));
        }
    }

    public final void requestJoinQueue(Jid userID, EntityBareJid workgroup, Map<String, ? extends Object> metadata) throws SmackException, InterruptedException, XMPPException {
        StanzaCollector stanzaCollectorCreateStanzaCollectorAndSend;
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(workgroup, "workgroup");
        DataForm dataFormCreateForm = createForm(metadata);
        XMPPConnection xMPPConnection = this.connection;
        Intrinsics.checkNotNull(xMPPConnection);
        JoinQueuePacket joinQueuePacket = new JoinQueuePacket(workgroup, dataFormCreateForm, userID, xMPPConnection);
        XMPPConnection xMPPConnection2 = this.connection;
        if (xMPPConnection2 == null || (stanzaCollectorCreateStanzaCollectorAndSend = xMPPConnection2.createStanzaCollectorAndSend(joinQueuePacket)) == null) {
            return;
        }
        stanzaCollectorCreateStanzaCollectorAndSend.nextResultOrThrow();
    }

    public final void departQueue(EntityBareJid workgroup) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        StanzaCollector stanzaCollectorCreateStanzaCollectorAndSend;
        Intrinsics.checkNotNullParameter(workgroup, "workgroup");
        DepartQueuePacket departQueuePacket = new DepartQueuePacket(workgroup);
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection == null || (stanzaCollectorCreateStanzaCollectorAndSend = xMPPConnection.createStanzaCollectorAndSend(departQueuePacket)) == null) {
            return;
        }
        stanzaCollectorCreateStanzaCollectorAndSend.nextResultOrThrow();
    }

    private final DataForm createForm(Map<String, ? extends Object> metadata) {
        DataForm.Builder builder = DataForm.builder(DataForm.Type.submit);
        if (metadata != null) {
            for (Map.Entry<String, ? extends Object> entry : metadata.entrySet()) {
                String string = StringUtils.escapeForXml(entry.getKey()).toString();
                builder.addField(FormField.textSingleBuilder(string).setValue(StringUtils.escapeForXml(entry.getValue().toString()).toString()).build());
            }
        }
        DataForm dataFormBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dataFormBuild, "build(...)");
        return dataFormBuild;
    }

    @Override // org.jivesoftware.smack.StanzaListener
    public void processStanza(final Stanza packet) {
        this.asyncButOrdered.performAsyncButOrdered(packet, new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WorkgroupStatusManager.processStanza$lambda$3(this.f$0, packet);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processStanza$lambda$3(WorkgroupStatusManager workgroupStatusManager, Stanza stanza) {
        if (workgroupStatusManager.listener != null) {
            LogInstrumentation.d(DEBUG_TAG, "Packet received: " + stanza);
            if (stanza instanceof IQ) {
                workgroupStatusManager.manageIQStanza((IQ) stanza);
            } else if (stanza instanceof Message) {
                workgroupStatusManager.manageMessageStanza((Message) stanza);
            }
        }
    }

    private final void manageIQStanza(IQ iq) {
        if (isNotFoundInQueueError(iq)) {
            String string = iq.getFrom().toString();
            LogInstrumentation.d(DEBUG_TAG, "Workgroup " + string + " is not in Queue");
            getListener().workgroupIsNotInQueue(string);
        }
    }

    private final void manageUpdateQueueStatus(ExtensionElement queueStatus, String workgroupId) {
        if (queueStatus instanceof QueueUpdate) {
            int position = ((QueueUpdate) queueStatus).getPosition();
            LogInstrumentation.d(DEBUG_TAG, "Workgroup " + workgroupId + " is in position " + position);
            getListener().workgroupStatusUpdate(workgroupId, position);
        }
    }

    private final boolean isNotFoundInQueueError(IQ iq) {
        StanzaError.Condition condition;
        StanzaError error = iq.getError();
        return Intrinsics.areEqual("item-not-found", (error == null || (condition = error.getCondition()) == null) ? null : condition.toString());
    }

    private final void manageMessageStanza(Message message) {
        ExtensionElement extension = message.getExtension("depart-queue", "http://jabber.org/protocol/workgroup");
        ExtensionElement extension2 = message.getExtension(QueueUpdate.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
        if (extension != null) {
            String string = message.getFrom().toString();
            getListener().workgroupDeparted(string);
            LogInstrumentation.d(DEBUG_TAG, "Workgroup " + string + " is departed");
            return;
        }
        if (extension2 != null) {
            QueueUpdate queueUpdate = (QueueUpdate) extension2;
            if (queueUpdate.getPosition() != -1) {
                manageUpdateQueueStatus(queueUpdate, message.getFrom().toString());
                return;
            }
            return;
        }
        MUCUser mUCUser = (MUCUser) message.getExtension("x", MUCUser.NAMESPACE);
        MUCUser.Invite invite = mUCUser != null ? mUCUser.getInvite() : null;
        if (invite != null) {
            EntityJid from = invite.getFrom();
            Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
            if (StringsKt.contains$default((CharSequence) from, (CharSequence) WorkgroupInformation.ELEMENT_NAME, false, 2, (Object) null)) {
                ExtensionElement extension3 = message.getExtension("session", "http://jivesoftware.com/protocol/workgroup");
                String sessionID = extension3 != null ? ((SessionID) extension3).getSessionID() : null;
                ExtensionElement extension4 = message.getExtension("metadata", "http://jivesoftware.com/protocol/workgroup");
                Map<String, List<String>> metaData = extension4 != null ? ((MetaData) extension4).getMetaData() : null;
                XMPPConnection xMPPConnection = this.connection;
                getListener().workgroupInvitationReceived(invite.getFrom().toString(), new WorkgroupInvitation(xMPPConnection != null ? xMPPConnection.getUser() : null, message.getFrom(), invite.getFrom(), sessionID, message.getBody(), message.getFrom(), metaData));
                LogInstrumentation.d(DEBUG_TAG, "Workgroup " + ((Object) message.getFrom()) + " is invited");
            }
        }
    }
}
