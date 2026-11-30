package com.assaabloy.mobilekeys.api.internal.e;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d<TCallbackObject> implements Runnable {
    public final long a;
    public TCallbackObject b;
    public final h c;
    public boolean d;
    private final b<TCallbackObject> e;
    private final boolean f;

    public d(h hVar, b<TCallbackObject> bVar, long j) {
        this(hVar, bVar, j, false);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            this.e.c(this.b);
            if (this.f) {
                this.d = false;
            } else {
                this.c.c(this, this.a);
                this.d = true;
            }
        }
    }

    public d(h hVar, b<TCallbackObject> bVar, long j, boolean z) {
        this.c = hVar;
        this.a = j;
        this.e = bVar;
        this.f = z;
        this.d = false;
    }
}
