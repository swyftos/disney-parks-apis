package org.jivesoftware.smack.packet;

import java.util.List;
import java.util.Locale;
import javax.xml.namespace.QName;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class IQ extends Stanza implements IqView {
    public static final String IQ_ELEMENT = "iq";
    public static final String QUERY_ELEMENT = "query";
    private final String childElementName;
    private final String childElementNamespace;
    private final QName childElementQName;
    private Type type;

    protected abstract IQChildElementXmlStringBuilder getIQChildElementBuilder(IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder);

    protected IQ(IQ iq) {
        super(iq);
        this.type = Type.get;
        this.type = iq.getType();
        this.childElementName = iq.childElementName;
        this.childElementNamespace = iq.childElementNamespace;
        this.childElementQName = iq.childElementQName;
    }

    protected IQ(String str, String str2) {
        this(IqData.EMPTY, str, str2);
    }

    protected IQ(AbstractIqBuilder<?> abstractIqBuilder, String str, String str2) {
        this(abstractIqBuilder, str != null ? new QName(str2, str) : null);
    }

    protected IQ(AbstractIqBuilder<?> abstractIqBuilder, QName qName) {
        super(abstractIqBuilder);
        this.type = Type.get;
        this.type = abstractIqBuilder.type;
        if (qName != null) {
            this.childElementQName = qName;
            this.childElementName = qName.getLocalPart();
            this.childElementNamespace = qName.getNamespaceURI();
        } else {
            this.childElementQName = null;
            this.childElementName = null;
            this.childElementNamespace = null;
        }
    }

    @Override // org.jivesoftware.smack.packet.IqView
    public Type getType() {
        return this.type;
    }

    public void setType(Type type) {
        this.type = (Type) Objects.requireNonNull(type, "type must not be null");
    }

    public final QName getChildElementQName() {
        return this.childElementQName;
    }

    public final String getChildElementName() {
        return this.childElementName;
    }

    public final String getChildElementNamespace() {
        return this.childElementNamespace;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public final String getElementName() {
        return IQ_ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.Stanza
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("IQ Stanza (");
        sb.append(getChildElementName());
        sb.append(' ');
        sb.append(getChildElementNamespace());
        sb.append(") [");
        logCommonAttributes(sb);
        sb.append("type=");
        sb.append(this.type);
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    @Override // org.jivesoftware.smack.packet.Element
    public final XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        addCommonAttributes(xmlStringBuilder);
        Type type = this.type;
        if (type == null) {
            xmlStringBuilder.attribute("type", "get");
        } else {
            xmlStringBuilder.attribute("type", type.toString());
        }
        xmlStringBuilder.rightAngleBracket();
        appendInnerXml(xmlStringBuilder);
        xmlStringBuilder.closeElement(IQ_ELEMENT);
        return xmlStringBuilder;
    }

    public final XmlStringBuilder getChildElementXML() {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder();
        appendInnerXml(xmlStringBuilder);
        return xmlStringBuilder;
    }

    private void appendInnerXml(XmlStringBuilder xmlStringBuilder) {
        if (this.type == Type.error) {
            appendErrorIfExists(xmlStringBuilder);
        }
        if (this.childElementName == null) {
            return;
        }
        IQChildElementXmlStringBuilder iQChildElementBuilder = getIQChildElementBuilder(new IQChildElementXmlStringBuilder(getChildElementName(), getChildElementNamespace(), null, xmlStringBuilder.getXmlEnvironment()));
        if (iQChildElementBuilder == null) {
            return;
        }
        xmlStringBuilder.append((XmlStringBuilder) iQChildElementBuilder);
        List<ExtensionElement> extensions = getExtensions();
        if (iQChildElementBuilder.isEmptyElement) {
            if (extensions.isEmpty()) {
                xmlStringBuilder.closeEmptyElement();
                return;
            }
            xmlStringBuilder.rightAngleBracket();
        }
        xmlStringBuilder.append(extensions);
        xmlStringBuilder.closeElement(iQChildElementBuilder.element);
    }

    public static IQ createResultIQ(IQ iq) {
        return new EmptyResultIQ(iq);
    }

    public static ErrorIQ createErrorResponse(IQ iq, StanzaError stanzaError) {
        return ErrorIQ.createErrorResponse(iq, stanzaError);
    }

    @Deprecated
    public static ErrorIQ createErrorResponse(IQ iq, StanzaError.Builder builder) {
        return createErrorResponse(iq, builder.build());
    }

    public static ErrorIQ createErrorResponse(IQ iq, StanzaError.Condition condition) {
        return createErrorResponse(iq, StanzaError.getBuilder(condition).build());
    }

    public enum Type {
        get,
        set,
        result,
        error;

        public static Type fromString(String str) {
            return valueOf(str.toLowerCase(Locale.US));
        }
    }

    public enum ResponseType {
        result(Type.result),
        error(Type.error);

        final Type type;

        ResponseType(Type type) {
            this.type = type;
        }

        Type getType() {
            return this.type;
        }
    }

    public static class IQChildElementXmlStringBuilder extends XmlStringBuilder {
        private final String element;
        private boolean isEmptyElement;

        public IQChildElementXmlStringBuilder(ExtensionElement extensionElement, XmlEnvironment xmlEnvironment) {
            this(extensionElement.getElementName(), extensionElement.getNamespace(), extensionElement.getLanguage(), xmlEnvironment);
        }

        private IQChildElementXmlStringBuilder(String str, String str2, String str3, XmlEnvironment xmlEnvironment) {
            super(str, str2, str3, xmlEnvironment);
            this.element = str;
        }

        public void setEmptyElement() {
            this.isEmptyElement = true;
        }
    }
}
