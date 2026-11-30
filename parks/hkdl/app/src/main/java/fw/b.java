package fw;

import au.j;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum b implements j {
    ALL_AGES(j.a.ALL_AGES, j0.all_ages);

    private final j.a categoryType;
    private final int valueResourceId;

    b(j.a aVar, int i) {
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
