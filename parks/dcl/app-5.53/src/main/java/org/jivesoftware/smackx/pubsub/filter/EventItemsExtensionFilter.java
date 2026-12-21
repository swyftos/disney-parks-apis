package org.jivesoftware.smackx.pubsub.filter;

import org.jivesoftware.smack.filter.ExtensionElementFilter;
import org.jivesoftware.smackx.pubsub.EventElement;
import org.jivesoftware.smackx.pubsub.EventElementType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class EventItemsExtensionFilter extends ExtensionElementFilter<EventElement> {
    public static final EventItemsExtensionFilter INSTANCE = new EventItemsExtensionFilter();

    private EventItemsExtensionFilter() {
        super(EventElement.class);
    }

    @Override // org.jivesoftware.smack.filter.ExtensionElementFilter
    public boolean accept(EventElement eventElement) {
        return eventElement.getEventType() == EventElementType.items;
    }
}
