package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import fb.a;
import fb.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001fH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001fH\u0016¢\u0006\u0004\b/\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00101R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00101R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00101R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00101¨\u00062"}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultConversationRepository;", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "conversationSerializer", "Lfb/a;", "Lapptentive/com/android/feedback/model/AppRelease;", "appReleaseFactory", "Lapptentive/com/android/feedback/model/Person;", "personFactory", "Lapptentive/com/android/feedback/model/Device;", "deviceFactory", "Lapptentive/com/android/feedback/model/SDK;", "sdkFactory", "Lapptentive/com/android/feedback/model/EngagementManifest;", "manifestFactory", "Lapptentive/com/android/feedback/model/EngagementData;", "engagementDataFactory", "<init>", "(Lapptentive/com/android/feedback/conversation/ConversationSerializer;Lfb/a;Lfb/a;Lfb/a;Lfb/a;Lfb/a;Lfb/a;)V", "", "conversationId", "conversationToken", "Lapptentive/com/android/feedback/model/Conversation;", "createConversation", "(Ljava/lang/String;Ljava/lang/String;)Lapptentive/com/android/feedback/model/Conversation;", "conversation", "", "saveConversation", "(Lapptentive/com/android/feedback/model/Conversation;)V", "loadConversation", "()Lapptentive/com/android/feedback/model/Conversation;", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "initializeRepositoryWithRoster", "()Lapptentive/com/android/feedback/conversation/ConversationRoster;", "getCurrentAppRelease", "()Lapptentive/com/android/feedback/model/AppRelease;", "getCurrentSdk", "()Lapptentive/com/android/feedback/model/SDK;", "getCurrentDevice", "()Lapptentive/com/android/feedback/model/Device;", "Lapptentive/com/android/encryption/Encryption;", "encryption", "updateEncryption", "(Lapptentive/com/android/encryption/Encryption;)V", "conversationRoster", "updateConversationRoster", "(Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "saveRoster", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "Lfb/a;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultConversationRepository implements ConversationRepository {

    @NotNull
    private final a<AppRelease> appReleaseFactory;

    @NotNull
    private final ConversationSerializer conversationSerializer;

    @NotNull
    private final a<Device> deviceFactory;

    @NotNull
    private final a<EngagementData> engagementDataFactory;

    @NotNull
    private final a<EngagementManifest> manifestFactory;

    @NotNull
    private final a<Person> personFactory;

    @NotNull
    private final a<SDK> sdkFactory;

    public DefaultConversationRepository(@NotNull ConversationSerializer conversationSerializer, @NotNull a<AppRelease> aVar, @NotNull a<Person> aVar2, @NotNull a<Device> aVar3, @NotNull a<SDK> aVar4, @NotNull a<EngagementManifest> aVar5, @NotNull a<EngagementData> aVar6) {
        Intrinsics.checkNotNullParameter(conversationSerializer, "conversationSerializer");
        Intrinsics.checkNotNullParameter(aVar, "appReleaseFactory");
        Intrinsics.checkNotNullParameter(aVar2, "personFactory");
        Intrinsics.checkNotNullParameter(aVar3, "deviceFactory");
        Intrinsics.checkNotNullParameter(aVar4, "sdkFactory");
        Intrinsics.checkNotNullParameter(aVar5, "manifestFactory");
        Intrinsics.checkNotNullParameter(aVar6, "engagementDataFactory");
        this.conversationSerializer = conversationSerializer;
        this.appReleaseFactory = aVar;
        this.personFactory = aVar2;
        this.deviceFactory = aVar3;
        this.sdkFactory = aVar4;
        this.manifestFactory = aVar5;
        this.engagementDataFactory = aVar6;
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @NotNull
    public Conversation createConversation(@Nullable String conversationId, @Nullable String conversationToken) {
        String strA = n.a();
        Person personCreate = this.personFactory.create();
        Device deviceCreate = this.deviceFactory.create();
        AppRelease appReleaseCreate = this.appReleaseFactory.create();
        return new Conversation(strA, conversationToken, conversationId, deviceCreate, personCreate, this.sdkFactory.create(), appReleaseCreate, null, null, this.engagementDataFactory.create(), this.manifestFactory.create(), 384, null);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @NotNull
    public AppRelease getCurrentAppRelease() {
        return this.appReleaseFactory.create();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @NotNull
    public Device getCurrentDevice() {
        return this.deviceFactory.create();
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @NotNull
    public SDK getCurrentSdk() {
        return this.sdkFactory.create();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @NotNull
    public ConversationRoster initializeRepositoryWithRoster() {
        return this.conversationSerializer.initializeSerializer();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    @Nullable
    public Conversation loadConversation() {
        return this.conversationSerializer.loadConversation();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void saveConversation(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.conversationSerializer.saveConversation(conversation);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void saveRoster(@NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationSerializer.saveRoster(conversationRoster);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void updateConversationRoster(@NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationSerializer.setRoster(conversationRoster);
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationRepository
    public void updateEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.conversationSerializer.setEncryption(encryption);
    }
}
