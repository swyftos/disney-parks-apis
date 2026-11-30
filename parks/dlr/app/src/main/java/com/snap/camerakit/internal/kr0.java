package com.snap.camerakit.internal;

import com.looksery.sdk.domain.RemoteAssetType;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class kr0 {
    public static final gl0 a(RemoteAssetType remoteAssetType, gr grVar, String str) {
        t6 t6Var;
        vc0.j(remoteAssetType, "<this>");
        switch (xg0.a[remoteAssetType.ordinal()]) {
            case 1:
                return k96.a;
            case 2:
                return b10.a;
            case 3:
                t6Var = grVar instanceof t6 ? (t6) grVar : null;
                if (t6Var != null) {
                    return new sq(t6Var);
                }
                throw new IllegalArgumentException("USER_GENERATED_V2 asset type has unsupported URL!");
            case 4:
                return new sz5(grVar, null, true, 2);
            case 5:
                t6Var = grVar instanceof t6 ? (t6) grVar : null;
                if (t6Var != null) {
                    return new sz5(t6Var, str, false, 4);
                }
                throw new IllegalArgumentException("URL asset type has unsupported URL!");
            case 6:
                return c6.a;
            case 7:
                return new mp5();
            default:
                throw new vh3();
        }
    }
}
