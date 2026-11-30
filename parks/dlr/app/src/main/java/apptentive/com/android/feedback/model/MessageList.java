package apptentive.com.android.feedback.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ8\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/model/MessageList;", "", "messages", "", "Lapptentive/com/android/feedback/model/Message;", "endsWith", "", "hasMore", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "getEndsWith", "()Ljava/lang/String;", "getHasMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMessages", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lapptentive/com/android/feedback/model/MessageList;", "equals", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessageList {

    @Nullable
    private final String endsWith;

    @Nullable
    private final Boolean hasMore;

    @Nullable
    private final List<Message> messages;

    public MessageList(@Nullable List<Message> list, @Nullable String str, @Nullable Boolean bool) {
        this.messages = list;
        this.endsWith = str;
        this.hasMore = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageList copy$default(MessageList messageList, List list, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            list = messageList.messages;
        }
        if ((i & 2) != 0) {
            str = messageList.endsWith;
        }
        if ((i & 4) != 0) {
            bool = messageList.hasMore;
        }
        return messageList.copy(list, str, bool);
    }

    @Nullable
    public final List<Message> component1() {
        return this.messages;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndsWith() {
        return this.endsWith;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final MessageList copy(@Nullable List<Message> messages, @Nullable String endsWith, @Nullable Boolean hasMore) {
        return new MessageList(messages, endsWith, hasMore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageList)) {
            return false;
        }
        MessageList messageList = (MessageList) other;
        return Intrinsics.areEqual(this.messages, messageList.messages) && Intrinsics.areEqual(this.endsWith, messageList.endsWith) && Intrinsics.areEqual(this.hasMore, messageList.hasMore);
    }

    @Nullable
    public final String getEndsWith() {
        return this.endsWith;
    }

    @Nullable
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final List<Message> getMessages() {
        return this.messages;
    }

    public int hashCode() {
        List<Message> list = this.messages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.endsWith;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasMore;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageList(messages=" + this.messages + ", endsWith=" + this.endsWith + ", hasMore=" + this.hasMore + ')';
    }
}
