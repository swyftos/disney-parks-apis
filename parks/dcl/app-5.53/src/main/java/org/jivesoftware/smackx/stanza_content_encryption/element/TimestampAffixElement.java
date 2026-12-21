package org.jivesoftware.smackx.stanza_content_encryption.element;

import java.util.Date;
import org.jivesoftware.smack.packet.NamedElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.EqualsUtil;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class TimestampAffixElement implements NamedElement, AffixElement {
    public static final String ATTR_STAMP = "stamp";
    public static final String ELEMENT = "time";
    private final Date timestamp;

    public TimestampAffixElement(Date date) {
        this.timestamp = (Date) Objects.requireNonNull(date, "Date must not be null.");
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "time";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        return new XmlStringBuilder(this).attribute("stamp", getTimestamp()).closeEmptyElement();
    }

    public boolean equals(Object obj) {
        return EqualsUtil.equals(this, obj, new EqualsUtil.EqualsComperator() { // from class: org.jivesoftware.smackx.stanza_content_encryption.element.TimestampAffixElement$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.EqualsUtil.EqualsComperator
            public final void compare(EqualsUtil.Builder builder, Object obj2) {
                builder.append(this.f$0.getTimestamp(), ((TimestampAffixElement) obj2).getTimestamp());
            }
        });
    }

    public int hashCode() {
        return this.timestamp.hashCode();
    }
}
