package sw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class o {
    private String dineEvent;
    private String facilityAvatarUrl;
    private final uw.f facilityId;
    private String facilityName;
    private final uw.f itineraryId;
    private String land;
    private String location;
    private String resortArea;
    private String resortCheckInTime;
    private String resortCheckOutTime;

    public o(uw.f fVar, uw.f fVar2) {
        this.itineraryId = fVar;
        this.facilityId = fVar2;
    }

    public String a() {
        return this.dineEvent;
    }

    public String b() {
        return this.facilityAvatarUrl;
    }

    public uw.f c() {
        return this.facilityId;
    }

    public String d() {
        return this.facilityName;
    }

    public uw.f e() {
        return this.itineraryId;
    }

    public String f() {
        return this.land;
    }

    public String g() {
        return this.location;
    }

    public String h() {
        return this.resortArea;
    }

    public String i() {
        return this.resortCheckInTime;
    }

    public String j() {
        return this.resortCheckOutTime;
    }

    public void k(String str) {
        this.dineEvent = str;
    }

    public void l(String str) {
        this.facilityAvatarUrl = str;
    }

    public void m(String str) {
        this.facilityName = str;
    }

    public void n(String str) {
        this.land = str;
    }

    public void o(String str) {
        this.location = str;
    }

    public void p(String str) {
        this.resortArea = str;
    }

    public void q(String str) {
        this.resortCheckInTime = str;
    }

    public void r(String str) {
        this.resortCheckOutTime = str;
    }
}
