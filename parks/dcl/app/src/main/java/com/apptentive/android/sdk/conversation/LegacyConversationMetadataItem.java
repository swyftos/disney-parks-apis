package com.apptentive.android.sdk.conversation;

import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import com.apptentive.android.sdk.serialization.SerializableObject;
import com.apptentive.android.sdk.util.Util;
import com.inmobile.MMEConstants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyConversationMetadataItem implements SerializableObject {
    private String conversationEncryptionKey;
    private String conversationId;
    private ConversationState conversationState;
    private String conversationToken;
    private final File dataFile;
    private final String localConversationId;
    private final File messagesFile;
    private String userId;

    public LegacyConversationMetadataItem(String str, String str2, File file, File file2) {
        this.conversationState = ConversationState.UNDEFINED;
        if (str == null) {
            throw new IllegalArgumentException("Local conversation id is null");
        }
        if (file == null) {
            throw new IllegalArgumentException("Data file is null");
        }
        if (file2 == null) {
            throw new IllegalArgumentException("Messages file is null");
        }
        this.localConversationId = str;
        this.conversationId = str2;
        this.dataFile = file;
        this.messagesFile = file2;
    }

    public LegacyConversationMetadataItem(DataInput dataInput) throws IOException {
        this.conversationState = ConversationState.UNDEFINED;
        this.localConversationId = dataInput.readUTF();
        this.conversationId = Util.readNullableUTF(dataInput);
        this.conversationToken = Util.readNullableUTF(dataInput);
        this.dataFile = new File(dataInput.readUTF());
        this.messagesFile = new File(dataInput.readUTF());
        this.conversationState = ConversationState.valueOf(dataInput.readByte());
        this.conversationEncryptionKey = Util.readNullableUTF(dataInput);
        this.userId = Util.readNullableUTF(dataInput);
    }

    public LegacyConversationMetadataItem(String str, String str2, File file, String str3, String str4) {
        this.conversationState = ConversationState.UNDEFINED;
        this.localConversationId = "";
        this.conversationId = str;
        this.conversationToken = str2;
        this.dataFile = file;
        this.messagesFile = new File(MMEConstants.INAUTHENTICATE_MESSAGES);
        this.conversationState = ConversationState.LOGGED_IN;
        this.conversationEncryptionKey = str3;
        this.userId = str4;
    }

    @Override // com.apptentive.android.sdk.serialization.SerializableObject
    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.localConversationId);
        Util.writeNullableUTF(dataOutput, this.conversationId);
        Util.writeNullableUTF(dataOutput, this.conversationToken);
        dataOutput.writeUTF(this.dataFile.getAbsolutePath());
        dataOutput.writeUTF(this.messagesFile.getAbsolutePath());
        dataOutput.writeByte(this.conversationState.ordinal());
        Util.writeNullableUTF(dataOutput, this.conversationEncryptionKey);
        Util.writeNullableUTF(dataOutput, this.userId);
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public String getLocalConversationId() {
        return this.localConversationId;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public ConversationState getConversationState() {
        return this.conversationState;
    }

    public String getConversationEncryptionKey() {
        return this.conversationEncryptionKey;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getConversationToken() {
        return this.conversationToken;
    }

    public void setConversationToken(String str) {
        this.conversationToken = str;
    }

    public File getDataFile() {
        return this.dataFile;
    }

    public File getMessagesFile() {
        return this.messagesFile;
    }

    public String toString() {
        return "ConversationMetadataItem{conversationState=" + this.conversationState + ", localConversationId='" + this.localConversationId + "', conversationId='" + this.conversationId + "', conversationToken='" + SensitiveDataUtils.hideIfSanitized(this.conversationToken) + "', dataFile=" + this.dataFile + ", messagesFile=" + this.messagesFile + ", conversationEncryptionKey='" + SensitiveDataUtils.hideIfSanitized(this.conversationEncryptionKey) + "', userId='" + this.userId + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
