package sw;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class u {
    private uw.f confirmationNumber;
    private boolean creditCardGuaranteed;
    private final uw.f itineraryId;

    public u(uw.f fVar) {
        this.itineraryId = fVar;
    }

    public uw.f a() {
        return this.confirmationNumber;
    }

    public uw.f b() {
        return this.itineraryId;
    }

    public boolean c() {
        return this.creditCardGuaranteed;
    }

    public void d(uw.f fVar) {
        this.confirmationNumber = fVar;
    }

    public void e(boolean z) {
        this.creditCardGuaranteed = z;
    }
}
