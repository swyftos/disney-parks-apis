package vl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: vl0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Lvl0/a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "activityClassName", Utils.Str.EMPTY_STRING, "activityHashCode", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getActivityClassName", "b", "I", "getActivityHashCode", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class ActivityInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String activityClassName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int activityHashCode;

    public ActivityInfo(@NotNull String activityClassName, int i) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        this.activityClassName = activityClassName;
        this.activityHashCode = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityInfo)) {
            return false;
        }
        ActivityInfo activityInfo = (ActivityInfo) other;
        return Intrinsics.areEqual(this.activityClassName, activityInfo.activityClassName) && this.activityHashCode == activityInfo.activityHashCode;
    }

    public int hashCode() {
        return (this.activityClassName.hashCode() * 31) + Integer.hashCode(this.activityHashCode);
    }

    @NotNull
    public String toString() {
        return "ActivityInfo(activityClassName=" + this.activityClassName + ", activityHashCode=" + this.activityHashCode + ')';
    }
}
