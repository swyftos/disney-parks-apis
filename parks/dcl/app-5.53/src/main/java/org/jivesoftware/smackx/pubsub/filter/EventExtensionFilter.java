package org.jivesoftware.smackx.pubsub.filter;

import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smackx.pubsub.EventElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class EventExtensionFilter extends StanzaExtensionFilter {
    public static final EventExtensionFilter INSTANCE = new EventExtensionFilter();

    private EventExtensionFilter() {
        super(EventElement.ELEMENT, EventElement.NAMESPACE);
    }
}
