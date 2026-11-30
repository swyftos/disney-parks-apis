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
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;

/* JADX INFO: compiled from: ConversationRepository.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultConversationRepository;", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationSerializer", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "appReleaseFactory", "Lapptentive/com/android/util/Factory;", "Lapptentive/com/android/feedback/model/AppRelease;", "personFactory", "Lapptentive/com/android/feedback/model/Person;", "deviceFactory", "Lapptentive/com/android/feedback/model/Device;", "sdkFactory", "Lapptentive/com/android/feedback/model/SDK;", "manifestFactory", "Lapptentive/com/android/feedback/model/EngagementManifest;", "engagementDataFactory", "Lapptentive/com/android/feedback/model/EngagementData;", "(Lapptentive/com/android/feedback/conversation/ConversationSerializer;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;Lapptentive/com/android/util/Factory;)V", "createConversation", "Lapptentive/com/android/feedback/model/Conversation;", "conversationId", "", "conversationToken", "getCurrentAppRelease", "getCurrentDevice", "getCurrentSdk", "initializeRepositoryWithRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "loadConversation", "saveConversation", "", "conversation", "saveRoster", "conversationRoster", "updateConversationRoster", "updateEncryption", ExplicitMessageEncryptionElement.ELEMENT, "Lapptentive/com/android/encryption/Encryption;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultConversationRepository implements ConversationRepository {
    private final Factory<AppRelease> appReleaseFactory;
    private final ConversationSerializer conversationSerializer;
    private final Factory<Device> deviceFactory;
    private final Factory<EngagementData> engagementDataFactory;
    private final Factory<EngagementManifest> manifestFactory;
    private final Factory<Person> personFactory;
    private final Factory<SDK> sdkFactory;

    public DefaultConversationRepository(ConversationSerializer conversationSerializer, Factory<AppRelease> appReleaseFactory, Factory<Person> personFactory, Factory<Device> deviceFactory, Factory<SDK> sdkFactory, Factory<EngagementManifest> manifestFactory, Factory<EngagementData> engagementDataFactory) {
        Intrinsics.checkNotNullParameter(conversationSerializer, "conversationSerializer");
        Intrinsics.checkNotNullParameter(appReleaseFactory, "appReleaseFactory");
        Intrinsics.checkNotNullParameter(personFactory, "personFactory");
        Intrinsics.checkNotNullParameter(deviceFactory, "deviceFactory");
        Intrinsics.checkNotNullParameter(sdkFactory, "sdkFactory");
        Intrinsics.checkNotNullParameter(manifestFactory, "manifestFactory");
        Intrinsics.checkNotNullParameter(engagementDataFactory, "engagementDataFactory");
        this.conversationSerializer = conversationSerializer;
        this.appReleaseFactory = appReleaseFactory;
        this.personFactory = personFactory;
        this.deviceFactory = deviceFactory;
        this.sdkFactory = sdkFactory;
        this.manifestFactory = manifestFactory;
        this.engagementDataFactory = engagementDataFactory;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public Conversation createConversation(String conversationId, String conversationToken) {
        String strGenerateUUID = UUIDUtils.generateUUID();
        Person personCreate = this.personFactory.create();
        Device deviceCreate = this.deviceFactory.create();
        AppRelease appReleaseCreate = this.appReleaseFactory.create();
        return new Conversation(strGenerateUUID, conversationToken, conversationId, deviceCreate, personCreate, this.sdkFactory.create(), appReleaseCreate, null, null, this.engagementDataFactory.create(), this.manifestFactory.create(), 384, null);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void saveConversation(Conversation conversation) throws ConversationSerializationException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.conversationSerializer.saveConversation(conversation);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public Conversation loadConversation() throws ConversationSerializationException {
        return this.conversationSerializer.loadConversation();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public ConversationRoster initializeRepositoryWithRoster() throws ConversationSerializationException {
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
