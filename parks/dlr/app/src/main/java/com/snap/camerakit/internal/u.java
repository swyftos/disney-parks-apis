package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class u extends cp0 implements Serializable {
    public final transient TreeMap d;
    public transient int e;

    public u(TreeMap treeMap) {
        if (!treeMap.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.d = treeMap;
    }

    public abstract List a();

    public final b73 b() {
        TreeMap treeMap = this.d;
        if (treeMap != null) {
            return new z24(this, this.d);
        }
        return treeMap != null ? new cz4(this, this.d) : new b73(this, this.d);
    }

    public final wr3 c() {
        TreeMap treeMap = this.d;
        if (treeMap != null) {
            return new dd4(this, this.d);
        }
        return treeMap != null ? new c95(this, this.d) : new wr3(this, this.d);
    }
}
