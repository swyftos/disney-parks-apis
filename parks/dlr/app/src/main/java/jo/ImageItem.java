package jo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jo.x, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljo/x;", "Lcom/disney/wdpro/commons/adapter/g;", "Lro/x;", "finderItem", "", "isPauseCalled", "<init>", "(Lro/x;Z)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lro/x;", "a", "()Lro/x;", "Z", "b", "()Z", "c", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageItem implements com.disney.wdpro.commons.adapter.g {

    @NotNull
    private final ro.x finderItem;
    private boolean isPauseCalled;

    public ImageItem(@NotNull ro.x xVar, boolean z) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        this.finderItem = xVar;
        this.isPauseCalled = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ro.x getFinderItem() {
        return this.finderItem;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPauseCalled() {
        return this.isPauseCalled;
    }

    public final void c(boolean z) {
        this.isPauseCalled = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageItem)) {
            return false;
        }
        ImageItem imageItem = (ImageItem) other;
        return Intrinsics.areEqual(this.finderItem, imageItem.finderItem) && this.isPauseCalled == imageItem.isPauseCalled;
    }

    public int getViewType() {
        return 25002;
    }

    public int hashCode() {
        return (this.finderItem.hashCode() * 31) + Boolean.hashCode(this.isPauseCalled);
    }

    @NotNull
    public String toString() {
        return "ImageItem(finderItem=" + this.finderItem + ", isPauseCalled=" + this.isPauseCalled + ")";
    }

    public /* synthetic */ ImageItem(ro.x xVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i & 2) != 0 ? false : z);
    }
}
