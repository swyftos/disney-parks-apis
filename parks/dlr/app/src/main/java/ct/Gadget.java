package ct;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ct.b, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lct/b;", StringUtils.EMPTY, StringUtils.EMPTY, "endpointId", StringUtils.EMPTY, "mtu", "maxTransactionalSize", "serialNumber", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "I", "c", "b", "d", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Gadget {

    @NotNull
    private final String endpointId;
    private final int maxTransactionalSize;
    private final int mtu;

    @NotNull
    private final String serialNumber;

    public Gadget(@NotNull String str, int i, int i2, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "endpointId");
        Intrinsics.checkNotNullParameter(str2, "serialNumber");
        this.endpointId = str;
        this.mtu = i;
        this.maxTransactionalSize = i2;
        this.serialNumber = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndpointId() {
        return this.endpointId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMaxTransactionalSize() {
        return this.maxTransactionalSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMtu() {
        return this.mtu;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gadget)) {
            return false;
        }
        Gadget gadget = (Gadget) other;
        return Intrinsics.areEqual(this.endpointId, gadget.endpointId) && this.mtu == gadget.mtu && this.maxTransactionalSize == gadget.maxTransactionalSize && Intrinsics.areEqual(this.serialNumber, gadget.serialNumber);
    }

    public int hashCode() {
        return (((((this.endpointId.hashCode() * 31) + Integer.hashCode(this.mtu)) * 31) + Integer.hashCode(this.maxTransactionalSize)) * 31) + this.serialNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "Gadget(endpointId=" + this.endpointId + ", mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ", serialNumber=" + this.serialNumber + ")";
    }
}
