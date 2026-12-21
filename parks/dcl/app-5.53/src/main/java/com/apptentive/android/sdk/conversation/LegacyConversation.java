package com.apptentive.android.sdk.conversation;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTag;
import apptentive.com.android.util.LogTags;
import com.apptentive.android.sdk.Encryption;
import com.apptentive.android.sdk.storage.AppRelease;
import com.apptentive.android.sdk.storage.Device;
import com.apptentive.android.sdk.storage.EncryptedFileSerializer;
import com.apptentive.android.sdk.storage.Person;
import com.apptentive.android.sdk.storage.Sdk;
import com.apptentive.android.sdk.storage.SerializerException;
import com.apptentive.android.sdk.storage.VersionHistory;
import com.apptentive.android.sdk.util.StringUtils;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class LegacyConversation {
    private ConversationData conversationData;
    private final File conversationDataFile;
    private Encryption encryption;
    private String payloadEncryptionKey;
    private ConversationState state = ConversationState.UNDEFINED;
    private String userId;

    public LegacyConversation(File file, File file2, Encryption encryption, String str) {
        if (file == null) {
            throw new IllegalArgumentException("Data file is null");
        }
        if (file2 == null) {
            throw new IllegalArgumentException("Messages file is null");
        }
        if (encryption == null) {
            throw new IllegalArgumentException("Encryption is null");
        }
        this.conversationDataFile = file;
        this.encryption = encryption;
        this.payloadEncryptionKey = str;
        this.conversationData = new ConversationData();
    }

    void loadConversationData() throws SerializerException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        EncryptedFileSerializer encryptedFileSerializer = new EncryptedFileSerializer(this.conversationDataFile, this.encryption);
        LogTag logTag = LogTags.MIGRATION;
        Log.d(logTag, "Loading legacy conversation data...");
        this.conversationData = (ConversationData) encryptedFileSerializer.deserialize();
        Log.d(logTag, "Legacy conversation data loaded (took %d ms)", new Object[]{Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
    }

    public String getLocalIdentifier() {
        return getConversationData().getLocalIdentifier();
    }

    public ConversationState getState() {
        return this.state;
    }

    public void setState(ConversationState conversationState) {
        this.state = conversationState;
    }

    public String getConversationToken() {
        return getConversationData().getConversationToken();
    }

    public void setConversationToken(String str) {
        getConversationData().setConversationToken(str);
    }

    public String getConversationId() {
        return getConversationData().getConversationId();
    }

    public void setConversationId(String str) {
        getConversationData().setConversationId(str);
    }

    public Device getDevice() {
        return getConversationData().getDevice();
    }

    public void setDevice(Device device) {
        getConversationData().setDevice(device);
    }

    public Person getPerson() {
        return getConversationData().getPerson();
    }

    public void setPerson(Person person) {
        getConversationData().setPerson(person);
    }

    public Sdk getSdk() {
        return getConversationData().getSdk();
    }

    public void setSdk(Sdk sdk) {
        getConversationData().setSdk(sdk);
    }

    public AppRelease getAppRelease() {
        return getConversationData().getAppRelease();
    }

    public void setAppRelease(AppRelease appRelease) {
        getConversationData().setAppRelease(appRelease);
    }

    public VersionHistory getVersionHistory() {
        return getConversationData().getVersionHistory();
    }

    public String getTargets() {
        return getConversationData().getTargets();
    }

    public String getInteractions() {
        return getConversationData().getInteractions();
    }

    public void setInteractions(String str) {
        getConversationData().setInteractions(str);
    }

    public synchronized ConversationData getConversationData() {
        return this.conversationData;
    }

    public void setEncryption(Encryption encryption) {
        if (encryption == null) {
            throw new IllegalArgumentException("Encryption is null");
        }
        this.encryption = encryption;
    }

    public Encryption getEncryption() {
        return this.encryption;
    }

    public String getUserId() {
        return this.userId;
    }

    void setUserId(String str) {
        this.userId = str;
    }

    void checkInternalConsistency() throws IllegalStateException {
        if (this.encryption == null) {
            throw new IllegalStateException("Missing encryption");
        }
        int i = AnonymousClass1.$SwitchMap$com$apptentive$android$sdk$conversation$ConversationState[this.state.ordinal()];
        if (i == 1) {
            if (StringUtils.isNullOrEmpty(this.userId)) {
                throw new IllegalStateException("Missing user id");
            }
            if (StringUtils.isNullOrEmpty(this.payloadEncryptionKey)) {
                throw new IllegalStateException("Missing payload encryption key");
            }
            return;
        }
        if (i != 2) {
            return;
        }
        throw new IllegalStateException("Invalid conversation state: " + this.state);
    }

    /* JADX INFO: renamed from: com.apptentive.android.sdk.conversation.LegacyConversation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apptentive$android$sdk$conversation$ConversationState;

        static {
            int[] iArr = new int[ConversationState.values().length];
            $SwitchMap$com$apptentive$android$sdk$conversation$ConversationState = iArr;
            try {
                iArr[ConversationState.LOGGED_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apptentive$android$sdk$conversation$ConversationState[ConversationState.LOGGED_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
