package org.jivesoftware.smack.packet;

import javax.xml.namespace.QName;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Session extends SimpleIQ {
    public static final String ELEMENT = "session";
    public static final String NAMESPACE = "urn:ietf:params:xml:ns:xmpp-session";

    public Session() {
        super("session", NAMESPACE);
        setType(IQ.Type.set);
    }

    public static class Feature implements ExtensionElement {
        public static final String OPTIONAL_ELEMENT = "optional";
        public static final QName QNAME = new QName(Session.NAMESPACE, "session");
        private final boolean optional;

        public Feature(boolean z) {
            this.optional = z;
        }

        public boolean isOptional() {
            return this.optional;
        }

        @Override // org.jivesoftware.smack.packet.NamedElement
        public String getElementName() {
            return "session";
        }

        @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
        public String getNamespace() {
            return Session.NAMESPACE;
        }

        @Override // org.jivesoftware.smack.packet.Element
        public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
            XmlStringBuilder xmlStringBuilder = new XmlStringBuilder((ExtensionElement) this);
            if (this.optional) {
                xmlStringBuilder.rightAngleBracket();
                xmlStringBuilder.emptyElement(OPTIONAL_ELEMENT);
                xmlStringBuilder.closeElement(this);
                return xmlStringBuilder;
            }
            xmlStringBuilder.closeEmptyElement();
            return xmlStringBuilder;
        }
    }
}
