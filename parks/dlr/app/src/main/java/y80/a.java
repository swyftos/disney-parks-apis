package y80;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v80.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class a {
    private static final a e = new C0015a().b();
    private final f a;
    private final List<d> b;
    private final b c;
    private final String d;

    /* JADX INFO: renamed from: y80.a$a, reason: collision with other inner class name */
    public static final class C0015a {
        private f a = null;
        private List<d> b = new ArrayList();
        private b c = null;
        private String d = "";

        C0015a() {
        }

        public C0015a a(d dVar) {
            this.b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public C0015a c(String str) {
            this.d = str;
            return this;
        }

        public C0015a d(b bVar) {
            this.c = bVar;
            return this;
        }

        public C0015a e(f fVar) {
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

    public static C0015a e() {
        return new C0015a();
    }

    @nb0.d(tag = 4)
    public String a() {
        return this.d;
    }

    @nb0.d(tag = 3)
    public b b() {
        return this.c;
    }

    @nb0.d(tag = 2)
    public List<d> c() {
        return this.b;
    }

    @nb0.d(tag = 1)
    public f d() {
        return this.a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
