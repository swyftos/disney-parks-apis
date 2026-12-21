package org.jivesoftware.smackx.xevent.packet;

import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MessageEvent implements ExtensionElement {
    public static final String CANCELLED = "cancelled";
    public static final String COMPOSING = "composing";
    public static final String DELIVERED = "delivered";
    public static final String DISPLAYED = "displayed";
    public static final String ELEMENT = "x";
    public static final String NAMESPACE = "jabber:x:event";
    public static final String OFFLINE = "offline";
    private boolean offline = false;
    private boolean delivered = false;
    private boolean displayed = false;
    private boolean composing = false;
    private boolean cancelled = true;
    private String packetID = null;

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "x";
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return NAMESPACE;
    }

    public boolean isComposing() {
        return this.composing;
    }

    public boolean isDelivered() {
        return this.delivered;
    }

    public boolean isDisplayed() {
        return this.displayed;
    }

    public boolean isOffline() {
        return this.offline;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public String getStanzaId() {
        return this.packetID;
    }

    public List<String> getEventTypes() {
        ArrayList arrayList = new ArrayList();
        if (isDelivered()) {
            arrayList.add(DELIVERED);
        }
        if (!isMessageEventRequest() && isCancelled()) {
            arrayList.add(CANCELLED);
        }
        if (isComposing()) {
            arrayList.add(COMPOSING);
        }
        if (isDisplayed()) {
            arrayList.add(DISPLAYED);
        }
        if (isOffline()) {
            arrayList.add("offline");
        }
        return arrayList;
    }

    public void setComposing(boolean z) {
        this.composing = z;
        setCancelled(false);
    }

    public void setDelivered(boolean z) {
        this.delivered = z;
        setCancelled(false);
    }

    public void setDisplayed(boolean z) {
        this.displayed = z;
        setCancelled(false);
    }

    public void setOffline(boolean z) {
        this.offline = z;
        setCancelled(false);
    }

    public void setCancelled(boolean z) {
        this.cancelled = z;
    }

    public void setStanzaId(String str) {
        this.packetID = str;
    }

    public boolean isMessageEventRequest() {
        return this.packetID == null;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.less);
        sb.append(getElementName());
        sb.append(" xmlns=\"");
        sb.append(getNamespace());
        sb.append("\">");
        if (isOffline()) {
            sb.append(Typography.less);
            sb.append("offline");
            sb.append("/>");
        }
        if (isDelivered()) {
            sb.append(Typography.less);
            sb.append(DELIVERED);
            sb.append("/>");
        }
        if (isDisplayed()) {
            sb.append(Typography.less);
            sb.append(DISPLAYED);
            sb.append("/>");
        }
        if (isComposing()) {
            sb.append(Typography.less);
            sb.append(COMPOSING);
            sb.append("/>");
        }
        if (getStanzaId() != null) {
            sb.append("<id>");
            sb.append(getStanzaId());
            sb.append("</id>");
        }
        sb.append("</");
        sb.append(getElementName());
        sb.append(Typography.greater);
        return sb.toString();
    }
}
