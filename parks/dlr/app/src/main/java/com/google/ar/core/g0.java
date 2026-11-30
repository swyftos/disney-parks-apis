package com.google.ar.core;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class g0 {
    final Map a = new f0();

    g0() {
    }

    static /* synthetic */ String b(byte b, int i, String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + b);
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public final synchronized AugmentedFace a(long j, Session session) {
        Map map = this.a;
        Long lValueOf = Long.valueOf(j);
        AugmentedFace augmentedFace = (AugmentedFace) map.get(lValueOf);
        if (augmentedFace != null) {
            return augmentedFace;
        }
        AugmentedFace augmentedFace2 = new AugmentedFace(j, session);
        map.put(lValueOf, augmentedFace2);
        return augmentedFace2;
    }
}
