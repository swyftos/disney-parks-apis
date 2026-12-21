package org.jivesoftware.smack.packet;

import javax.xml.namespace.QName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface FullyQualifiedElement extends NamedElement, XmlLangElement {
    default String getLanguage() {
        return null;
    }

    String getNamespace();

    default QName getQName() {
        return new QName(getNamespace(), getElementName());
    }
}
