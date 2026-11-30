package eq0;

/* JADX INFO: loaded from: classes11.dex */
abstract class j extends eq0.d {
    eq0.d a;

    static class a extends j {
        public a(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (org.jsoup.nodes.h hVar3 : hVar2.m0()) {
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
        public b(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE;
            return (hVar == hVar2 || (hVarE = hVar2.E()) == null || !this.a.a(hVar, hVarE)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.a);
        }
    }

    static class c extends j {
        public c(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarF0;
            return (hVar == hVar2 || (hVarF0 = hVar2.F0()) == null || !this.a.a(hVar, hVarF0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.a);
        }
    }

    static class d extends j {
        public d(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return !this.a.a(hVar, hVar2);
        }

        public String toString() {
            return String.format(":not%s", this.a);
        }
    }

    static class e extends j {
        public e(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarE = hVar2.E(); !this.a.a(hVar, hVarE); hVarE = hVarE.E()) {
                if (hVarE == hVar) {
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
        public f(eq0.d dVar) {
            this.a = dVar;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarF0 = hVar2.F0(); hVarF0 != null; hVarF0 = hVarF0.F0()) {
                if (this.a.a(hVar, hVarF0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.a);
        }
    }

    static class g extends eq0.d {
        g() {
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar == hVar2;
        }
    }

    j() {
    }
}
