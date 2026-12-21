package C8;

/* JADX INFO: compiled from: MainScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class z extends p178n7.a<MainScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<p217q7.a> f1390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<A8.a<LoadingScreen>> f1391d;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.y, T] */
    public z() {
        this.f48859a = new MainScreen();
        this.f1389b = hc.a.B();
        this.f1390c = hc.a.B();
        this.f1391d = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MainScreen a() {
        MainScreen mainScreen = new MainScreen();
        mainScreen.g(((MainScreen) this.f48859a).getRequestStatus());
        mainScreen.f(((MainScreen) this.f48859a).getReceivedTicketRequestStatus());
        mainScreen.e(((MainScreen) this.f48859a).b());
        return mainScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(MainScreen mainScreen) {
        if (mainScreen.getRequestStatus() != null && (((MainScreen) this.f48859a).getRequestStatus() == null || !((MainScreen) this.f48859a).getRequestStatus().equals(mainScreen.getRequestStatus()))) {
            ((MainScreen) this.f48859a).g(mainScreen.getRequestStatus());
            this.f1389b.e(mainScreen.getRequestStatus());
        }
        if (mainScreen.getReceivedTicketRequestStatus() != null && (((MainScreen) this.f48859a).getReceivedTicketRequestStatus() == null || !((MainScreen) this.f48859a).getReceivedTicketRequestStatus().equals(mainScreen.getReceivedTicketRequestStatus()))) {
            ((MainScreen) this.f48859a).f(mainScreen.getReceivedTicketRequestStatus());
            this.f1390c.e(mainScreen.getReceivedTicketRequestStatus());
        }
        if (((MainScreen) this.f48859a).b() == null || !((MainScreen) this.f48859a).b().equals(mainScreen.b())) {
            ((MainScreen) this.f48859a).e(mainScreen.b());
            this.f1391d.e(mainScreen.b());
        }
    }
}
