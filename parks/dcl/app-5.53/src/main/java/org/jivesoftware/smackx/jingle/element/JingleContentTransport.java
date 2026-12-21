package org.jivesoftware.smackx.jingle.element;

import java.util.Collections;
import java.util.List;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class JingleContentTransport implements ExtensionElement {
    public static final String ELEMENT = "transport";
    protected final List<JingleContentTransportCandidate> candidates;
    protected final JingleContentTransportInfo info;

    protected void addExtraAttributes(XmlStringBuilder xmlStringBuilder) {
    }

    protected JingleContentTransport(List<JingleContentTransportCandidate> list) {
        this(list, null);
    }

    protected JingleContentTransport(List<JingleContentTransportCandidate> list, JingleContentTransportInfo jingleContentTransportInfo) {
        if (list != null) {
            this.candidates = Collections.unmodifiableList(list);
        } else {
            this.candidates = Collections.EMPTY_LIST;
        }
        this.info = jingleContentTransportInfo;
    }

    public List<JingleContentTransportCandidate> getCandidates() {
        return this.candidates;
    }

    public JingleContentTransportInfo getInfo() {
        return this.info;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        addExtraAttributes(xmlStringBuilder);
        if (this.candidates.isEmpty() && this.info == null) {
            xmlStringBuilder.closeEmptyElement();
            return xmlStringBuilder;
        }
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append(this.candidates);
        xmlStringBuilder.optElement(this.info);
        xmlStringBuilder.closeElement(this);
        return xmlStringBuilder;
    }
}
