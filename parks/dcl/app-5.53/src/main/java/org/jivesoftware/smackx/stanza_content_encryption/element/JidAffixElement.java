package org.jivesoftware.smackx.stanza_content_encryption.element;

import org.jivesoftware.smack.packet.NamedElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.EqualsUtil;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class JidAffixElement implements NamedElement, AffixElement {
    public static final String ATTR_JID = "jid";
    private final Jid jid;

    public JidAffixElement(Jid jid) {
        this.jid = (Jid) Objects.requireNonNull(jid, "Value of 'jid' MUST NOT be null.");
    }

    public Jid getJid() {
        return this.jid;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        return new XmlStringBuilder(this).attribute("jid", getJid()).closeEmptyElement();
    }

    public final boolean equals(Object obj) {
        return EqualsUtil.equals(this, obj, new EqualsUtil.EqualsComperator() { // from class: org.jivesoftware.smackx.stanza_content_encryption.element.JidAffixElement$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.EqualsUtil.EqualsComperator
            public final void compare(EqualsUtil.Builder builder, Object obj2) {
                JidAffixElement jidAffixElement = this.f$0;
                JidAffixElement jidAffixElement2 = (JidAffixElement) obj2;
                builder.append(jidAffixElement.getJid(), jidAffixElement2.getJid()).append(jidAffixElement.getElementName(), jidAffixElement2.getElementName());
            }
        });
    }

    public final int hashCode() {
        return (getElementName() + getJid().toString()).hashCode();
    }
}
