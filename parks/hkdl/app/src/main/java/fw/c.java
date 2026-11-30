package fw;

import au.j;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum c implements j {
    RESERVATIONS(j.a.RESERVATIONS_ACCEPTED, j0.reservations_accepted);

    private final j.a categoryType;
    private final int valueResourceId;

    c(j.a aVar, int i) {
        this.categoryType = aVar;
        this.valueResourceId = i;
    }

    @Override // au.j
    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    @Override // au.j
    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
