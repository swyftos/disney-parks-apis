package apptentive.com.android.feedback.conversation;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationRoster;", "", "activeConversation", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "loggedOut", "", "(Lapptentive/com/android/feedback/conversation/ConversationMetaData;Ljava/util/List;)V", "getActiveConversation", "()Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "setActiveConversation", "(Lapptentive/com/android/feedback/conversation/ConversationMetaData;)V", "getLoggedOut", "()Ljava/util/List;", "setLoggedOut", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConversationRoster {

    @Nullable
    private ConversationMetaData activeConversation;

    @NotNull
    private List<ConversationMetaData> loggedOut;

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationRoster() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConversationRoster copy$default(ConversationRoster conversationRoster, ConversationMetaData conversationMetaData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            conversationMetaData = conversationRoster.activeConversation;
        }
        if ((i & 2) != 0) {
            list = conversationRoster.loggedOut;
        }
        return conversationRoster.copy(conversationMetaData, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConversationMetaData getActiveConversation() {
        return this.activeConversation;
    }

    @NotNull
    public final List<ConversationMetaData> component2() {
        return this.loggedOut;
    }

    @NotNull
    public final ConversationRoster copy(@Nullable ConversationMetaData activeConversation, @NotNull List<ConversationMetaData> loggedOut) {
        Intrinsics.checkNotNullParameter(loggedOut, "loggedOut");
        return new ConversationRoster(activeConversation, loggedOut);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationRoster)) {
            return false;
        }
        ConversationRoster conversationRoster = (ConversationRoster) other;
        return Intrinsics.areEqual(this.activeConversation, conversationRoster.activeConversation) && Intrinsics.areEqual(this.loggedOut, conversationRoster.loggedOut);
    }

    @Nullable
    public final ConversationMetaData getActiveConversation() {
        return this.activeConversation;
    }

    @NotNull
    public final List<ConversationMetaData> getLoggedOut() {
        return this.loggedOut;
    }

    public int hashCode() {
        ConversationMetaData conversationMetaData = this.activeConversation;
        return ((conversationMetaData == null ? 0 : conversationMetaData.hashCode()) * 31) + this.loggedOut.hashCode();
    }

    public final void setActiveConversation(@Nullable ConversationMetaData conversationMetaData) {
        this.activeConversation = conversationMetaData;
    }

    public final void setLoggedOut(@NotNull List<ConversationMetaData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.loggedOut = list;
    }

    @NotNull
    public String toString() {
        return "ConversationRoster(activeConversation=" + this.activeConversation + ", loggedOut=" + this.loggedOut + ')';
    }

    public ConversationRoster(@Nullable ConversationMetaData conversationMetaData, @NotNull List<ConversationMetaData> list) {
        Intrinsics.checkNotNullParameter(list, "loggedOut");
        this.activeConversation = conversationMetaData;
        this.loggedOut = list;
    }

    public /* synthetic */ ConversationRoster(ConversationMetaData conversationMetaData, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : conversationMetaData, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
