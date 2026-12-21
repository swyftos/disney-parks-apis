package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lco/ujet/android/data/model/ChatHistory;", "", "", "Lco/ujet/android/data/model/ChatInteraction;", "chats", "Lco/ujet/android/data/model/Pagination;", "pagination", "<init>", "(Ljava/util/List;Lco/ujet/android/data/model/Pagination;)V", "Ljava/util/List;", "a", "()Ljava/util/List;", "setChats", "(Ljava/util/List;)V", "Lco/ujet/android/data/model/Pagination;", "b", "()Lco/ujet/android/data/model/Pagination;", "setPagination", "(Lco/ujet/android/data/model/Pagination;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ChatHistory {

    @SerializedName("chats")
    private List<ChatInteraction> chats;

    @SerializedName("pagination")
    private Pagination pagination;

    /* JADX WARN: Multi-variable type inference failed */
    @Keep
    public ChatHistory() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getChats() {
        return this.chats;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatHistory)) {
            return false;
        }
        ChatHistory chatHistory = (ChatHistory) obj;
        return Intrinsics.areEqual(this.chats, chatHistory.chats) && Intrinsics.areEqual(this.pagination, chatHistory.pagination);
    }

    public final int hashCode() {
        List<ChatInteraction> list = this.chats;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Pagination pagination = this.pagination;
        return iHashCode + (pagination != null ? pagination.hashCode() : 0);
    }

    public final String toString() {
        return "ChatHistory(chats=" + this.chats + ", pagination=" + this.pagination + ")";
    }

    @Keep
    public ChatHistory(List<ChatInteraction> list, Pagination pagination) {
        this.chats = list;
        this.pagination = pagination;
    }

    public /* synthetic */ ChatHistory(List list, Pagination pagination, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : pagination);
    }
}
