package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p116x3.e> f15687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f15688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f15689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p116x3.e f15691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<D3.o<File, ?>> f15692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile D3.o.a<?> f15694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f15695i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f15693g < this.f15692f.size();
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f15689c.b(this.f15691e, exc, this.f15694h.f734c, p116x3.a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        D3.o.a<?> aVar = this.f15694h;
        if (aVar != null) {
            aVar.f734c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        S3.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z4 = false;
                if (this.f15692f != null && a()) {
                    this.f15694h = null;
                    while (!z4 && a()) {
                        List<D3.o<File, ?>> list = this.f15692f;
                        int i5 = this.f15693g;
                        this.f15693g = i5 + 1;
                        this.f15694h = list.get(i5).a(this.f15695i, this.f15688b.t(), this.f15688b.f(), this.f15688b.k());
                        if (this.f15694h != null && this.f15688b.u(this.f15694h.f734c.a())) {
                            this.f15694h.f734c.e(this.f15688b.l(), this);
                            z4 = true;
                        }
                    }
                    S3.b.e();
                    return z4;
                }
                int i6 = this.f15690d + 1;
                this.f15690d = i6;
                if (i6 >= this.f15687a.size()) {
                    S3.b.e();
                    return false;
                }
                p116x3.e eVar = this.f15687a.get(this.f15690d);
                File fileA = this.f15688b.d().a(new d(eVar, this.f15688b.p()));
                this.f15695i = fileA;
                if (fileA != null) {
                    this.f15691e = eVar;
                    this.f15692f = this.f15688b.j(fileA);
                    this.f15693g = 0;
                }
            } catch (Throwable th) {
                S3.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f15689c.a(this.f15691e, obj, this.f15694h.f734c, p116x3.a.DATA_DISK_CACHE, this.f15691e);
    }

    c(List<p116x3.e> list, g<?> gVar, f.a aVar) {
        this.f15690d = -1;
        this.f15687a = list;
        this.f15688b = gVar;
        this.f15689c = aVar;
    }
}
