package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.util.Factory;
import apptentive.com.android.util.UUIDUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultConversationRepository;", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationSerializer", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "appReleaseFactory", "Lapptentive/com/android/util/Factory;", "Lapptentive/com/android/feedback/model/AppRelease;", "personFactory", "Lapptentive/com/android/feedback/model/Person;", "deviceFactory", "Lapptentive/com/android/feedback/model/Device;", "sdkFactory", "Lapptentive/com/android/feedback/model/SDK;", "manifestFactory", "Lapptentive/com/android/feedback/model/EngagementManifest;", "engagementDataFactory", "Lapptentive/com/android/feedback/model/EngagementData;", "(Lapptentive/com/android/feedback/conversation/ConversationSerializer;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;)V", "createConversation", "Lapptentive/com/android/feedback/model/Conversation;", "conversationId", "", "conversationToken", "getCurrentAppRelease", "getCurrentDevice", "getCurrentSdk", "initializeRepositoryWithRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "loadConversation", "saveConversation", "", "conversation", "saveRoster", "conversationRoster", "updateConversationRoster", "updateEncryption", "encryption", "Lapptentive/com/android/encryption/Encryption;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultConversationRepository implements ConversationRepository {
    private final Factory<AppRelease> appReleaseFactory;
    private final ConversationSerializer conversationSerializer;
    private final Factory<Device> deviceFactory;
    private final Factory<EngagementData> engagementDataFactory;
    private final Factory<EngagementManifest> manifestFactory;
    private final Factory<Person> personFactory;
    private final Factory<SDK> sdkFactory;

    public DefaultConversationRepository(ConversationSerializer conversationSerializer, Factory<AppRelease> factory, Factory<Person> factory2, Factory<Device> factory3, Factory<SDK> factory4, Factory<EngagementManifest> factory5, Factory<EngagementData> factory6) {
        Intrinsics.checkNotNullParameter(conversationSerializer, "conversationSerializer");
        Intrinsics.checkNotNullParameter(factory, "appReleaseFactory");
        Intrinsics.checkNotNullParameter(factory2, "personFactory");
        Intrinsics.checkNotNullParameter(factory3, "deviceFactory");
        Intrinsics.checkNotNullParameter(factory4, "sdkFactory");
        Intrinsics.checkNotNullParameter(factory5, "manifestFactory");
        Intrinsics.checkNotNullParameter(factory6, "engagementDataFactory");
        this.conversationSerializer = conversationSerializer;
        this.appReleaseFactory = factory;
        this.personFactory = factory2;
        this.deviceFactory = factory3;
        this.sdkFactory = factory4;
        this.manifestFactory = factory5;
        this.engagementDataFactory = factory6;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public Conversation createConversation(String conversationId, String conversationToken) {
        String strGenerateUUID = UUIDUtils.generateUUID();
        Person personCreate = this.personFactory.create();
        Device deviceCreate = this.deviceFactory.create();
        AppRelease appReleaseCreate = this.appReleaseFactory.create();
        return new Conversation(strGenerateUUID, conversationToken, conversationId, deviceCreate, personCreate, this.sdkFactory.create(), appReleaseCreate, null, null, this.engagementDataFactory.create(), this.manifestFactory.create(), 384, null);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void saveConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.conversationSerializer.saveConversation(conversation);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public Conversation loadConversation() {
        return this.conversationSerializer.loadConversation();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public ConversationRoster initializeRepositoryWithRoster() {
        return this.conversationSerializer.initializeSerializer();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public AppRelease getCurrentAppRelease() {
        return this.appReleaseFactory.create();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public SDK getCurrentSdk() {
        return this.sdkFactory.create();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public Device getCurrentDevice() {
        return this.deviceFactory.create();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void updateEncryption(Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.conversationSerializer.setEncryption(encryption);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void updateConversationRoster(ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationSerializer.setRoster(conversationRoster);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void saveRoster(ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationSerializer.saveRoster(conversationRoster);
    }
}
