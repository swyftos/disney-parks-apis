package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class av2 implements pq2 {
    public final /* synthetic */ y43 a;

    public av2(y43 y43Var) {
        this.a = y43Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        LensesComponent.Carousel.View.Model model = (LensesComponent.Carousel.View.Model) y56Var.a;
        qk2 qk2Var = (qk2) y56Var.b;
        if (!(qk2Var instanceof p02)) {
            return qk2Var instanceof oq1 ? LensesComponent.Carousel.View.Model.Hidden.INSTANCE : model;
        }
        LensesComponent.Carousel.View.Item item = null;
        LensesComponent.Carousel.View.Model.Visible visible = model instanceof LensesComponent.Carousel.View.Model.Visible ? (LensesComponent.Carousel.View.Model.Visible) model : null;
        if (visible == null) {
            return LensesComponent.Carousel.View.Model.Hidden.INSTANCE;
        }
        y43 y43Var = this.a;
        List<LensesComponent.Carousel.View.Item> items = visible.getItems();
        int selectedItemPosition = visible.getSelectedItemPosition();
        y43Var.getClass();
        if (selectedItemPosition >= 0 && items.size() > selectedItemPosition) {
            item = items.get(selectedItemPosition);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : items) {
            if (((LensesComponent.Carousel.View.Item) obj2) == item) {
                arrayList.add(obj2);
            }
        }
        return new LensesComponent.Carousel.View.Model.Visible(arrayList, 0, false);
    }
}
