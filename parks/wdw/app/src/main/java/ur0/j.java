package ur0;

/* JADX INFO: loaded from: classes10.dex */
abstract class j extends ur0.d {
    ur0.d a;

    static class a extends j {
        public a(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (org.jsoup.nodes.h hVar3 : hVar2.k0()) {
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
        public b(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarD;
            return (hVar == hVar2 || (hVarD = hVar2.D()) == null || !this.a.a(hVar, hVarD)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.a);
        }
    }

    static class c extends j {
        public c(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarB0;
            return (hVar == hVar2 || (hVarB0 = hVar2.B0()) == null || !this.a.a(hVar, hVarB0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.a);
        }
    }

    static class d extends j {
        public d(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return !this.a.a(hVar, hVar2);
        }

        public String toString() {
            return String.format(":not%s", this.a);
        }
    }

    static class e extends j {
        public e(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarD = hVar2.D(); !this.a.a(hVar, hVarD); hVarD = hVarD.D()) {
                if (hVarD == hVar) {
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
        public f(ur0.d dVar) {
            this.a = dVar;
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar == hVar2) {
                return false;
            }
            for (org.jsoup.nodes.h hVarB0 = hVar2.B0(); hVarB0 != null; hVarB0 = hVarB0.B0()) {
                if (this.a.a(hVar, hVarB0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.a);
        }
    }

    static class g extends ur0.d {
        g() {
        }

        @Override // ur0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar == hVar2;
        }
    }

    j() {
    }
}
