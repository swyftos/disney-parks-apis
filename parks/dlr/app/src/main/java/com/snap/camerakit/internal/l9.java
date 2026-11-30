package com.snap.camerakit.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class l9 implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            l02 l02Var = (l02) this;
            if (ur3.a(l02Var.a, entry.getKey()) && ur3.a(l02Var.b, entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        l02 l02Var = (l02) this;
        Object obj = l02Var.a;
        List list = l02Var.b;
        return (obj == null ? 0 : obj.hashCode()) ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        l02 l02Var = (l02) this;
        sb.append(l02Var.a);
        sb.append("=");
        sb.append(l02Var.b);
        return sb.toString();
    }
}
