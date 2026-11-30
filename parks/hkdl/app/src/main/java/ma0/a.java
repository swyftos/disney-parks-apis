package ma0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class a extends f {
    private final Typeface a;
    private final InterfaceC0013a b;
    private boolean c;

    /* JADX INFO: renamed from: ma0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0013a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0013a interfaceC0013a, Typeface typeface) {
        this.a = typeface;
        this.b = interfaceC0013a;
    }

    private void d(Typeface typeface) {
        if (this.c) {
            return;
        }
        this.b.a(typeface);
    }

    @Override // ma0.f
    public void a(int i) {
        d(this.a);
    }

    @Override // ma0.f
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.c = true;
    }
}
