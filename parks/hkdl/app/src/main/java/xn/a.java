package xn;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lxn/a;", "Ljava/io/Serializable;", "", "linkCategory", "trackStateStem", "", "isEnableNewRelicTracker", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Ljava/lang/String;", "getLinkCategory", "()Ljava/lang/String;", "a", "Z", "()Z", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements Serializable {
    private final boolean isEnableNewRelicTracker;
    private final String linkCategory;
    private final String trackStateStem;

    public a(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "linkCategory");
        Intrinsics.checkNotNullParameter(str2, "trackStateStem");
        this.linkCategory = str;
        this.trackStateStem = str2;
        this.isEnableNewRelicTracker = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTrackStateStem() {
        return this.trackStateStem;
    }
}
