package D8;

/* JADX INFO: compiled from: MainScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class z extends r7.a<MainScreen> {
    public final hc.a<u7.a> b;
    public final hc.a<u7.a> c;
    public final hc.a<B8.a<LoadingScreen>> d;

    public z() {
        ((r7.a) this).a = new MainScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MainScreen a() {
        MainScreen mainScreen = new MainScreen();
        mainScreen.g(((MainScreen) ((r7.a) this).a).getRequestStatus());
        mainScreen.f(((MainScreen) ((r7.a) this).a).getReceivedTicketRequestStatus());
        mainScreen.e(((MainScreen) ((r7.a) this).a).b());
        return mainScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MainScreen mainScreen) {
        if (mainScreen.getRequestStatus() != null && (((MainScreen) ((r7.a) this).a).getRequestStatus() == null || !((MainScreen) ((r7.a) this).a).getRequestStatus().equals(mainScreen.getRequestStatus()))) {
            ((MainScreen) ((r7.a) this).a).g(mainScreen.getRequestStatus());
            this.b.e(mainScreen.getRequestStatus());
        }
        if (mainScreen.getReceivedTicketRequestStatus() != null && (((MainScreen) ((r7.a) this).a).getReceivedTicketRequestStatus() == null || !((MainScreen) ((r7.a) this).a).getReceivedTicketRequestStatus().equals(mainScreen.getReceivedTicketRequestStatus()))) {
            ((MainScreen) ((r7.a) this).a).f(mainScreen.getReceivedTicketRequestStatus());
            this.c.e(mainScreen.getReceivedTicketRequestStatus());
        }
        if (((MainScreen) ((r7.a) this).a).b() == null || !((MainScreen) ((r7.a) this).a).b().equals(mainScreen.b())) {
            ((MainScreen) ((r7.a) this).a).e(mainScreen.b());
            this.d.e(mainScreen.b());
        }
    }
}
