package fw;

import au.j;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum e implements j {
    ANY_HEIGHT(j.a.ANY_HEIGHT, j0.any_height);

    private final j.a categoryType;
    private final int valueResourceId;

    e(j.a aVar, int i) {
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
