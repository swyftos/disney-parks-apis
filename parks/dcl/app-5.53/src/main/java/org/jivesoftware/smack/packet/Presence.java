package org.jivesoftware.smack.packet;

import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransportCandidate;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class Presence extends MessageOrPresence<PresenceBuilder> implements PresenceView {
    public static final String ELEMENT = "presence";
    private Mode mode;
    private Byte priority;
    private String status;
    private Type type;

    @Deprecated
    public Presence(Type type) {
        this.type = Type.available;
        this.status = null;
        this.mode = null;
        setType(type);
    }

    @Deprecated
    public Presence(Jid jid, Type type) {
        this(type);
        setTo(jid);
    }

    @Deprecated
    public Presence(Type type, String str, int i, Mode mode) {
        this.type = Type.available;
        this.status = null;
        this.mode = null;
        setType(type);
        setStatus(str);
        setPriority(i);
        setMode(mode);
    }

    Presence(PresenceBuilder presenceBuilder) {
        super(presenceBuilder);
        this.type = Type.available;
        this.status = null;
        this.mode = null;
        this.type = presenceBuilder.type;
        this.status = presenceBuilder.status;
        this.priority = presenceBuilder.priority;
        this.mode = presenceBuilder.mode;
    }

    public Presence(Presence presence) {
        super(presence);
        this.type = Type.available;
        this.status = null;
        this.mode = null;
        this.type = presence.type;
        this.status = presence.status;
        this.priority = presence.priority;
        this.mode = presence.mode;
    }

    public boolean isAvailable() {
        return this.type == Type.available;
    }

    public boolean isAway() {
        if (this.type != Type.available) {
            return false;
        }
        Mode mode = this.mode;
        return mode == Mode.away || mode == Mode.xa || mode == Mode.dnd;
    }

    @Override // org.jivesoftware.smack.packet.PresenceView
    public Type getType() {
        return this.type;
    }

    @Deprecated
    public void setType(Type type) {
        this.type = (Type) Objects.requireNonNull(type, "Type cannot be null");
    }

    @Override // org.jivesoftware.smack.packet.PresenceView
    public String getStatus() {
        return this.status;
    }

    @Deprecated
    public void setStatus(String str) {
        this.status = str;
    }

    @Override // org.jivesoftware.smack.packet.PresenceView
    public int getPriority() {
        return getPriorityByte();
    }

    @Override // org.jivesoftware.smack.packet.PresenceView
    public byte getPriorityByte() {
        Byte b = this.priority;
        if (b == null) {
            return (byte) 0;
        }
        return b.byteValue();
    }

    @Deprecated
    public void setPriority(int i) {
        if (i < -128 || i > 127) {
            throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 127.");
        }
        setPriority((byte) i);
    }

    public void setPriority(byte b) {
        this.priority = Byte.valueOf(b);
    }

    @Override // org.jivesoftware.smack.packet.PresenceView
    public Mode getMode() {
        Mode mode = this.mode;
        return mode == null ? Mode.available : mode;
    }

    @Deprecated
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.MessageOrPresence
    public PresenceBuilder asBuilder() {
        return StanzaBuilder.buildPresenceFrom(this, getStanzaId());
    }

    @Override // org.jivesoftware.smack.packet.MessageOrPresence
    public PresenceBuilder asBuilder(String str) {
        return StanzaBuilder.buildPresenceFrom(this, str);
    }

    @Override // org.jivesoftware.smack.packet.MessageOrPresence
    public PresenceBuilder asBuilder(XMPPConnection xMPPConnection) {
        return xMPPConnection.getStanzaFactory().buildPresenceStanzaFrom(this);
    }

    @Override // org.jivesoftware.smack.packet.Stanza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Presence Stanza [");
        logCommonAttributes(sb);
        sb.append("type=");
        sb.append(this.type);
        sb.append(AbstractJsonLexerKt.COMMA);
        if (this.mode != null) {
            sb.append("mode=");
            sb.append(this.mode);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if (!StringUtils.isNullOrEmpty(this.status)) {
            sb.append("status=");
            sb.append(this.status);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if (this.priority != null) {
            sb.append("prio=");
            sb.append(this.priority);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        Mode mode;
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        addCommonAttributes(xmlStringBuilder);
        Enum<?> r4 = this.type;
        if (r4 != Type.available) {
            xmlStringBuilder.attribute("type", r4);
        }
        List<ExtensionElement> extensions = getExtensions();
        if (this.status == null && this.priority == null && (((mode = this.mode) == null || mode == Mode.available) && extensions.isEmpty() && getError() == null)) {
            return xmlStringBuilder.closeEmptyElement();
        }
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.optElement(MUCUser.Status.ELEMENT, this.status);
        xmlStringBuilder.optElement(JingleS5BTransportCandidate.ATTR_PRIORITY, this.priority);
        Enum<?> r1 = this.mode;
        if (r1 != null && r1 != Mode.available) {
            xmlStringBuilder.element("show", r1);
        }
        xmlStringBuilder.append(extensions);
        appendErrorIfExists(xmlStringBuilder);
        xmlStringBuilder.closeElement(ELEMENT);
        return xmlStringBuilder;
    }

    @Deprecated
    public Presence clone() {
        return new Presence(this);
    }

    @Deprecated
    public Presence cloneWithNewId() {
        Presence presenceClone = clone();
        presenceClone.setNewStanzaId();
        return presenceClone;
    }

    public enum Type {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe;

        public static Type fromString(String str) {
            return valueOf(str.toLowerCase(Locale.US));
        }
    }

    public enum Mode {
        chat,
        available,
        away,
        xa,
        dnd;

        public static Mode fromString(String str) {
            return valueOf(str.toLowerCase(Locale.US));
        }
    }
}
