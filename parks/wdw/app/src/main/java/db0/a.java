package db0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes30.dex */
public final class a extends f {
    private final Typeface a;
    private final InterfaceC0035a b;
    private boolean c;

    /* JADX INFO: renamed from: db0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0035a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0035a interfaceC0035a, Typeface typeface) {
        this.a = typeface;
        this.b = interfaceC0035a;
    }

    private void d(Typeface typeface) {
        if (this.c) {
            return;
        }
        this.b.a(typeface);
    }

    @Override // db0.f
    public void a(int i) {
        d(this.a);
    }

    @Override // db0.f
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.c = true;
    }
}
