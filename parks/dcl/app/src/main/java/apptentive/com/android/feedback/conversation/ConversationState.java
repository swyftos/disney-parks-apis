package apptentive.com.android.feedback.conversation;

import apptentive.com.android.feedback.model.SensitiveDataKey;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import apptentive.com.android.serialization.json.JsonConverter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ConversationMetaData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState;", "", "()V", "Anonymous", "AnonymousPending", SDKEvent.LoggedIn.name, "LoggedOut", "Null", "Undefined", "Lapptentive/com/android/feedback/conversation/ConversationState$Anonymous;", "Lapptentive/com/android/feedback/conversation/ConversationState$AnonymousPending;", "Lapptentive/com/android/feedback/conversation/ConversationState$LoggedIn;", "Lapptentive/com/android/feedback/conversation/ConversationState$LoggedOut;", "Lapptentive/com/android/feedback/conversation/ConversationState$Null;", "Lapptentive/com/android/feedback/conversation/ConversationState$Undefined;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ConversationState {
    public /* synthetic */ ConversationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConversationState() {
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$Undefined;", "Lapptentive/com/android/feedback/conversation/ConversationState;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Undefined extends ConversationState {
        public static final Undefined INSTANCE = new Undefined();

        private Undefined() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$AnonymousPending;", "Lapptentive/com/android/feedback/conversation/ConversationState;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousPending extends ConversationState {
        public static final AnonymousPending INSTANCE = new AnonymousPending();

        private AnonymousPending() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$Anonymous;", "Lapptentive/com/android/feedback/conversation/ConversationState;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Anonymous extends ConversationState {
        public static final Anonymous INSTANCE = new Anonymous();

        private Anonymous() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$Null;", "Lapptentive/com/android/feedback/conversation/ConversationState;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Null extends ConversationState {
        public static final Null INSTANCE = new Null();

        private Null() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$LoggedIn;", "Lapptentive/com/android/feedback/conversation/ConversationState;", Message.Subject.ELEMENT, "", "encryptionWrapperBytes", "", "(Ljava/lang/String;[B)V", "getEncryptionWrapperBytes", "()[B", "getSubject", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class LoggedIn extends ConversationState {

        @SensitiveDataKey
        private final byte[] encryptionWrapperBytes;

        @SensitiveDataKey
        private final String subject;

        public static /* synthetic */ LoggedIn copy$default(LoggedIn loggedIn, String str, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loggedIn.subject;
            }
            if ((i & 2) != 0) {
                bArr = loggedIn.encryptionWrapperBytes;
            }
            return loggedIn.copy(str, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubject() {
            return this.subject;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getEncryptionWrapperBytes() {
            return this.encryptionWrapperBytes;
        }

        public final LoggedIn copy(String subject, byte[] encryptionWrapperBytes) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(encryptionWrapperBytes, "encryptionWrapperBytes");
            return new LoggedIn(subject, encryptionWrapperBytes);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoggedIn(String subject, byte[] encryptionWrapperBytes) {
            super(null);
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(encryptionWrapperBytes, "encryptionWrapperBytes");
            this.subject = subject;
            this.encryptionWrapperBytes = encryptionWrapperBytes;
        }

        public final byte[] getEncryptionWrapperBytes() {
            return this.encryptionWrapperBytes;
        }

        public final String getSubject() {
            return this.subject;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(LoggedIn.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationState.LoggedIn");
            LoggedIn loggedIn = (LoggedIn) other;
            return Intrinsics.areEqual(this.subject, loggedIn.subject) && Arrays.equals(this.encryptionWrapperBytes, loggedIn.encryptionWrapperBytes);
        }

        public int hashCode() {
            return (this.subject.hashCode() * 31) + Arrays.hashCode(this.encryptionWrapperBytes);
        }

        public String toString() {
            return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(LoggedIn.class, JsonConverter.INSTANCE.toJsonObject(this));
        }
    }

    /* JADX INFO: compiled from: ConversationMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationState$LoggedOut;", "Lapptentive/com/android/feedback/conversation/ConversationState;", "id", "", Message.Subject.ELEMENT, "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSubject", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class LoggedOut extends ConversationState {
        private final String id;

        @SensitiveDataKey
        private final String subject;

        public static /* synthetic */ LoggedOut copy$default(LoggedOut loggedOut, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loggedOut.id;
            }
            if ((i & 2) != 0) {
                str2 = loggedOut.subject;
            }
            return loggedOut.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubject() {
            return this.subject;
        }

        public final LoggedOut copy(String id, String subject) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(subject, "subject");
            return new LoggedOut(id, subject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoggedOut)) {
                return false;
            }
            LoggedOut loggedOut = (LoggedOut) other;
            return Intrinsics.areEqual(this.id, loggedOut.id) && Intrinsics.areEqual(this.subject, loggedOut.subject);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.subject.hashCode();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoggedOut(String id, String subject) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(subject, "subject");
            this.id = id;
            this.subject = subject;
        }

        public final String getId() {
            return this.id;
        }

        public final String getSubject() {
            return this.subject;
        }

        public String toString() {
            return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(LoggedOut.class, JsonConverter.INSTANCE.toJsonObject(this));
        }
    }
}
