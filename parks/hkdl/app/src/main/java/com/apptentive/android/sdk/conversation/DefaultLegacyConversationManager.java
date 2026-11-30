package com.apptentive.android.sdk.conversation;

import android.content.Context;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import com.apptentive.android.sdk.Encryption;
import com.apptentive.android.sdk.encryption.EncryptionFactory;
import com.apptentive.android.sdk.encryption.SecurityManager;
import com.apptentive.android.sdk.serialization.ObjectSerialization;
import com.apptentive.android.sdk.storage.SerializerException;
import com.apptentive.android.sdk.util.Constants;
import com.apptentive.android.sdk.util.StringUtils;
import com.apptentive.android.sdk.util.Util;
import java.io.File;
import java.util.List;
import ya.d;
import ya.e;
import ya.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class DefaultLegacyConversationManager implements LegacyConversationManager {
    private static final String LEGACY_CONVERSATIONS_DIR = "apptentive/conversations";
    private final File conversationsStorageDir;
    private final Encryption encryption;

    public DefaultLegacyConversationManager(Context context) {
        this(context, SecurityManager.getEncryption(context, null, false));
    }

    private Encryption createPayloadEncryption(String str) {
        return EncryptionFactory.createEncryption(str, Constants.PAYLOAD_ENCRYPTION_KEY_TRANSFORMATION);
    }

    private LegacyConversation loadActiveConversationGuarded(LegacyConversationMetadata legacyConversationMetadata) throws ConversationLoadException {
        try {
            if (legacyConversationMetadata.hasItems()) {
                return loadConversationFromMetadata(legacyConversationMetadata);
            }
            return null;
        } catch (Exception e) {
            d.e(g.MIGRATION, "Exception while loading logged out conversation", e);
            throw new ConversationLoadException("Unable to load conversation", e);
        }
    }

    private LegacyConversation loadConversation(LegacyConversationMetadataItem legacyConversationMetadataItem) throws SerializerException, ConversationLoadException {
        String str;
        Encryption encryptionCreatePayloadEncryption = this.encryption;
        if (ConversationState.LOGGED_IN.equals(legacyConversationMetadataItem.getConversationState())) {
            String conversationEncryptionKey = legacyConversationMetadataItem.getConversationEncryptionKey();
            if (conversationEncryptionKey == null) {
                throw new ConversationLoadException("Missing conversation encryption key");
            }
            encryptionCreatePayloadEncryption = createPayloadEncryption(conversationEncryptionKey);
            str = conversationEncryptionKey;
        } else {
            str = null;
        }
        LegacyConversation legacyConversation = new LegacyConversation(legacyConversationMetadataItem.getDataFile(), legacyConversationMetadataItem.getMessagesFile(), encryptionCreatePayloadEncryption, str);
        legacyConversation.setState(legacyConversationMetadataItem.getConversationState());
        legacyConversation.setUserId(legacyConversationMetadataItem.getUserId());
        legacyConversation.setConversationToken(legacyConversationMetadataItem.getConversationToken());
        legacyConversation.loadConversationData();
        legacyConversation.checkInternalConsistency();
        legacyConversationMetadataItem.getDataFile().delete();
        legacyConversationMetadataItem.getMessagesFile().delete();
        return legacyConversation;
    }

    private LegacyConversation loadConversationFromMetadata(LegacyConversationMetadata legacyConversationMetadata) throws SerializerException, ConversationLoadException {
        LegacyConversationMetadataItem legacyConversationMetadataItemFindItem = legacyConversationMetadata.findItem(ConversationState.LOGGED_IN);
        if (legacyConversationMetadataItemFindItem != null) {
            d.h(g.MIGRATION, "Loading 'logged-in' conversation...");
            return loadConversation(legacyConversationMetadataItemFindItem);
        }
        LegacyConversationMetadataItem legacyConversationMetadataItemFindItem2 = legacyConversationMetadata.findItem(ConversationState.ANONYMOUS);
        if (legacyConversationMetadataItemFindItem2 != null) {
            d.h(g.MIGRATION, "Loading 'anonymous' conversation...");
            return loadConversation(legacyConversationMetadataItemFindItem2);
        }
        d.h(g.MIGRATION, "No active conversations to load: only 'logged-out' conversations available");
        return null;
    }

    private void printMetadata(LegacyConversationMetadata legacyConversationMetadata, String str) {
        List<LegacyConversationMetadataItem> items = legacyConversationMetadata.getItems();
        if (items.isEmpty()) {
            d.m(g.MIGRATION, "%s (%d item(s))", str, Integer.valueOf(items.size()));
            return;
        }
        int i = 1;
        Object[][] objArr = new Object[items.size() + 1][];
        objArr[0] = new Object[]{"state", "localId", "conversationId", "userId", "dataFile", "messagesFile", "conversationToken", "payloadEncryptionKey"};
        for (LegacyConversationMetadataItem legacyConversationMetadataItem : items) {
            objArr[i] = new Object[]{legacyConversationMetadataItem.getConversationState(), legacyConversationMetadataItem.getLocalConversationId(), legacyConversationMetadataItem.getConversationId(), legacyConversationMetadataItem.getUserId(), SensitiveDataUtils.hideIfSanitized(legacyConversationMetadataItem.getDataFile()), SensitiveDataUtils.hideIfSanitized(legacyConversationMetadataItem.getMessagesFile()), SensitiveDataUtils.hideIfSanitized(legacyConversationMetadataItem.getConversationToken()), SensitiveDataUtils.hideIfSanitized(legacyConversationMetadataItem.getConversationEncryptionKey())};
            i++;
        }
        d.m(g.MIGRATION, "%s (%d item(s))\n%s", str, Integer.valueOf(items.size()), StringUtils.table(objArr));
    }

    private LegacyConversationMetadata resolveMetadata() throws ConversationMetadataLoadException {
        try {
            File file = new File(this.conversationsStorageDir, Constants.CONVERSATION_METADATA_FILE);
            if (file.exists()) {
                d.m(g.MIGRATION, "Loading metadata file: %s", file);
                LegacyConversationMetadata legacyConversationMetadata = (LegacyConversationMetadata) ObjectSerialization.deserialize(file, LegacyConversationMetadata.class, this.encryption);
                file.delete();
                return legacyConversationMetadata;
            }
            File file2 = new File(this.conversationsStorageDir, Constants.CONVERSATION_METADATA_FILE_LEGACY_V1);
            if (!file2.exists()) {
                d.l(g.MIGRATION, "No metadata files");
                return new LegacyConversationMetadata();
            }
            d.m(g.MIGRATION, "Loading legacy v1 metadata file: %s", file2);
            LegacyConversationMetadata legacyConversationMetadata2 = (LegacyConversationMetadata) ObjectSerialization.deserialize(file2, LegacyConversationMetadata.class);
            file2.delete();
            return legacyConversationMetadata2;
        } catch (Exception e) {
            d.e(g.MIGRATION, "Exception while loading conversation metadata", e);
            throw new ConversationMetadataLoadException("Unable to load metadata", e);
        }
    }

    @Override // com.apptentive.android.sdk.conversation.LegacyConversationManager
    public ConversationData loadEncryptedLegacyConversationData(LegacyConversationMetadataItem legacyConversationMetadataItem) {
        try {
            LegacyConversation legacyConversationLoadConversation = loadConversation(legacyConversationMetadataItem);
            if (legacyConversationLoadConversation != null) {
                return legacyConversationLoadConversation.getConversationData();
            }
            return null;
        } catch (Exception e) {
            d.e(g.MIGRATION, "Exception while loading active conversation", e);
            return null;
        }
    }

    @Override // com.apptentive.android.sdk.conversation.LegacyConversationManager
    public ConversationData loadLegacyConversationData(LegacyConversationMetadata legacyConversationMetadata) {
        try {
            LegacyConversation legacyConversationLoadActiveConversationGuarded = loadActiveConversationGuarded(legacyConversationMetadata);
            if (legacyConversationLoadActiveConversationGuarded != null) {
                return legacyConversationLoadActiveConversationGuarded.getConversationData();
            }
            return null;
        } catch (Exception e) {
            d.e(g.MIGRATION, "Exception while loading active conversation", e);
            return null;
        }
    }

    @Override // com.apptentive.android.sdk.conversation.LegacyConversationManager
    public LegacyConversationMetadata loadLegacyConversationMetadata() {
        try {
            d.l(g.MIGRATION, "Resolving metadata...");
            LegacyConversationMetadata legacyConversationMetadataResolveMetadata = resolveMetadata();
            if (d.a(e.Verbose)) {
                printMetadata(legacyConversationMetadataResolveMetadata, "Loaded Metadata");
            }
            return legacyConversationMetadataResolveMetadata;
        } catch (Exception e) {
            d.e(g.MIGRATION, "Exception while loading conversation metadata", e);
            return new LegacyConversationMetadata();
        }
    }

    public DefaultLegacyConversationManager(Context context, Encryption encryption) {
        if (context == null) {
            throw new IllegalArgumentException("Context is null");
        }
        if (encryption == null) {
            throw new IllegalArgumentException("Encryption is null");
        }
        this.encryption = encryption;
        this.conversationsStorageDir = Util.getInternalDir(context, LEGACY_CONVERSATIONS_DIR);
    }
}
