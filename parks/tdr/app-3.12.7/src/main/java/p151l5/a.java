package p151l5;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f47425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0443a f47426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f47427c;

    /* JADX INFO: renamed from: l5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0443a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0443a interfaceC0443a, Typeface typeface) {
        this.f47425a = typeface;
        this.f47426b = interfaceC0443a;
    }

    private void d(Typeface typeface) {
        if (this.f47427c) {
            return;
        }
        this.f47426b.a(typeface);
    }

    @Override // p151l5.f
    public void a(int i10) {
        d(this.f47425a);
    }

    @Override // p151l5.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f47427c = true;
    }
}
