package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import kotlin.Metadata;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: compiled from: ResentExtension.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xepd001/ResentExtension;", "Lorg/jivesoftware/smack/packet/ExtensionElement;", "<init>", "()V", "getElementName", "", "getNamespace", "toXML", "", "xmlEnvironment", "Lorg/jivesoftware/smack/packet/XmlEnvironment;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResentExtension implements ExtensionElement {
    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "resent";
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "com.disney.cruise";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        return new XmlStringBuilder(this, xmlEnvironment).rightAngleBracket().closeElement("resent");
    }
}
