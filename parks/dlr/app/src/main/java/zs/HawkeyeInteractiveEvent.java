package zs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zs.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lzs/a;", StringUtils.EMPTY, "Lzs/c;", "interactiveType", StringUtils.EMPTY, "interactiveId", "detectedGestureBitmap", "<init>", "(Lzs/c;ILjava/lang/Integer;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lzs/c;", "getInteractiveType", "()Lzs/c;", "I", "getInteractiveId", "Ljava/lang/Integer;", "getDetectedGestureBitmap", "()Ljava/lang/Integer;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeInteractiveEvent {

    @Nullable
    private final Integer detectedGestureBitmap;
    private final int interactiveId;

    @NotNull
    private final c interactiveType;

    public HawkeyeInteractiveEvent(@NotNull c cVar, int i, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(cVar, "interactiveType");
        this.interactiveType = cVar;
        this.interactiveId = i;
        this.detectedGestureBitmap = num;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeInteractiveEvent)) {
            return false;
        }
        HawkeyeInteractiveEvent hawkeyeInteractiveEvent = (HawkeyeInteractiveEvent) other;
        return this.interactiveType == hawkeyeInteractiveEvent.interactiveType && this.interactiveId == hawkeyeInteractiveEvent.interactiveId && Intrinsics.areEqual(this.detectedGestureBitmap, hawkeyeInteractiveEvent.detectedGestureBitmap);
    }

    public int hashCode() {
        int iHashCode = ((this.interactiveType.hashCode() * 31) + Integer.hashCode(this.interactiveId)) * 31;
        Integer num = this.detectedGestureBitmap;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeInteractiveEvent(interactiveType=" + this.interactiveType + ", interactiveId=" + this.interactiveId + ", detectedGestureBitmap=" + this.detectedGestureBitmap + ")";
    }

    public /* synthetic */ HawkeyeInteractiveEvent(c cVar, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, i, (i2 & 4) != 0 ? null : num);
    }
}
