package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nk5 extends ec2 implements hx {
    public static final nk5 b = new nk5();

    public nk5() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LensesComponent.MediaPicker.View.Event event = (LensesComponent.MediaPicker.View.Event) obj;
        vc0.j(event, "event");
        if (event.equals(LensesComponent.MediaPicker.View.Event.LastItemVisible.INSTANCE)) {
            return bd4.j0(lp5.a);
        }
        if (!(event instanceof LensesComponent.MediaPicker.View.Event.ItemSelected)) {
            throw new vh3();
        }
        LensesComponent.MediaPicker.View.Item item = ((LensesComponent.MediaPicker.View.Event.ItemSelected) event).getItem();
        vc0.g(item, "null cannot be cast to non-null type com.snap.camerakit.lenses.LensesComponent.MediaPicker.View.Item.Media");
        return bd4.j0(new rz5(new tb0(((LensesComponent.MediaPicker.View.Item.Media) item).getId())));
    }
}
