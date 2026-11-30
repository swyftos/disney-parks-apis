package sw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class p {
    private String bookingId;
    private boolean cancellable;
    private String entitlementId;
    private final uw.f guestId;
    private long id;
    private String itemId;
    private final uw.f itineraryId;
    private String mepSerialNumber;
    private boolean modifiable;
    private String orderId;
    private boolean redeemable;
    private uw.d redemptionsAllowed;
    private uw.d redemptionsRemaining;

    public p(uw.f fVar, uw.f fVar2) {
        this.guestId = fVar;
        this.itineraryId = fVar2;
    }

    public String a() {
        return this.bookingId;
    }

    public String b() {
        return this.entitlementId;
    }

    public uw.f c() {
        return this.guestId;
    }

    public long d() {
        return this.id;
    }

    public String e() {
        return this.itemId;
    }

    public uw.f f() {
        return this.itineraryId;
    }

    public String g() {
        return this.mepSerialNumber;
    }

    public String h() {
        return this.orderId;
    }

    public uw.d i() {
        return this.redemptionsAllowed;
    }

    public uw.d j() {
        return this.redemptionsRemaining;
    }

    public boolean k() {
        return this.cancellable;
    }

    public boolean l() {
        return this.modifiable;
    }

    public boolean m() {
        return this.redeemable;
    }

    public void n(String str) {
        this.bookingId = str;
    }

    public void o(boolean z) {
        this.cancellable = z;
    }

    public void p(String str) {
        this.entitlementId = str;
    }

    public void q(String str) {
        this.itemId = str;
    }

    public void r(String str) {
        this.mepSerialNumber = str;
    }

    public void s(boolean z) {
        this.modifiable = z;
    }

    public void t(String str) {
        this.orderId = str;
    }

    public void u(boolean z) {
        this.redeemable = z;
    }

    public void v(uw.d dVar) {
        this.redemptionsAllowed = dVar;
    }

    public void w(uw.d dVar) {
        this.redemptionsRemaining = dVar;
    }
}
