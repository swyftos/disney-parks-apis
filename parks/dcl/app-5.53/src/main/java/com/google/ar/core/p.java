package com.google.ar.core;

import java.util.Map;

/* JADX INFO: compiled from: FaceCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class p {
    final Map a = new o();

    p() {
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
        this.a.put(lValueOf, augmentedFace2);
        return augmentedFace2;
    }
}
