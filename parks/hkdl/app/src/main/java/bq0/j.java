package bq0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class j extends bq0.d {
    bq0.d a;

    static class a extends j {
        public a(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (org.jsoup.nodes.h hVar3 : hVar2.r0()) {
                if (hVar3 != hVar2 && this.a.a(hVar2, hVar3)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.a);
        }
    }

    static class b extends j {
        public b(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH;
            return (hVar == hVar2 || (hVarH = hVar2.H()) == null || !this.a.a(hVar, hVarH)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.a);
        }
    }

    static class c extends j {
        public c(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarI0;
            return (hVar == hVar2 || (hVarI0 = hVar2.I0()) == null || !this.a.a(hVar, hVarI0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.a);
        }
    }

    static class d extends j {
        public d(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return !this.a.a(hVar, hVar2);
        }

        public String toString() {
            return String.format(":not%s", this.a);
        }
    }

    static class e extends j {
        public e(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarH = hVar2.H(); !this.a.a(hVar, hVarH); hVarH = hVarH.H()) {
                if (hVarH == hVar) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return String.format(":parent%s", this.a);
        }
    }

    static class f extends j {
        public f(bq0.d dVar) {
            this.a = dVar;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarI0 = hVar2.I0(); hVarI0 != null; hVarI0 = hVarI0.I0()) {
                if (this.a.a(hVar, hVarI0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.a);
        }
    }

    static class g extends bq0.d {
        g() {
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar == hVar2;
        }
    }

    j() {
    }
}
