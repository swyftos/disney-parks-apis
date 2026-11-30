package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bt implements pq2 {
    public static final bt a = new bt();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((up0) obj, "it");
        return LensesComponent.Processor.Event.Idle.INSTANCE;
    }
}
