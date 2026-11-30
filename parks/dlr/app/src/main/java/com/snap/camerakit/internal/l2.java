package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l2 {
    public final List a;

    public l2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        if (this.a.size() != l2Var.a.size()) {
            return false;
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (!vc0.f(this.a.get(i), l2Var.a.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        return wy4.i(this.a, ".", null, null, null, 62);
    }

    public l2(String str) {
        List listSingletonList = Collections.singletonList(str);
        vc0.i(listSingletonList, "singletonList(element)");
        this.a = listSingletonList;
    }
}
