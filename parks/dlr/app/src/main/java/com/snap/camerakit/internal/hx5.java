package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hx5 extends xh3 {
    public final int d;
    public final int e;
    public final int[] f;
    public final int[] g;
    public final ps2[] h;
    public final Object[] i;
    public final HashMap j;

    public hx5(ArrayList arrayList, lg4 lg4Var) {
        super(lg4Var);
        int size = arrayList.size();
        this.f = new int[size];
        this.g = new int[size];
        this.h = new ps2[size];
        this.i = new Object[size];
        this.j = new HashMap();
        Iterator it = arrayList.iterator();
        int iL = 0;
        int iA = 0;
        int i = 0;
        while (it.hasNext()) {
            v51 v51Var = (v51) it.next();
            this.h[i] = v51Var.b();
            this.g[i] = iL;
            this.f[i] = iA;
            iL += this.h[i].l();
            iA += this.h[i].a();
            this.i[i] = v51Var.a();
            this.j.put(this.i[i], Integer.valueOf(i));
            i++;
        }
        this.d = iL;
        this.e = iA;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int a() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int l() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int q(int i) {
        int[] iArr = this.f;
        int i2 = i + 1;
        int i3 = up3.a;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 2);
        }
        do {
            iBinarySearch--;
            if (iBinarySearch < 0) {
                break;
            }
        } while (iArr[iBinarySearch] == i2);
        return iBinarySearch;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int r(Object obj) {
        Integer num = (Integer) this.j.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int s(int i) {
        int[] iArr = this.g;
        int i2 = i + 1;
        int i3 = up3.a;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 2);
        }
        do {
            iBinarySearch--;
            if (iBinarySearch < 0) {
                break;
            }
        } while (iArr[iBinarySearch] == i2);
        return iBinarySearch;
    }

    @Override // com.snap.camerakit.internal.xh3
    public final Object u(int i) {
        return this.i[i];
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int w(int i) {
        return this.f[i];
    }

    @Override // com.snap.camerakit.internal.xh3
    public final int x(int i) {
        return this.g[i];
    }

    @Override // com.snap.camerakit.internal.xh3
    public final ps2 y(int i) {
        return this.h[i];
    }
}
