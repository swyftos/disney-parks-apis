package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a implements xf0.c {
    private final sf0.a a;
    private final xf0.d b;
    private final long c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public a(sf0.a aVar, xf0.d dVar, long j) {
        this.a = aVar;
        this.b = dVar;
        this.c = j;
        dVar.c(this);
    }

    @Override // xf0.c
    public void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        this.b.b(this.a.j());
    }

    @Override // xf0.c
    public void b() {
        this.a.p();
        this.b.d(this.c, false);
    }

    @Override // xf0.c
    public void c() {
        this.a.o();
        this.b.a();
    }

    @Override // xf0.c
    public void d() {
        this.a.p();
        this.b.d(this.c, false);
    }
}
