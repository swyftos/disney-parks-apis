package dt;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dt.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ldt/a;", StringUtils.EMPTY, StringUtils.EMPTY, "slotId", StringUtils.EMPTY, "encodedAsset", "<init>", "(I[B)V", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "I", "b", "[B", "a", "()[B", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAGTAsset {

    @NotNull
    private final byte[] encodedAsset;
    private final int slotId;

    public HawkeyeAGTAsset(int i, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "encodedAsset");
        this.slotId = i;
        this.encodedAsset = bArr;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getEncodedAsset() {
        return this.encodedAsset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSlotId() {
        return this.slotId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(HawkeyeAGTAsset.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAsset");
        HawkeyeAGTAsset hawkeyeAGTAsset = (HawkeyeAGTAsset) other;
        return this.slotId == hawkeyeAGTAsset.slotId && Arrays.equals(this.encodedAsset, hawkeyeAGTAsset.encodedAsset);
    }

    public int hashCode() {
        return (this.slotId * 31) + Arrays.hashCode(this.encodedAsset);
    }

    @NotNull
    public String toString() {
        return "HawkeyeAGTAsset(slotId=" + this.slotId + ", encodedAsset=" + Arrays.toString(this.encodedAsset) + ")";
    }
}
