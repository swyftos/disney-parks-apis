package qh;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes13.dex */
public class a implements e<Drawable> {
    private final int a;
    private final boolean b;
    private b c;

    /* JADX INFO: renamed from: qh.a$a, reason: collision with other inner class name */
    public static class C0292a {
        private final int a;
        private boolean b;

        public C0292a() {
            this(300);
        }

        public a a() {
            return new a(this.a, this.b);
        }

        public C0292a(int i) {
            this.a = i;
        }
    }

    protected a(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    private d<Drawable> b() {
        if (this.c == null) {
            this.c = new b(this.a, this.b);
        }
        return this.c;
    }

    @Override // qh.e
    public d<Drawable> a(xg.a aVar, boolean z) {
        return aVar == xg.a.MEMORY_CACHE ? c.b() : b();
    }
}
