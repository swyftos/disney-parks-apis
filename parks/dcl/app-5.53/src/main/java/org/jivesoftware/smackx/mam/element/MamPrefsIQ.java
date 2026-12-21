package org.jivesoftware.smackx.mam.element;

import java.util.List;
import org.jivesoftware.smack.packet.IQ;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MamPrefsIQ extends IQ {
    public static final String ELEMENT = "prefs";
    public static final String NAMESPACE = "urn:xmpp:mam:2";
    private final List<Jid> alwaysJids;
    private final DefaultBehavior defaultBehavior;
    private final List<Jid> neverJids;

    public enum DefaultBehavior {
        always,
        never,
        roster
    }

    public MamPrefsIQ() {
        super(ELEMENT, "urn:xmpp:mam:2");
        this.alwaysJids = null;
        this.neverJids = null;
        this.defaultBehavior = null;
    }

    public MamPrefsIQ(List<Jid> list, List<Jid> list2, DefaultBehavior defaultBehavior) {
        super(ELEMENT, "urn:xmpp:mam:2");
        setType(IQ.Type.set);
        this.alwaysJids = list;
        this.neverJids = list2;
        this.defaultBehavior = defaultBehavior;
    }

    public List<Jid> getAlwaysJids() {
        return this.alwaysJids;
    }

    public List<Jid> getNeverJids() {
        return this.neverJids;
    }

    public DefaultBehavior getDefault() {
        return this.defaultBehavior;
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        if (getType().equals(IQ.Type.set) || getType().equals(IQ.Type.result)) {
            iQChildElementXmlStringBuilder.attribute("default", this.defaultBehavior);
        }
        if (this.alwaysJids == null && this.neverJids == null) {
            iQChildElementXmlStringBuilder.setEmptyElement();
            return iQChildElementXmlStringBuilder;
        }
        iQChildElementXmlStringBuilder.rightAngleBracket();
        List<Jid> list = this.alwaysJids;
        if (list != null) {
            iQChildElementXmlStringBuilder.append(new MamElements.AlwaysJidListElement(list));
        }
        List<Jid> list2 = this.neverJids;
        if (list2 != null) {
            iQChildElementXmlStringBuilder.append(new MamElements.NeverJidListElement(list2));
        }
        return iQChildElementXmlStringBuilder;
    }
}
