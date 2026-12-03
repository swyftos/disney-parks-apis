package D8;

/* JADX INFO: compiled from: PortalFirebaseMessagingScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class J extends r7.a<PortalFirebaseMessagingScreen> {
    public final hc.a<B8.a<PortalFirebaseMessagingScreen>> b;

    public J() {
        ((r7.a) this).a = new PortalFirebaseMessagingScreen();
        this.b = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PortalFirebaseMessagingScreen a() {
        PortalFirebaseMessagingScreen portalFirebaseMessagingScreen = new PortalFirebaseMessagingScreen();
        portalFirebaseMessagingScreen.c(((PortalFirebaseMessagingScreen) ((r7.a) this).a).b());
        return portalFirebaseMessagingScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(PortalFirebaseMessagingScreen portalFirebaseMessagingScreen) {
        if (((PortalFirebaseMessagingScreen) ((r7.a) this).a).b() == null || !((PortalFirebaseMessagingScreen) ((r7.a) this).a).b().equals(portalFirebaseMessagingScreen.b())) {
            ((PortalFirebaseMessagingScreen) ((r7.a) this).a).c(portalFirebaseMessagingScreen.b());
            this.b.e(portalFirebaseMessagingScreen.b());
        }
    }
}
