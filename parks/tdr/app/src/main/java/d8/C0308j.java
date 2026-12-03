package D8;

import java.util.List;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassDetailScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0308j extends r7.a<FastPassDetailScreen> {
    public final hc.a<RequestStatus> b;
    public final hc.a<List<? extends U7.a>> c;
    public final hc.a<U7.c> d;
    public final hc.a<O7.l> e;
    public final hc.a<B8.a<FastPassDetailScreen>> f;

    public C0308j() {
        ((r7.a) this).a = new FastPassDetailScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public FastPassDetailScreen a() {
        FastPassDetailScreen fastPassDetailScreen = new FastPassDetailScreen();
        fastPassDetailScreen.a(((FastPassDetailScreen) ((r7.a) this).a).getRequestStatus());
        fastPassDetailScreen.j(((FastPassDetailScreen) ((r7.a) this).a).f());
        fastPassDetailScreen.i(((FastPassDetailScreen) ((r7.a) this).a).getFastPassInfo());
        fastPassDetailScreen.h(((FastPassDetailScreen) ((r7.a) this).a).getFastPassFacilityCategory());
        fastPassDetailScreen.g(((FastPassDetailScreen) ((r7.a) this).a).b());
        return fastPassDetailScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(FastPassDetailScreen fastPassDetailScreen) {
        if (fastPassDetailScreen.getRequestStatus() != null && (((FastPassDetailScreen) ((r7.a) this).a).getRequestStatus() == null || !((FastPassDetailScreen) ((r7.a) this).a).getRequestStatus().equals(fastPassDetailScreen.getRequestStatus()))) {
            ((FastPassDetailScreen) ((r7.a) this).a).a(fastPassDetailScreen.getRequestStatus());
            this.b.e(fastPassDetailScreen.getRequestStatus());
        }
        if (fastPassDetailScreen.f() != null && (((FastPassDetailScreen) ((r7.a) this).a).f() == null || !((FastPassDetailScreen) ((r7.a) this).a).f().equals(fastPassDetailScreen.f()))) {
            ((FastPassDetailScreen) ((r7.a) this).a).j(fastPassDetailScreen.f());
            this.c.e(fastPassDetailScreen.f());
        }
        if (fastPassDetailScreen.getFastPassInfo() != null && (((FastPassDetailScreen) ((r7.a) this).a).getFastPassInfo() == null || !((FastPassDetailScreen) ((r7.a) this).a).getFastPassInfo().equals(fastPassDetailScreen.getFastPassInfo()))) {
            ((FastPassDetailScreen) ((r7.a) this).a).i(fastPassDetailScreen.getFastPassInfo());
            this.d.e(fastPassDetailScreen.getFastPassInfo());
        }
        if (fastPassDetailScreen.getFastPassFacilityCategory() != null && (((FastPassDetailScreen) ((r7.a) this).a).getFastPassFacilityCategory() == null || !((FastPassDetailScreen) ((r7.a) this).a).getFastPassFacilityCategory().equals(fastPassDetailScreen.getFastPassFacilityCategory()))) {
            ((FastPassDetailScreen) ((r7.a) this).a).h(fastPassDetailScreen.getFastPassFacilityCategory());
            this.e.e(fastPassDetailScreen.getFastPassFacilityCategory());
        }
        if (((FastPassDetailScreen) ((r7.a) this).a).b() == null || !((FastPassDetailScreen) ((r7.a) this).a).b().equals(fastPassDetailScreen.b())) {
            ((FastPassDetailScreen) ((r7.a) this).a).g(fastPassDetailScreen.b());
            this.f.e(fastPassDetailScreen.b());
        }
    }
}
