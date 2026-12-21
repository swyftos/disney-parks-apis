package N3;

import Q3.l;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private M3.e f9230c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // N3.i
    public final void a(M3.e eVar) {
        this.f9230c = eVar;
    }

    @Override // N3.i
    public final M3.e f() {
        return this.f9230c;
    }

    @Override // N3.i
    public final void h(h hVar) {
        hVar.e(this.f9228a, this.f9229b);
    }

    public c(int i10, int i11) {
        if (l.v(i10, i11)) {
            this.f9228a = i10;
            this.f9229b = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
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

    @Override // N3.i
    public void e(Drawable drawable) {
    }

    @Override // N3.i
    public void j(Drawable drawable) {
    }

    @Override // N3.i
    public final void k(h hVar) {
    }
}
