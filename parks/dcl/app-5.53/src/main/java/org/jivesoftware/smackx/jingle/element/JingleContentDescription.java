package org.jivesoftware.smackx.jingle.element;

import java.util.Collections;
import java.util.List;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.NamedElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class JingleContentDescription implements ExtensionElement {
    public static final String ELEMENT = "description";
    private final List<NamedElement> payloads;

    protected void addExtraAttributes(XmlStringBuilder xmlStringBuilder) {
    }

    protected JingleContentDescription(List<? extends NamedElement> list) {
        if (list != null) {
            this.payloads = Collections.unmodifiableList(list);
        } else {
            this.payloads = Collections.EMPTY_LIST;
        }
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    public List<NamedElement> getJingleContentDescriptionChildren() {
        return this.payloads;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder((ExtensionElement) this);
        addExtraAttributes(xmlStringBuilder);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append(this.payloads);
        xmlStringBuilder.closeElement(this);
        return xmlStringBuilder;
    }
}
