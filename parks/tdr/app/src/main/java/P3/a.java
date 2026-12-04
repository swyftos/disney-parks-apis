package P3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements e<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3722c;

    /* JADX INFO: renamed from: P3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
    public static class C0042a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3724b;

        public C0042a() {
            this(300);
        }

        public a a() {
            return new a(this.f3723a, this.f3724b);
        }

        public C0042a(int i5) {
            this.f3723a = i5;
        }
    }

    protected a(int i5, boolean z4) {
        this.f3720a = i5;
        this.f3721b = z4;
    }

    private d<Drawable> b() {
        if (this.f3722c == null) {
            this.f3722c = new b(this.f3720a, this.f3721b);
        }
        return this.f3722c;
    }

    @Override // P3.e
    public d<Drawable> a(p116x3.a aVar, boolean z4) {
        return aVar == p116x3.a.MEMORY_CACHE ? c.b() : b();
    }
}
