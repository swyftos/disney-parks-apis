package org.jivesoftware.smackx.pubsub;

import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ItemDeleteEvent extends SubscriptionEvent {
    private List<String> itemIds;

    public ItemDeleteEvent(String str, List<String> list, List<String> list2) {
        super(str, list2);
        this.itemIds = Collections.EMPTY_LIST;
        if (list == null) {
            throw new IllegalArgumentException("deletedItemIds cannot be null");
        }
        this.itemIds = list;
    }

    public List<String> getItemIds() {
        return Collections.unmodifiableList(this.itemIds);
    }

    public String toString() {
        return getClass().getName() + "  [subscriptions: " + getSubscriptions() + "], [Deleted Items: " + this.itemIds + AbstractJsonLexerKt.END_LIST;
    }
}
