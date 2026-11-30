package p000;

import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϐϐκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0251 implements Runnable {

    /* JADX INFO: renamed from: Х042504250425Х04250425, reason: contains not printable characters */
    public final /* synthetic */ boolean f83604250425042504250425;

    /* JADX INFO: renamed from: Х0425ХХ042504250425, reason: contains not printable characters */
    public final /* synthetic */ OpeningType f8370425042504250425;

    /* JADX INFO: renamed from: ХХ04250425Х04250425, reason: contains not printable characters */
    public final /* synthetic */ C0019 f8380425042504250425;

    /* JADX INFO: renamed from: ХХХХ042504250425, reason: contains not printable characters */
    public final /* synthetic */ Reader f839042504250425;

    public RunnableC0251(C0019 c0019, boolean z, Reader reader, OpeningType openingType) {
        this.f8380425042504250425 = c0019;
        this.f83604250425042504250425 = z;
        this.f839042504250425 = reader;
        this.f8370425042504250425 = openingType;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f8380425042504250425.m191045404540454(this.f839042504250425) || !this.f83604250425042504250425) {
            return;
        }
        this.f8380425042504250425.open(this.f839042504250425, this.f8370425042504250425);
    }
}
