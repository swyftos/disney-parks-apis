package pv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<a10.n> mobileAdobeCampaignHelperProvider;

    private d(dl0.j<a10.n> jVar) {
        this.mobileAdobeCampaignHelperProvider = jVar;
    }

    public static d a(dl0.j<a10.n> jVar) {
        return new d(jVar);
    }

    public static c c(a10.n nVar) {
        return new c(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((a10.n) this.mobileAdobeCampaignHelperProvider.get());
    }
}
