package mp0;

import io.jsonwebtoken.JwsHeader;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class h {
    private static hp0.a.C0027a a(sp0.b bVar, hp0.a aVar) {
        return (bVar == null || !"dir".equals(bVar.f(JwsHeader.ALGORITHM))) ? aVar.a() : aVar.b();
    }

    static String b(sp0.b bVar, hp0.a aVar) {
        return a(bVar, aVar).a();
    }

    static String c(sp0.b bVar, hp0.a aVar) {
        return a(bVar, aVar).d();
    }
}
