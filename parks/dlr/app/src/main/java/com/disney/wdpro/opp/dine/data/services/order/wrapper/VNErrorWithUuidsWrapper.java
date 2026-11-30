package com.disney.wdpro.opp.dine.data.services.order.wrapper;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWithUuidsWrapper;", "Ljava/io/Serializable;", "vnErrorWrapper", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "newUuids", "", "", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;Ljava/util/List;)V", "getVnErrorWrapper", "()Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "getNewUuids", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VNErrorWithUuidsWrapper implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<String> newUuids;

    @Nullable
    private final VNErrorWrapper vnErrorWrapper;

    public VNErrorWithUuidsWrapper(@Nullable VNErrorWrapper vNErrorWrapper, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "newUuids");
        this.vnErrorWrapper = vNErrorWrapper;
        this.newUuids = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VNErrorWithUuidsWrapper copy$default(VNErrorWithUuidsWrapper vNErrorWithUuidsWrapper, VNErrorWrapper vNErrorWrapper, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            vNErrorWrapper = vNErrorWithUuidsWrapper.vnErrorWrapper;
        }
        if ((i & 2) != 0) {
            list = vNErrorWithUuidsWrapper.newUuids;
        }
        return vNErrorWithUuidsWrapper.copy(vNErrorWrapper, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VNErrorWrapper getVnErrorWrapper() {
        return this.vnErrorWrapper;
    }

    @NotNull
    public final List<String> component2() {
        return this.newUuids;
    }

    @NotNull
    public final VNErrorWithUuidsWrapper copy(@Nullable VNErrorWrapper vnErrorWrapper, @NotNull List<String> newUuids) {
        Intrinsics.checkNotNullParameter(newUuids, "newUuids");
        return new VNErrorWithUuidsWrapper(vnErrorWrapper, newUuids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VNErrorWithUuidsWrapper)) {
            return false;
        }
        VNErrorWithUuidsWrapper vNErrorWithUuidsWrapper = (VNErrorWithUuidsWrapper) other;
        return Intrinsics.areEqual(this.vnErrorWrapper, vNErrorWithUuidsWrapper.vnErrorWrapper) && Intrinsics.areEqual(this.newUuids, vNErrorWithUuidsWrapper.newUuids);
    }

    @NotNull
    public final List<String> getNewUuids() {
        return this.newUuids;
    }

    @Nullable
    public final VNErrorWrapper getVnErrorWrapper() {
        return this.vnErrorWrapper;
    }

    public int hashCode() {
        VNErrorWrapper vNErrorWrapper = this.vnErrorWrapper;
        return ((vNErrorWrapper == null ? 0 : vNErrorWrapper.hashCode()) * 31) + this.newUuids.hashCode();
    }

    @NotNull
    public String toString() {
        return "VNErrorWithUuidsWrapper(vnErrorWrapper=" + this.vnErrorWrapper + ", newUuids=" + this.newUuids + ")";
    }
}
