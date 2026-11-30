package bq0;

import org.jsoup.nodes.m;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {

    /* JADX INFO: renamed from: bq0.a$a, reason: collision with other inner class name */
    private static class C0010a implements g {
        private final org.jsoup.nodes.h a;
        private final c b;
        private final d c;

        C0010a(org.jsoup.nodes.h hVar, c cVar, d dVar) {
            this.a = hVar;
            this.b = cVar;
            this.c = dVar;
        }

        @Override // bq0.g
        public void a(m mVar, int i) {
        }

        @Override // bq0.g
        public void b(m mVar, int i) {
            if (mVar instanceof org.jsoup.nodes.h) {
                org.jsoup.nodes.h hVar = (org.jsoup.nodes.h) mVar;
                if (this.c.a(this.a, hVar)) {
                    this.b.add(hVar);
                }
            }
        }
    }

    private static class b implements e {
        private final org.jsoup.nodes.h a;
        private org.jsoup.nodes.h b = null;
        private final d c;

        b(org.jsoup.nodes.h hVar, d dVar) {
            this.a = hVar;
            this.c = dVar;
        }

        @Override // bq0.e
        public e.a a(m mVar, int i) {
            return e.a.CONTINUE;
        }

        @Override // bq0.e
        public e.a b(m mVar, int i) {
            if (mVar instanceof org.jsoup.nodes.h) {
                org.jsoup.nodes.h hVar = (org.jsoup.nodes.h) mVar;
                if (this.c.a(this.a, hVar)) {
                    this.b = hVar;
                    return e.a.STOP;
                }
            }
            return e.a.CONTINUE;
        }
    }

    public static c a(d dVar, org.jsoup.nodes.h hVar) {
        c cVar = new c();
        f.b(new C0010a(hVar, cVar, dVar), hVar);
        return cVar;
    }

    public static org.jsoup.nodes.h b(d dVar, org.jsoup.nodes.h hVar) {
        b bVar = new b(hVar, dVar);
        f.a(bVar, hVar);
        return bVar.b;
    }
}
