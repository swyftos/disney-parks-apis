package org.jivesoftware.smackx.sid.element;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class StableAndUniqueIdElement implements ExtensionElement {
    public static final String ATTR_ID = "id";
    private final String id;

    public StableAndUniqueIdElement() {
        this.id = StringUtils.secureUniqueRandomString();
    }

    public String getId() {
        return this.id;
    }

    public StableAndUniqueIdElement(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("Argument 'id' cannot be null or empty.");
        }
        this.id = str;
    }
}
