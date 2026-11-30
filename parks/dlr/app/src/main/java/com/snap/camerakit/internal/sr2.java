package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sr2 implements gc5 {
    public static final sr2 a = new sr2();

    @Override // com.snap.camerakit.internal.gc5
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        List list4 = (List) obj4;
        vc0.j(list, "coreAssetRequests");
        vc0.j(list2, "icons");
        vc0.j(list3, "contents");
        vc0.j(list4, "assets");
        return wy4.j(wy4.j(wy4.j(list, list2), list3), list4);
    }
}
