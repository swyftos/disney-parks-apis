package p136k4;

import W5.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p097h4.l;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f47115e = new C0436a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f47117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f47118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f47119d;

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0436a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f47120a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f47121b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f47122c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f47123d = "";

        C0436a() {
        }

        public C0436a a(d dVar) {
            this.f47121b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f47120a, Collections.unmodifiableList(this.f47121b), this.f47122c, this.f47123d);
        }

        public C0436a c(String str) {
            this.f47123d = str;
            return this;
        }

        public C0436a d(b bVar) {
            this.f47122c = bVar;
            return this;
        }

        public C0436a e(f fVar) {
            this.f47120a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f47116a = fVar;
        this.f47117b = list;
        this.f47118c = bVar;
        this.f47119d = str;
    }

    public static C0436a e() {
        return new C0436a();
    }

    @d(tag = 4)
    public String a() {
        return this.f47119d;
    }

    @d(tag = 3)
    public b b() {
        return this.f47118c;
    }

    @d(tag = 2)
    public List<d> c() {
        return this.f47117b;
    }

    @d(tag = 1)
    public f d() {
        return this.f47116a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
