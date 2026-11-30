package t00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class f extends e {
    private final int cartItemType;
    private final int entitlementCount;
    private final boolean isRefunded;
    private final int modifiersExtraPrice;
    private final boolean shouldDisplayEntitlementCount;
    private final boolean showModifiersExtraPrice;

    public int e() {
        return this.cartItemType;
    }

    public int f() {
        return this.entitlementCount;
    }

    public int g() {
        return this.modifiersExtraPrice;
    }

    public int getViewType() {
        return 2022;
    }

    public boolean h() {
        return this.entitlementCount > 1;
    }

    public boolean j() {
        return this.modifiersExtraPrice < 0;
    }

    public boolean l() {
        return this.isRefunded;
    }

    public boolean m() {
        return this.shouldDisplayEntitlementCount;
    }

    public boolean n() {
        return this.showModifiersExtraPrice;
    }
}
