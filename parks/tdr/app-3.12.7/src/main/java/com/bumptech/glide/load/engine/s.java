package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class s implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f25342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f25343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25345d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p291w3.e f25346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<C3.o<File, ?>> f25347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile C3.o.a<?> f25349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f25350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t f25351j;

    s(g<?> gVar, f.a aVar) {
        this.f25343b = gVar;
        this.f25342a = aVar;
    }

    private boolean a() {
        return this.f25348g < this.f25347f.size();
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f25342a.a(this.f25351j, exc, this.f25349h.f953c, p291w3.a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        C3.o.a<?> aVar = this.f25349h;
        if (aVar != null) {
            aVar.f953c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        R3.b.a("ResourceCacheGenerator.startNext");
        try {
            List<p291w3.e> listC = this.f25343b.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                R3.b.e();
                return false;
            }
            List<Class<?>> listM = this.f25343b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f25343b.r())) {
                    R3.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f25343b.i() + " to " + this.f25343b.r());
            }
            while (true) {
                if (this.f25347f != null && a()) {
                    this.f25349h = null;
                    while (!z10 && a()) {
                        List<C3.o<File, ?>> list = this.f25347f;
                        int i10 = this.f25348g;
                        this.f25348g = i10 + 1;
                        this.f25349h = list.get(i10).b(this.f25350i, this.f25343b.t(), this.f25343b.f(), this.f25343b.k());
                        if (this.f25349h != null && this.f25343b.u(this.f25349h.f953c.a())) {
                            this.f25349h.f953c.e(this.f25343b.l(), this);
                            z10 = true;
                        }
                    }
                    R3.b.e();
                    return z10;
                }
                int i11 = this.f25345d + 1;
                this.f25345d = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f25344c + 1;
                    this.f25344c = i12;
                    if (i12 >= listC.size()) {
                        R3.b.e();
                        return false;
                    }
                    this.f25345d = 0;
                }
                p291w3.e eVar = listC.get(this.f25344c);
                Class<?> cls = listM.get(this.f25345d);
                this.f25351j = new t(this.f25343b.b(), eVar, this.f25343b.p(), this.f25343b.t(), this.f25343b.f(), this.f25343b.s(cls), cls, this.f25343b.k());
                File fileB = this.f25343b.d().b(this.f25351j);
                this.f25350i = fileB;
                if (fileB != null) {
                    this.f25346e = eVar;
                    this.f25347f = this.f25343b.j(fileB);
                    this.f25348g = 0;
                }
            }
        } catch (Throwable th) {
            R3.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f25342a.b(this.f25346e, obj, this.f25349h.f953c, p291w3.a.RESOURCE_DISK_CACHE, this.f25351j);
    }
}
