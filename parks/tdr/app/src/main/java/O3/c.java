package O3;

import R3.l;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private N3.e f3592c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // O3.i
    public final void c(h hVar) {
        hVar.d(this.f3590a, this.f3591b);
    }

    @Override // O3.i
    public final void e(N3.e eVar) {
        this.f3592c = eVar;
    }

    @Override // O3.i
    public final N3.e h() {
        return this.f3592c;
    }

    public c(int i5, int i6) {
        if (l.v(i5, i6)) {
            this.f3590a = i5;
            this.f3591b = i6;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i5 + " and height: " + i6);
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
    }

    @Override // O3.i
    public final void a(h hVar) {
    }

    @Override // O3.i
    public void g(Drawable drawable) {
    }

    @Override // O3.i
    public void j(Drawable drawable) {
    }
}
