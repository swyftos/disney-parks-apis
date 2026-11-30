package hk0;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bn {
    public bl a;
    public final String b;
    public final LinkedList c;

    public bn(id leaseRequest) {
        Intrinsics.checkNotNullParameter(leaseRequest, "leaseRequest");
        this.a = bl.INIT;
        String strA = leaseRequest.a();
        Intrinsics.checkNotNullExpressionValue(strA, "leaseRequest.requestId");
        this.b = strA;
        this.c = new LinkedList();
    }

    public final String a() {
        return this.b;
    }

    public final bl b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bn) {
            return Intrinsics.areEqual(this.b, ((bn) obj).b);
        }
        return false;
    }

    public final void finalize() {
        bl leaseStatus = bl.INVALID;
        Intrinsics.checkNotNullParameter(leaseStatus, "leaseStatus");
        this.a = leaseStatus;
        this.c.add(new em(this, leaseStatus));
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CodecLease(" + this.b + ')';
    }
}
