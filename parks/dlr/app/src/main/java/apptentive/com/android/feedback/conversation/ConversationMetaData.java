package apptentive.com.android.feedback.conversation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "", "state", "Lapptentive/com/android/feedback/conversation/ConversationState;", "path", "", "(Lapptentive/com/android/feedback/conversation/ConversationState;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "getState", "()Lapptentive/com/android/feedback/conversation/ConversationState;", "setState", "(Lapptentive/com/android/feedback/conversation/ConversationState;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConversationMetaData {

    @NotNull
    private String path;

    @NotNull
    private ConversationState state;

    public ConversationMetaData(@NotNull ConversationState conversationState, @NotNull String str) {
        Intrinsics.checkNotNullParameter(conversationState, "state");
        Intrinsics.checkNotNullParameter(str, "path");
        this.state = conversationState;
        this.path = str;
    }

    public static /* synthetic */ ConversationMetaData copy$default(ConversationMetaData conversationMetaData, ConversationState conversationState, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            conversationState = conversationMetaData.state;
        }
        if ((i & 2) != 0) {
            str = conversationMetaData.path;
        }
        return conversationMetaData.copy(conversationState, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConversationState getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final ConversationMetaData copy(@NotNull ConversationState state, @NotNull String path) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(path, "path");
        return new ConversationMetaData(state, path);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationMetaData)) {
            return false;
        }
        ConversationMetaData conversationMetaData = (ConversationMetaData) other;
        return Intrinsics.areEqual(this.state, conversationMetaData.state) && Intrinsics.areEqual(this.path, conversationMetaData.path);
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final ConversationState getState() {
        return this.state;
    }

    public int hashCode() {
        return (this.state.hashCode() * 31) + this.path.hashCode();
    }

    public final void setPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setState(@NotNull ConversationState conversationState) {
        Intrinsics.checkNotNullParameter(conversationState, "<set-?>");
        this.state = conversationState;
    }

    @NotNull
    public String toString() {
        return "ConversationMetaData(state=" + this.state + ", path=" + this.path + ')';
    }
}
