package v90;

import android.graphics.Typeface;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class a extends f {
    private final Typeface a;
    private final InterfaceC0023a b;
    private boolean c;

    /* JADX INFO: renamed from: v90.a$a, reason: collision with other inner class name */
    public interface InterfaceC0023a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0023a interfaceC0023a, Typeface typeface) {
        this.a = typeface;
        this.b = interfaceC0023a;
    }

    private void d(Typeface typeface) {
        if (this.c) {
            return;
        }
        this.b.a(typeface);
    }

    @Override // v90.f
    public void a(int i) {
        d(this.a);
    }

    @Override // v90.f
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.c = true;
    }
}
