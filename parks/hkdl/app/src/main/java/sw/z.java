package sw;

import com.disney.wdpro.service.model.resort.OlciEligibility;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class z {
    private uw.f confirmationNumber;
    private final uw.f itineraryId;
    private OlciEligibility olciEligibility;
    private uw.f reservationNumber;
    private String status;
    private uw.f travelPlanId;
    private boolean waterparkAccessEligible;

    public z(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public uw.f a() {
        return this.confirmationNumber;
    }

    public uw.f b() {
        return this.itineraryId;
    }

    public OlciEligibility c() {
        return this.olciEligibility;
    }

    public uw.f d() {
        return this.reservationNumber;
    }

    public String e() {
        return this.status;
    }

    public uw.f f() {
        return this.travelPlanId;
    }

    public boolean g() {
        return this.waterparkAccessEligible;
    }

    public void h(uw.f fVar) {
        this.confirmationNumber = fVar;
    }

    public void i(OlciEligibility olciEligibility) {
        this.olciEligibility = olciEligibility;
    }

    public void j(uw.f fVar) {
        this.reservationNumber = fVar;
    }

    public void k(String str) {
        this.status = str;
    }

    public void l(uw.f fVar) {
        this.travelPlanId = fVar;
    }

    public void m(boolean z) {
        this.waterparkAccessEligible = z;
    }
}
