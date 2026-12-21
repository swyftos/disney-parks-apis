package C8;

import L7.EnumC1451l;
import java.util.List;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassDetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0751j extends p178n7.a<FastPassDetailScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends R7.a>> f1272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<R7.c> f1273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<EnumC1451l> f1274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<A8.a<FastPassDetailScreen>> f1275f;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.i, T] */
    public C0751j() {
        this.f48859a = new FastPassDetailScreen();
        this.f1271b = hc.a.B();
        this.f1272c = hc.a.B();
        this.f1273d = hc.a.B();
        this.f1274e = hc.a.B();
        this.f1275f = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public FastPassDetailScreen a() {
        FastPassDetailScreen fastPassDetailScreen = new FastPassDetailScreen();
        fastPassDetailScreen.a(((FastPassDetailScreen) this.f48859a).getRequestStatus());
        fastPassDetailScreen.j(((FastPassDetailScreen) this.f48859a).f());
        fastPassDetailScreen.i(((FastPassDetailScreen) this.f48859a).getFastPassInfo());
        fastPassDetailScreen.h(((FastPassDetailScreen) this.f48859a).getFastPassFacilityCategory());
        fastPassDetailScreen.g(((FastPassDetailScreen) this.f48859a).b());
        return fastPassDetailScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(FastPassDetailScreen fastPassDetailScreen) {
        if (fastPassDetailScreen.getRequestStatus() != null && (((FastPassDetailScreen) this.f48859a).getRequestStatus() == null || !((FastPassDetailScreen) this.f48859a).getRequestStatus().equals(fastPassDetailScreen.getRequestStatus()))) {
            ((FastPassDetailScreen) this.f48859a).a(fastPassDetailScreen.getRequestStatus());
            this.f1271b.e(fastPassDetailScreen.getRequestStatus());
        }
        if (fastPassDetailScreen.f() != null && (((FastPassDetailScreen) this.f48859a).f() == null || !((FastPassDetailScreen) this.f48859a).f().equals(fastPassDetailScreen.f()))) {
            ((FastPassDetailScreen) this.f48859a).j(fastPassDetailScreen.f());
            this.f1272c.e(fastPassDetailScreen.f());
        }
        if (fastPassDetailScreen.getFastPassInfo() != null && (((FastPassDetailScreen) this.f48859a).getFastPassInfo() == null || !((FastPassDetailScreen) this.f48859a).getFastPassInfo().equals(fastPassDetailScreen.getFastPassInfo()))) {
            ((FastPassDetailScreen) this.f48859a).i(fastPassDetailScreen.getFastPassInfo());
            this.f1273d.e(fastPassDetailScreen.getFastPassInfo());
        }
        if (fastPassDetailScreen.getFastPassFacilityCategory() != null && (((FastPassDetailScreen) this.f48859a).getFastPassFacilityCategory() == null || !((FastPassDetailScreen) this.f48859a).getFastPassFacilityCategory().equals(fastPassDetailScreen.getFastPassFacilityCategory()))) {
            ((FastPassDetailScreen) this.f48859a).h(fastPassDetailScreen.getFastPassFacilityCategory());
            this.f1274e.e(fastPassDetailScreen.getFastPassFacilityCategory());
        }
        if (((FastPassDetailScreen) this.f48859a).b() == null || !((FastPassDetailScreen) this.f48859a).b().equals(fastPassDetailScreen.b())) {
            ((FastPassDetailScreen) this.f48859a).g(fastPassDetailScreen.b());
            this.f1275f.e(fastPassDetailScreen.b());
        }
    }
}
