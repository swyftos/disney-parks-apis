package com.snap.camerakit.internal;

import android.view.ViewStub;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sh implements pq2 {
    public final /* synthetic */ int a;

    public sh(int i) {
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "it");
        ViewStub viewStub = (ViewStub) map.get(Integer.valueOf(this.a));
        if (viewStub != null) {
            return viewStub;
        }
        throw new IllegalStateException("ViewStub with index = " + this.a + " doesn't exist.");
    }
}
