package org.jivesoftware.smackx.usertune.element;

import java.net.URI;
import javax.xml.namespace.QName;
import org.bouncycastle.i18n.MessageBundle;
import org.jivesoftware.smack.datatypes.UInt16;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.EqualsUtil;
import org.jivesoftware.smack.util.HashCode;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class UserTuneElement implements ExtensionElement {
    public static final String NAMESPACE = "http://jabber.org/protocol/tune";
    private final String artist;
    private final UInt16 length;
    private final Integer rating;
    private final String source;
    private final String title;
    private final String track;
    private final URI uri;
    public static final String ELEMENT = "tune";
    public static final QName QNAME = new QName("http://jabber.org/protocol/tune", ELEMENT);
    public static final UserTuneElement EMPTY_USER_TUNE = null;

    private UserTuneElement(Builder builder) {
        this.artist = builder.artist;
        this.length = builder.length;
        this.rating = builder.rating;
        this.source = builder.source;
        this.title = builder.title;
        this.track = builder.track;
        this.uri = builder.uri;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/tune";
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    public String getArtist() {
        return this.artist;
    }

    public UInt16 getLength() {
        return this.length;
    }

    public Integer getRating() {
        return this.rating;
    }

    public String getSource() {
        return this.source;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrack() {
        return this.track;
    }

    public URI getUri() {
        return this.uri;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder((ExtensionElement) this);
        if (isEmptyUserTune()) {
            return xmlStringBuilder.closeEmptyElement();
        }
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.optElement("artist", this.artist);
        xmlStringBuilder.optElement(Range.ATTR_LENGTH, (CharSequence) this.length);
        xmlStringBuilder.optElement("rating", this.rating);
        xmlStringBuilder.optElement("source", this.source);
        xmlStringBuilder.optElement(MessageBundle.TITLE_ENTRY, this.title);
        xmlStringBuilder.optElement("track", this.track);
        xmlStringBuilder.optElement("uri", this.uri);
        return xmlStringBuilder.closeElement(getElementName());
    }

    private boolean isEmptyUserTune() {
        return equals(EMPTY_USER_TUNE);
    }

    public static boolean hasUserTuneElement(Message message) {
        return message.hasExtension(UserTuneElement.class);
    }

    public static UserTuneElement from(Message message) {
        return (UserTuneElement) message.getExtension(UserTuneElement.class);
    }

    public int hashCode() {
        return HashCode.builder().append(this.artist).append(this.length).append(this.rating).append(this.source).append(this.title).append(this.track).append(this.uri).build();
    }

    public boolean equals(Object obj) {
        return EqualsUtil.equals(this, obj, new EqualsUtil.EqualsComperator() { // from class: org.jivesoftware.smackx.usertune.element.UserTuneElement$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.EqualsUtil.EqualsComperator
            public final void compare(EqualsUtil.Builder builder, Object obj2) {
                UserTuneElement userTuneElement = this.f$0;
                UserTuneElement userTuneElement2 = (UserTuneElement) obj2;
                builder.append(userTuneElement.artist, userTuneElement2.artist).append(userTuneElement.length, userTuneElement2.length).append(userTuneElement.rating, userTuneElement2.rating).append(userTuneElement.source, userTuneElement2.source).append(userTuneElement.title, userTuneElement2.title).append(userTuneElement.track, userTuneElement2.track).append(userTuneElement.uri, userTuneElement2.uri);
            }
        });
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public static final class Builder {
        private String artist;
        private UInt16 length;
        private Integer rating;
        private String source;
        private String title;
        private String track;
        private URI uri;

        private Builder() {
        }

        public Builder setArtist(String str) {
            this.artist = str;
            return this;
        }

        public Builder setLength(int i) {
            return setLength(UInt16.from(i));
        }

        public Builder setLength(UInt16 uInt16) {
            this.length = uInt16;
            return this;
        }

        public Builder setRating(int i) {
            this.rating = Integer.valueOf(i);
            return this;
        }

        public Builder setSource(String str) {
            this.source = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setTrack(String str) {
            this.track = str;
            return this;
        }

        public Builder setUri(URI uri) {
            this.uri = uri;
            return this;
        }

        public UserTuneElement build() {
            return new UserTuneElement(this);
        }
    }
}
