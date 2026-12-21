package C8;

/* JADX INFO: compiled from: PortalFirebaseMessagingScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class K extends p178n7.a<PortalFirebaseMessagingScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<A8.a<PortalFirebaseMessagingScreen>> f1191b;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.J, T] */
    public K() {
        this.f48859a = new PortalFirebaseMessagingScreen();
        this.f1191b = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PortalFirebaseMessagingScreen a() {
        PortalFirebaseMessagingScreen portalFirebaseMessagingScreen = new PortalFirebaseMessagingScreen();
        portalFirebaseMessagingScreen.c(((PortalFirebaseMessagingScreen) this.f48859a).b());
        return portalFirebaseMessagingScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(PortalFirebaseMessagingScreen portalFirebaseMessagingScreen) {
        if (((PortalFirebaseMessagingScreen) this.f48859a).b() == null || !((PortalFirebaseMessagingScreen) this.f48859a).b().equals(portalFirebaseMessagingScreen.b())) {
            ((PortalFirebaseMessagingScreen) this.f48859a).c(portalFirebaseMessagingScreen.b());
            this.f1191b.e(portalFirebaseMessagingScreen.b());
        }
    }
}
