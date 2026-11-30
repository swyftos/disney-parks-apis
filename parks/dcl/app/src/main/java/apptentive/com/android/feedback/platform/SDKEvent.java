package apptentive.com.android.feedback.platform;

import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;

/* JADX INFO: compiled from: DefaultStateMachine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u000b\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent;", "", "()V", "name", "", "getName", "()Ljava/lang/String;", "ClientStarted", "ConversationAnonymous", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, FoundLegacyConversation.name, "LoadingConversation", LoggedIn.name, Logout.name, "PendingToken", "RegisterSDK", "SDKLaunchedAsLoggedIn", "SDKLaunchedAsLoggedOut", "Lapptentive/com/android/feedback/platform/SDKEvent$ClientStarted;", "Lapptentive/com/android/feedback/platform/SDKEvent$ConversationAnonymous;", "Lapptentive/com/android/feedback/platform/SDKEvent$Error;", "Lapptentive/com/android/feedback/platform/SDKEvent$FoundLegacyConversation;", "Lapptentive/com/android/feedback/platform/SDKEvent$LoadingConversation;", "Lapptentive/com/android/feedback/platform/SDKEvent$LoggedIn;", "Lapptentive/com/android/feedback/platform/SDKEvent$Logout;", "Lapptentive/com/android/feedback/platform/SDKEvent$PendingToken;", "Lapptentive/com/android/feedback/platform/SDKEvent$RegisterSDK;", "Lapptentive/com/android/feedback/platform/SDKEvent$SDKLaunchedAsLoggedIn;", "Lapptentive/com/android/feedback/platform/SDKEvent$SDKLaunchedAsLoggedOut;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SDKEvent {
    private final String name;

    public /* synthetic */ SDKEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SDKEvent() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        this.name = simpleName == null ? "" : simpleName;
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$RegisterSDK;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RegisterSDK extends SDKEvent {
        public static final RegisterSDK INSTANCE = new RegisterSDK();

        private RegisterSDK() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$ClientStarted;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ClientStarted extends SDKEvent {
        public static final ClientStarted INSTANCE = new ClientStarted();

        private ClientStarted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$LoadingConversation;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LoadingConversation extends SDKEvent {
        public static final LoadingConversation INSTANCE = new LoadingConversation();

        private LoadingConversation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$FoundLegacyConversation;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "roster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "(Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "getRoster", "()Lapptentive/com/android/feedback/conversation/ConversationRoster;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class FoundLegacyConversation extends SDKEvent {
        public static final String name = "FoundLegacyConversation";
        private final ConversationRoster roster;

        public static /* synthetic */ FoundLegacyConversation copy$default(FoundLegacyConversation foundLegacyConversation, ConversationRoster conversationRoster, int i, Object obj) {
            if ((i & 1) != 0) {
                conversationRoster = foundLegacyConversation.roster;
            }
            return foundLegacyConversation.copy(conversationRoster);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConversationRoster getRoster() {
            return this.roster;
        }

        public final FoundLegacyConversation copy(ConversationRoster roster) {
            Intrinsics.checkNotNullParameter(roster, "roster");
            return new FoundLegacyConversation(roster);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FoundLegacyConversation) && Intrinsics.areEqual(this.roster, ((FoundLegacyConversation) other).roster);
        }

        public int hashCode() {
            return this.roster.hashCode();
        }

        public String toString() {
            return "FoundLegacyConversation(roster=" + this.roster + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FoundLegacyConversation(ConversationRoster roster) {
            super(null);
            Intrinsics.checkNotNullParameter(roster, "roster");
            this.roster = roster;
        }

        public final ConversationRoster getRoster() {
            return this.roster;
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$PendingToken;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PendingToken extends SDKEvent {
        public static final PendingToken INSTANCE = new PendingToken();

        private PendingToken() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$ConversationAnonymous;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ConversationAnonymous extends SDKEvent {
        public static final ConversationAnonymous INSTANCE = new ConversationAnonymous();

        private ConversationAnonymous() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$Logout;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "conversationId", "", "(Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Logout extends SDKEvent {
        public static final String name = "Logout";
        private final String conversationId;

        public static /* synthetic */ Logout copy$default(Logout logout, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = logout.conversationId;
            }
            return logout.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        public final Logout copy(String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            return new Logout(conversationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Logout) && Intrinsics.areEqual(this.conversationId, ((Logout) other).conversationId);
        }

        public int hashCode() {
            return this.conversationId.hashCode();
        }

        public String toString() {
            return "Logout(conversationId=" + this.conversationId + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Logout(String conversationId) {
            super(null);
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.conversationId = conversationId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$SDKLaunchedAsLoggedOut;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SDKLaunchedAsLoggedOut extends SDKEvent {
        public static final SDKLaunchedAsLoggedOut INSTANCE = new SDKLaunchedAsLoggedOut();

        private SDKLaunchedAsLoggedOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$SDKLaunchedAsLoggedIn;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SDKLaunchedAsLoggedIn extends SDKEvent {
        public static final SDKLaunchedAsLoggedIn INSTANCE = new SDKLaunchedAsLoggedIn();

        private SDKLaunchedAsLoggedIn() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$LoggedIn;", "Lapptentive/com/android/feedback/platform/SDKEvent;", Message.Subject.ELEMENT, "", ExplicitMessageEncryptionElement.ELEMENT, "Lapptentive/com/android/encryption/EncryptionKey;", "wrapperEncryption", "", "migratingFromLegacy", "", "(Ljava/lang/String;Lapptentive/com/android/encryption/EncryptionKey;[BZ)V", "getEncryption", "()Lapptentive/com/android/encryption/EncryptionKey;", "getMigratingFromLegacy", "()Z", "getSubject", "()Ljava/lang/String;", "getWrapperEncryption", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class LoggedIn extends SDKEvent {
        public static final String name = "LoggedIn";
        private final EncryptionKey encryption;
        private final boolean migratingFromLegacy;
        private final String subject;
        private final byte[] wrapperEncryption;

        public static /* synthetic */ LoggedIn copy$default(LoggedIn loggedIn, String str, EncryptionKey encryptionKey, byte[] bArr, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loggedIn.subject;
            }
            if ((i & 2) != 0) {
                encryptionKey = loggedIn.encryption;
            }
            if ((i & 4) != 0) {
                bArr = loggedIn.wrapperEncryption;
            }
            if ((i & 8) != 0) {
                z = loggedIn.migratingFromLegacy;
            }
            return loggedIn.copy(str, encryptionKey, bArr, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubject() {
            return this.subject;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EncryptionKey getEncryption() {
            return this.encryption;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getWrapperEncryption() {
            return this.wrapperEncryption;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getMigratingFromLegacy() {
            return this.migratingFromLegacy;
        }

        public final LoggedIn copy(String subject, EncryptionKey encryption, byte[] wrapperEncryption, boolean migratingFromLegacy) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(encryption, "encryption");
            Intrinsics.checkNotNullParameter(wrapperEncryption, "wrapperEncryption");
            return new LoggedIn(subject, encryption, wrapperEncryption, migratingFromLegacy);
        }

        public String toString() {
            return "LoggedIn(subject=" + this.subject + ", encryption=" + this.encryption + ", wrapperEncryption=" + Arrays.toString(this.wrapperEncryption) + ", migratingFromLegacy=" + this.migratingFromLegacy + ')';
        }

        public /* synthetic */ LoggedIn(String str, EncryptionKey encryptionKey, byte[] bArr, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, encryptionKey, bArr, (i & 8) != 0 ? false : z);
        }

        public final String getSubject() {
            return this.subject;
        }

        public final EncryptionKey getEncryption() {
            return this.encryption;
        }

        public final byte[] getWrapperEncryption() {
            return this.wrapperEncryption;
        }

        public final boolean getMigratingFromLegacy() {
            return this.migratingFromLegacy;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoggedIn(String subject, EncryptionKey encryption, byte[] wrapperEncryption, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(encryption, "encryption");
            Intrinsics.checkNotNullParameter(wrapperEncryption, "wrapperEncryption");
            this.subject = subject;
            this.encryption = encryption;
            this.wrapperEncryption = wrapperEncryption;
            this.migratingFromLegacy = z;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(LoggedIn.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.feedback.platform.SDKEvent.LoggedIn");
            LoggedIn loggedIn = (LoggedIn) other;
            return Intrinsics.areEqual(this.subject, loggedIn.subject) && Intrinsics.areEqual(this.encryption, loggedIn.encryption) && Arrays.equals(this.wrapperEncryption, loggedIn.wrapperEncryption) && this.migratingFromLegacy == loggedIn.migratingFromLegacy;
        }

        public int hashCode() {
            return (((((this.subject.hashCode() * 31) + this.encryption.hashCode()) * 31) + Arrays.hashCode(this.wrapperEncryption)) * 31) + Boolean.hashCode(this.migratingFromLegacy);
        }
    }

    /* JADX INFO: compiled from: DefaultStateMachine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/platform/SDKEvent$Error;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Error extends SDKEvent {
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    public final String getName() {
        return this.name;
    }
}
