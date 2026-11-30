package df0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class e {

    class a extends e {
        a() {
        }

        @Override // df0.e
        public c b(w wVar) {
            return new c(b.THROW, null);
        }
    }

    public enum b {
        THROW,
        CONTINUE
    }

    public static class c {
        private final b a;
        private final e b;

        public c(b bVar, e eVar) {
            this.a = bVar;
            this.b = eVar;
        }

        public b a() {
            return this.a;
        }

        public e b() {
            return this.b;
        }
    }

    public static e a() {
        return new a();
    }

    public abstract c b(w wVar);
}
