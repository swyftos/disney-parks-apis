package com.apptentive.android.sdk.conversation;

/* JADX INFO: loaded from: classes24.dex */
public interface LegacyConversationManager {
    ConversationData loadEncryptedLegacyConversationData(LegacyConversationMetadataItem legacyConversationMetadataItem);

    ConversationData loadLegacyConversationData(LegacyConversationMetadata legacyConversationMetadata);

    LegacyConversationMetadata loadLegacyConversationMetadata();
}
