package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw3 implements pq2 {
    public static final iw3 a = new iw3();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        LensesComponent.Carousel.View.Event.ItemSelected itemSelected = (LensesComponent.Carousel.View.Event.ItemSelected) obj;
        vc0.j(itemSelected, "it");
        LensesComponent.Carousel.View.Item item = itemSelected.getItem();
        String id = item.getId();
        if (id.length() > 0) {
            return wj0.j(new vq1(new tb0(id)));
        }
        return item instanceof LensesComponent.Carousel.View.Item.Idle ? wj0.j(t61.a) : q23.a;
    }
}
