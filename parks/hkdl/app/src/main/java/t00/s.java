package t00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class s extends ru.b {
    private final String description;
    private final int discountAmount;
    private final String id;
    private final boolean isRefunded;
    private int positionAccessibility;
    private final boolean showDiscountAmount;
    private int totalAppliedPromotionsAccessibility;

    public int c() {
        return this.discountAmount;
    }

    public int d() {
        return this.positionAccessibility;
    }

    public int e() {
        return this.totalAppliedPromotionsAccessibility;
    }

    public boolean f() {
        return this.isRefunded;
    }

    public boolean g() {
        return this.showDiscountAmount;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.id;
    }

    public int getViewType() {
        return 2103;
    }
}
