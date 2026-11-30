package jo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jo.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Ljo/i;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Ljo/j;", "timeBricks", "", "displayLoader", "", "errorType", "<init>", "(Ljava/util/List;ZJ)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "Z", "a", "()Z", "d", "(Z)V", "J", "b", "()J", "e", "(J)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DiningArrivalWindowItem implements com.disney.wdpro.commons.adapter.g {
    private boolean displayLoader;
    private long errorType;

    @Nullable
    private List<? extends j> timeBricks;

    public DiningArrivalWindowItem() {
        this(null, false, 0L, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDisplayLoader() {
        return this.displayLoader;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getErrorType() {
        return this.errorType;
    }

    @Nullable
    public final List<j> c() {
        return this.timeBricks;
    }

    public final void d(boolean z) {
        this.displayLoader = z;
    }

    public final void e(long j) {
        this.errorType = j;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiningArrivalWindowItem)) {
            return false;
        }
        DiningArrivalWindowItem diningArrivalWindowItem = (DiningArrivalWindowItem) other;
        return Intrinsics.areEqual(this.timeBricks, diningArrivalWindowItem.timeBricks) && this.displayLoader == diningArrivalWindowItem.displayLoader && this.errorType == diningArrivalWindowItem.errorType;
    }

    public final void f(@Nullable List<? extends j> list) {
        this.timeBricks = list;
    }

    public int getViewType() {
        return 25031;
    }

    public int hashCode() {
        List<? extends j> list = this.timeBricks;
        return ((((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.displayLoader)) * 31) + Long.hashCode(this.errorType);
    }

    @NotNull
    public String toString() {
        return "DiningArrivalWindowItem(timeBricks=" + this.timeBricks + ", displayLoader=" + this.displayLoader + ", errorType=" + this.errorType + ")";
    }

    public DiningArrivalWindowItem(@Nullable List<? extends j> list, boolean z, long j) {
        this.timeBricks = list;
        this.displayLoader = z;
        this.errorType = j;
    }

    public /* synthetic */ DiningArrivalWindowItem(List list, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0L : j);
    }
}
