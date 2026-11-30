package sw;

import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class f {
    private uw.f confirmationNumber;
    private boolean externalConfirmationNumber;
    private final uw.f itineraryId;
    private DlrOlciEligibility olciEligibility;
    private uw.f reservationNumber;

    public f(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public uw.f a() {
        return this.confirmationNumber;
    }

    public boolean b() {
        return this.externalConfirmationNumber;
    }

    public uw.f c() {
        return this.itineraryId;
    }

    public DlrOlciEligibility d() {
        return this.olciEligibility;
    }

    public uw.f e() {
        return this.reservationNumber;
    }

    public void f(uw.f fVar) {
        this.confirmationNumber = fVar;
    }

    public void g(boolean z) {
        this.externalConfirmationNumber = z;
    }

    public void h(DlrOlciEligibility dlrOlciEligibility) {
        this.olciEligibility = dlrOlciEligibility;
    }

    public void i(uw.f fVar) {
        this.reservationNumber = fVar;
    }
}
