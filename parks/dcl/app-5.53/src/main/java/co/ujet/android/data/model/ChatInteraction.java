package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BW\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lco/ujet/android/data/model/ChatInteraction;", "", "", "commType", "", "commId", "transcriptVersion", "assignedAt", "timezone", "", "Lco/ujet/android/data/model/Entries;", "entries", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "getCommType", "()Ljava/lang/String;", "setCommType", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "getTranscriptVersion", "getAssignedAt", "getTimezone", "Ljava/util/List;", "b", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ChatInteraction {

    @SerializedName("assigned_at")
    private final String assignedAt;

    @SerializedName("comm_id")
    private final Integer commId;

    @SerializedName("comm_type")
    private String commType;

    @SerializedName("entries")
    private List<Entries> entries;

    @SerializedName("timezone")
    private final String timezone;

    @SerializedName("transcript_version")
    private final String transcriptVersion;

    @Keep
    public ChatInteraction() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getCommId() {
        return this.commId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getEntries() {
        return this.entries;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatInteraction)) {
            return false;
        }
        ChatInteraction chatInteraction = (ChatInteraction) obj;
        return Intrinsics.areEqual(this.commType, chatInteraction.commType) && Intrinsics.areEqual(this.commId, chatInteraction.commId) && Intrinsics.areEqual(this.transcriptVersion, chatInteraction.transcriptVersion) && Intrinsics.areEqual(this.assignedAt, chatInteraction.assignedAt) && Intrinsics.areEqual(this.timezone, chatInteraction.timezone) && Intrinsics.areEqual(this.entries, chatInteraction.entries);
    }

    public final int hashCode() {
        String str = this.commType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.commId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.transcriptVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.assignedAt;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timezone;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Entries> list = this.entries;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ChatInteraction(commType=" + this.commType + ", commId=" + this.commId + ", transcriptVersion=" + this.transcriptVersion + ", assignedAt=" + this.assignedAt + ", timezone=" + this.timezone + ", entries=" + this.entries + ")";
    }

    @Keep
    public ChatInteraction(String str, Integer num, String str2, String str3, String str4, List<Entries> list) {
        this.commType = str;
        this.commId = num;
        this.transcriptVersion = str2;
        this.assignedAt = str3;
        this.timezone = str4;
        this.entries = list;
    }

    public /* synthetic */ ChatInteraction(String str, Integer num, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : list);
    }
}
