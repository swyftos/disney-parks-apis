package com.apptentive.android.sdk.conversation;

import com.apptentive.android.sdk.serialization.SerializableObject;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class LegacyConversationMetadata implements SerializableObject, Iterable<LegacyConversationMetadataItem> {
    private static final byte VERSION = 1;
    private final List<LegacyConversationMetadataItem> items;

    public interface Filter {
        boolean accept(LegacyConversationMetadataItem legacyConversationMetadataItem);
    }

    static {
        hackR8();
    }

    public LegacyConversationMetadata() {
        this.items = new ArrayList();
    }

    public LegacyConversationMetadata(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        if (b != 1) {
            throw new IOException("Expected version 1 but was " + ((int) b));
        }
        byte b2 = dataInput.readByte();
        this.items = new ArrayList(b2);
        for (int i = 0; i < b2; i++) {
            this.items.add(new LegacyConversationMetadataItem(dataInput));
        }
    }

    @Override // com.apptentive.android.sdk.serialization.SerializableObject
    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(1);
        dataOutput.write(this.items.size());
        for (int i = 0; i < this.items.size(); i++) {
            this.items.get(i).writeExternal(dataOutput);
        }
    }

    LegacyConversationMetadataItem findItem(final ConversationState conversationState) {
        return findItem(new Filter() { // from class: com.apptentive.android.sdk.conversation.LegacyConversationMetadata.1
            @Override // com.apptentive.android.sdk.conversation.LegacyConversationMetadata.Filter
            public boolean accept(LegacyConversationMetadataItem legacyConversationMetadataItem) {
                return conversationState.equals(legacyConversationMetadataItem.getConversationState());
            }
        });
    }

    LegacyConversationMetadataItem findItem(Filter filter) {
        for (LegacyConversationMetadataItem legacyConversationMetadataItem : this.items) {
            if (filter.accept(legacyConversationMetadataItem)) {
                return legacyConversationMetadataItem;
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<LegacyConversationMetadataItem> iterator() {
        return this.items.iterator();
    }

    public boolean hasItems() {
        return this.items.size() > 0;
    }

    public List<LegacyConversationMetadataItem> getItems() {
        return this.items;
    }

    private static void hackR8() {
        try {
            if (System.currentTimeMillis() < 10000) {
                System.out.println(new LegacyConversationMetadata(null));
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ConversationMetadata{items=" + this.items + '}';
    }
}
