package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class a implements lg0.c {
    private final gg0.a a;
    private final lg0.d b;
    private final long c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public a(gg0.a aVar, lg0.d dVar, long j) {
        this.a = aVar;
        this.b = dVar;
        this.c = j;
        dVar.c(this);
    }

    @Override // lg0.c
    public void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        this.b.b(this.a.j());
    }

    @Override // lg0.c
    public void b() {
        this.a.p();
        this.b.d(this.c, false);
    }

    @Override // lg0.c
    public void c() {
        this.a.o();
        this.b.a();
    }

    @Override // lg0.c
    public void d() {
        this.a.p();
        this.b.d(this.c, false);
    }
}
