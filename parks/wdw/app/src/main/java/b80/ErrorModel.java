package b80;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: b80.b, reason: from toString */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012,\b\u0002\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR;\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lb80/b;", "", "", "eventName", "errorMessage", "Lb80/a;", "errorCode", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "errorData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lb80/a;Ljava/util/HashMap;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "getErrorMessage", "Lb80/a;", "a", "()Lb80/a;", "Ljava/util/HashMap;", "b", "()Ljava/util/HashMap;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorModel {

    @NotNull
    private final a errorCode;

    @Nullable
    private final HashMap<String, Object> errorData;

    @Nullable
    private final String errorMessage;

    @Nullable
    private final String eventName;

    public ErrorModel() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final HashMap<String, Object> b() {
        return this.errorData;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorModel)) {
            return false;
        }
        ErrorModel errorModel = (ErrorModel) other;
        return Intrinsics.areEqual(this.eventName, errorModel.eventName) && Intrinsics.areEqual(this.errorMessage, errorModel.errorMessage) && this.errorCode == errorModel.errorCode && Intrinsics.areEqual(this.errorData, errorModel.errorData);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.errorCode.hashCode()) * 31;
        HashMap<String, Object> map = this.errorData;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorModel(eventName=" + this.eventName + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ", errorData=" + this.errorData + ")";
    }

    public ErrorModel(@Nullable String str, @Nullable String str2, @NotNull a aVar, @Nullable HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(aVar, "errorCode");
        this.eventName = str;
        this.errorMessage = str2;
        this.errorCode = aVar;
        this.errorData = map;
    }

    public /* synthetic */ ErrorModel(String str, String str2, a aVar, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? a.MEDIA_CONNECTION : aVar, (i & 8) != 0 ? null : map);
    }
}
