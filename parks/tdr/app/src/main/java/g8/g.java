package G8;

import D8.C;
import D8.LocationState;
import p066w8.q;
import p070x8.C1722e;
import p070x8.C1830s1;
import p070x8.R2;

/* JADX INFO: compiled from: RequestWorker_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {
    public static void a(f fVar, C1722e c1722e) {
        fVar.baseActionCreator = c1722e;
    }

    public static void b(f fVar, p066w8.d dVar) {
        fVar.dispatcher = dVar;
    }

    public static void c(f fVar, C1830s1 c1830s1) {
        fVar.locationActionCreator = c1830s1;
    }

    public static void d(f fVar, q<LocationState> qVar) {
        fVar.locationDispatcher = qVar;
    }

    public static void e(f fVar, R2 r2) {
        fVar.newsActionCreator = r2;
    }

    public static void f(f fVar, q<C> qVar) {
        fVar.newsDispatcher = qVar;
    }
}
