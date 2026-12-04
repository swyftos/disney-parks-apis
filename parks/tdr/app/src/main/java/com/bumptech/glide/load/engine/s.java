package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class s implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f15864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f15865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15867d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p116x3.e f15868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<D3.o<File, ?>> f15869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile D3.o.a<?> f15871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f15872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t f15873j;

    s(g<?> gVar, f.a aVar) {
        this.f15865b = gVar;
        this.f15864a = aVar;
    }

    private boolean a() {
        return this.f15870g < this.f15869f.size();
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f15864a.b(this.f15873j, exc, this.f15871h.f734c, p116x3.a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        D3.o.a<?> aVar = this.f15871h;
        if (aVar != null) {
            aVar.f734c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        S3.b.a("ResourceCacheGenerator.startNext");
        try {
            List<p116x3.e> listC = this.f15865b.c();
            boolean z4 = false;
            if (listC.isEmpty()) {
                S3.b.e();
                return false;
            }
            List<Class<?>> listM = this.f15865b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f15865b.r())) {
                    S3.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f15865b.i() + " to " + this.f15865b.r());
            }
            while (true) {
                if (this.f15869f != null && a()) {
                    this.f15871h = null;
                    while (!z4 && a()) {
                        List<D3.o<File, ?>> list = this.f15869f;
                        int i5 = this.f15870g;
                        this.f15870g = i5 + 1;
                        this.f15871h = list.get(i5).a(this.f15872i, this.f15865b.t(), this.f15865b.f(), this.f15865b.k());
                        if (this.f15871h != null && this.f15865b.u(this.f15871h.f734c.a())) {
                            this.f15871h.f734c.e(this.f15865b.l(), this);
                            z4 = true;
                        }
                    }
                    S3.b.e();
                    return z4;
                }
                int i6 = this.f15867d + 1;
                this.f15867d = i6;
                if (i6 >= listM.size()) {
                    int i7 = this.f15866c + 1;
                    this.f15866c = i7;
                    if (i7 >= listC.size()) {
                        S3.b.e();
                        return false;
                    }
                    this.f15867d = 0;
                }
                p116x3.e eVar = listC.get(this.f15866c);
                Class<?> cls = listM.get(this.f15867d);
                this.f15873j = new t(this.f15865b.b(), eVar, this.f15865b.p(), this.f15865b.t(), this.f15865b.f(), this.f15865b.s(cls), cls, this.f15865b.k());
                File fileA = this.f15865b.d().a(this.f15873j);
                this.f15872i = fileA;
                if (fileA != null) {
                    this.f15868e = eVar;
                    this.f15869f = this.f15865b.j(fileA);
                    this.f15870g = 0;
                }
            }
        } catch (Throwable th) {
            S3.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f15864a.a(this.f15868e, obj, this.f15871h.f734c, p116x3.a.RESOURCE_DISK_CACHE, this.f15873j);
    }
}
