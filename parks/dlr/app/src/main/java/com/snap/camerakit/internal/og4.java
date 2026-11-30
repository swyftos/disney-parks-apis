package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class og4 implements pq2 {
    public static final og4 a = new og4();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        LensesComponent.MediaPicker.View.Event event = (LensesComponent.MediaPicker.View.Event) obj;
        vc0.j(event, "it");
        return (qo2) nk5.b.a(event);
    }
}
