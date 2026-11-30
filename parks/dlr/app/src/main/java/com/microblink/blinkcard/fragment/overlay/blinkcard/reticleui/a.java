package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class a implements df0.c {
    private final ye0.a a;
    private final df0.d b;
    private final long c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public a(ye0.a aVar, df0.d dVar, long j) {
        this.a = aVar;
        this.b = dVar;
        this.c = j;
        dVar.b(this);
    }

    @Override // df0.c
    public void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        this.b.c(this.a.j());
    }

    @Override // df0.c
    public void b() {
        this.a.p();
        this.b.d(this.c, false);
    }

    @Override // df0.c
    public void c() {
        this.a.o();
        this.b.a();
    }

    @Override // df0.c
    public void d() {
        this.a.p();
        this.b.d(this.c, false);
    }
}
