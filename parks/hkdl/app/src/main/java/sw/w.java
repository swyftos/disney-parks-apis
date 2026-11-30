package sw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class w {
    private String description;
    private String entitlementName;
    private String facilityName;
    private final uw.f itineraryId;

    public w(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public String a() {
        return this.description;
    }

    public String b() {
        return this.entitlementName;
    }

    public String c() {
        return this.facilityName;
    }

    public uw.f d() {
        return this.itineraryId;
    }

    public void e(String str) {
        this.description = str;
    }

    public void f(String str) {
        this.entitlementName = str;
    }

    public void g(String str) {
        this.facilityName = str;
    }
}
