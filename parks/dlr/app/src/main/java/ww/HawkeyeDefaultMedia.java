package ww;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ww.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lww/b;", "", "", hy.c.GUEST_ID, "vid", "Lpu/b;", hy.c.CATEGORY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpu/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "Lpu/b;", "a", "()Lpu/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDefaultMedia {
    public static final int $stable = 0;

    @NotNull
    private final pu.b category;

    @NotNull
    private final String guestId;

    @NotNull
    private final String vid;

    public HawkeyeDefaultMedia(@NotNull String str, @NotNull String str2, @NotNull pu.b bVar) {
        Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
        Intrinsics.checkNotNullParameter(str2, "vid");
        Intrinsics.checkNotNullParameter(bVar, hy.c.CATEGORY);
        this.guestId = str;
        this.vid = str2;
        this.category = bVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final pu.b getCategory() {
        return this.category;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDefaultMedia)) {
            return false;
        }
        HawkeyeDefaultMedia hawkeyeDefaultMedia = (HawkeyeDefaultMedia) other;
        return Intrinsics.areEqual(this.guestId, hawkeyeDefaultMedia.guestId) && Intrinsics.areEqual(this.vid, hawkeyeDefaultMedia.vid) && this.category == hawkeyeDefaultMedia.category;
    }

    public int hashCode() {
        return (((this.guestId.hashCode() * 31) + this.vid.hashCode()) * 31) + this.category.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeDefaultMedia(guestId=" + this.guestId + ", vid=" + this.vid + ", category=" + this.category + ")";
    }
}
