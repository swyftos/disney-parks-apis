package O3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements e<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f9463c;

    /* JADX INFO: renamed from: O3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
    public static class C0097a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9465b;

        public C0097a() {
            this(300);
        }

        public a a() {
            return new a(this.f9464a, this.f9465b);
        }

        public C0097a(int i10) {
            this.f9464a = i10;
        }
    }

    protected a(int i10, boolean z10) {
        this.f9461a = i10;
        this.f9462b = z10;
    }

    private d<Drawable> b() {
        if (this.f9463c == null) {
            this.f9463c = new b(this.f9461a, this.f9462b);
        }
        return this.f9463c;
    }

    @Override // O3.e
    public d<Drawable> a(p291w3.a aVar, boolean z10) {
        return aVar == p291w3.a.MEMORY_CACHE ? c.b() : b();
    }
}
