package t00;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class k extends q {
    private final List<j> dinePlanCouponItems;
    private final String dinePlanSummaryTitle;

    public String c() {
        return this.dinePlanSummaryTitle;
    }

    public List<j> d() {
        return this.dinePlanCouponItems;
    }

    public boolean e() {
        return !this.dinePlanCouponItems.isEmpty();
    }

    public int getViewType() {
        return 2002;
    }
}
