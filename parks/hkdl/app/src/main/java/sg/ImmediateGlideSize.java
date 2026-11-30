package sg;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sg.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lsg/e;", "Lsg/g;", "Lsg/i;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "<init>", "(Lsg/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lsg/i;", "()Lsg/i;", "ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ImmediateGlideSize extends g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Size size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmediateGlideSize(Size size) {
        super(null);
        Intrinsics.checkNotNullParameter(size, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        this.size = size;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Size getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImmediateGlideSize) && Intrinsics.areEqual(this.size, ((ImmediateGlideSize) other).size);
    }

    public int hashCode() {
        return this.size.hashCode();
    }

    public String toString() {
        return "ImmediateGlideSize(size=" + this.size + ')';
    }
}
