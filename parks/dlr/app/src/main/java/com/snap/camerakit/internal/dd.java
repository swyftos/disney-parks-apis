package com.snap.camerakit.internal;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dd {
    public List a;
    public int b;
    public int c;

    public dd(if5 if5Var) {
        this.a = if5Var == null ? Collections.EMPTY_LIST : if5Var;
    }

    public final SocketAddress a() {
        if (c()) {
            return (SocketAddress) ((q12) this.a.get(this.b)).a.get(this.c);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        q12 q12Var = (q12) this.a.get(this.b);
        int i = this.c + 1;
        this.c = i;
        if (i < q12Var.a.size()) {
            return true;
        }
        int i2 = this.b + 1;
        this.b = i2;
        this.c = 0;
        return i2 < this.a.size();
    }

    public final boolean c() {
        return this.b < this.a.size();
    }
}
