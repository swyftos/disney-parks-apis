package sw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class v {
    private String entitlementName;
    private final uw.f itineraryId;
    private boolean mobileOrderAvailable;
    private String subType;

    public v(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public String a() {
        return this.entitlementName;
    }

    public uw.f b() {
        return this.itineraryId;
    }

    public String c() {
        return this.subType;
    }

    public boolean d() {
        return this.mobileOrderAvailable;
    }

    public void e(String str) {
        this.entitlementName = str;
    }

    public void f(boolean z) {
        this.mobileOrderAvailable = z;
    }

    public void g(String str) {
        this.subType = str;
    }
}
