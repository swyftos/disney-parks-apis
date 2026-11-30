package p90;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m90.l;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a {
    private static final a e = new C0047a().b();
    private final f a;
    private final List<d> b;
    private final b c;
    private final String d;

    /* JADX INFO: renamed from: p90.a$a, reason: collision with other inner class name */
    public static final class C0047a {
        private f a = null;
        private List<d> b = new ArrayList();
        private b c = null;
        private String d = "";

        C0047a() {
        }

        public C0047a a(d dVar) {
            this.b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public C0047a c(String str) {
            this.d = str;
            return this;
        }

        public C0047a d(b bVar) {
            this.c = bVar;
            return this;
        }

        public C0047a e(f fVar) {
            this.a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.a = fVar;
        this.b = list;
        this.c = bVar;
        this.d = str;
    }

    public static C0047a e() {
        return new C0047a();
    }

    @oc0.d(tag = 4)
    public String a() {
        return this.d;
    }

    @oc0.d(tag = 3)
    public b b() {
        return this.c;
    }

    @oc0.d(tag = 2)
    public List<d> c() {
        return this.b;
    }

    @oc0.d(tag = 1)
    public f d() {
        return this.a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
