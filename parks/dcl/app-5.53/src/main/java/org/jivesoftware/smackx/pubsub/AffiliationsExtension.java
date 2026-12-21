package org.jivesoftware.smackx.pubsub;

import java.util.Collections;
import java.util.List;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AffiliationsExtension extends NodeExtension {
    protected List<Affiliation> items;

    public AffiliationsExtension() {
        this(null);
    }

    public AffiliationsExtension(List<Affiliation> list) {
        this(list, (String) null);
    }

    public AffiliationsExtension(Affiliation.AffiliationNamespace affiliationNamespace, List<Affiliation> list) {
        this(affiliationNamespace, list, null);
    }

    public AffiliationsExtension(List<Affiliation> list, String str) {
        this(Affiliation.AffiliationNamespace.basic, list, str);
    }

    public AffiliationsExtension(Affiliation.AffiliationNamespace affiliationNamespace, List<Affiliation> list, String str) {
        super(affiliationNamespace.type, str);
        List list2 = Collections.EMPTY_LIST;
        this.items = list;
    }

    public List<Affiliation> getAffiliations() {
        return this.items;
    }

    @Override // org.jivesoftware.smackx.pubsub.NodeExtension
    protected void addXml(XmlStringBuilder xmlStringBuilder) {
        List<Affiliation> list = this.items;
        if (list == null || list.size() == 0) {
            xmlStringBuilder.closeEmptyElement();
            return;
        }
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append(this.items);
        xmlStringBuilder.closeElement(this);
    }
}
