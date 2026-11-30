package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q12 {
    public static final ub1 d = new ub1("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public final List a;
    public final am1 b;
    public final int c;

    public q12(List list, am1 am1Var) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("addrs is empty");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.a = listUnmodifiableList;
        this.b = (am1) gt0.a(am1Var, "attrs");
        this.c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q12)) {
            return false;
        }
        q12 q12Var = (q12) obj;
        if (this.a.size() != q12Var.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (!((SocketAddress) this.a.get(i)).equals(q12Var.a.get(i))) {
                return false;
            }
        }
        return this.b.equals(q12Var.b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return "[" + this.a + Constants.SEPARATOR + this.b + "]";
    }

    public q12(SocketAddress socketAddress) {
        this(Collections.singletonList(socketAddress), am1.b);
    }
}
