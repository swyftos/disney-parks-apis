package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class ChatMarkersElements$ChatMarkerExtensionWithId implements ExtensionElement {
    protected final String id;

    protected ChatMarkersElements$ChatMarkerExtensionWithId(String id) {
        this.id = (String) StringUtils.requireNotNullOrEmpty(id, "Message ID must not be null");
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.attribute(AnalyticsConstants.EVENT_ID, this.id);
        xmlStringBuilder.closeEmptyElement();
        return xmlStringBuilder;
    }
}
