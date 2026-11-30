package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jivesoftware.smackx.delay.packet.DelayInformation;

/* JADX INFO: compiled from: DelayTimestampExtension.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xepd001/DelayTimestampExtension;", "Lorg/jivesoftware/smack/packet/ExtensionElement;", "timestamp", "", "<init>", "(Ljava/lang/String;)V", "getTimestamp", "()Ljava/lang/String;", "getElementName", "getNamespace", "toXML", "", "xmlEnvironment", "Lorg/jivesoftware/smack/packet/XmlEnvironment;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DelayTimestampExtension implements ExtensionElement {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String timestamp;

    public DelayTimestampExtension(String str) {
        this.timestamp = str;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return DelayInformation.ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return DelayInformation.NAMESPACE;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append((CharSequence) this.timestamp);
        xmlStringBuilder.closeElement(DelayInformation.ELEMENT);
        return xmlStringBuilder;
    }

    /* JADX INFO: compiled from: DelayTimestampExtension.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xepd001/DelayTimestampExtension$Companion;", "", "<init>", "()V", "NAMESPACE", "", "ELEMENT_NAME", "copyDelayTimestamp", "", AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "Lorg/jivesoftware/smack/packet/Message;", "destiny", "getDelayTimestamp", "message", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void copyDelayTimestamp(Message origin, Message destiny) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(destiny, "destiny");
            DelayTimestampExtension delayTimestampExtension = (DelayTimestampExtension) origin.getExtension(DelayInformation.ELEMENT, DelayInformation.NAMESPACE);
            if (delayTimestampExtension != null) {
                destiny.addExtension(delayTimestampExtension);
            }
        }

        public final String getDelayTimestamp(Message message) {
            String timestamp;
            Intrinsics.checkNotNullParameter(message, "message");
            DelayTimestampExtension delayTimestampExtension = (DelayTimestampExtension) message.getExtension(DelayInformation.ELEMENT, DelayInformation.NAMESPACE);
            return (delayTimestampExtension == null || (timestamp = delayTimestampExtension.getTimestamp()) == null) ? "" : timestamp;
        }
    }
}
