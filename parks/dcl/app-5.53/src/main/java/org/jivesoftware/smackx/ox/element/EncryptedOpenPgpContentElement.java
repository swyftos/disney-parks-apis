package org.jivesoftware.smackx.ox.element;

import java.util.Date;
import java.util.List;
import java.util.Set;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.util.Objects;
import org.jivesoftware.smack.util.RandomUtil;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class EncryptedOpenPgpContentElement extends OpenPgpContentElement {
    public static final String ELEM_RPAD = "rpad";
    private final String rpad;

    protected EncryptedOpenPgpContentElement(Set<? extends Jid> set, String str, Date date, List<ExtensionElement> list) {
        super((Set) Objects.requireNonNullNorEmpty(set, "Encrypted OpenPGP content elements must have at least one 'to' attribute."), date, list);
        this.rpad = (String) Objects.requireNonNull(str);
    }

    protected EncryptedOpenPgpContentElement(Set<? extends Jid> set, List<ExtensionElement> list) {
        super((Set) Objects.requireNonNullNorEmpty(set, "Encrypted OpenPGP content elements must have at least one 'to' attribute."), new Date(), list);
        this.rpad = createRandomPadding();
    }

    private static String createRandomPadding() {
        return StringUtils.randomString(RandomUtil.nextSecureRandomInt(256));
    }

    @Override // org.jivesoftware.smackx.ox.element.OpenPgpContentElement
    protected void addCommonXml(XmlStringBuilder xmlStringBuilder) {
        super.addCommonXml(xmlStringBuilder);
        xmlStringBuilder.openElement("rpad").escape(this.rpad).closeElement("rpad");
    }
}
