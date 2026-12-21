package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p291w3.e> f25165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f25166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f25167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p291w3.e f25169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<C3.o<File, ?>> f25170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile C3.o.a<?> f25172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f25173i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f25171g < this.f25170f.size();
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f25167c.a(this.f25169e, exc, this.f25172h.f953c, p291w3.a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        C3.o.a<?> aVar = this.f25172h;
        if (aVar != null) {
            aVar.f953c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        R3.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f25170f != null && a()) {
                    this.f25172h = null;
                    while (!z10 && a()) {
                        List<C3.o<File, ?>> list = this.f25170f;
                        int i10 = this.f25171g;
                        this.f25171g = i10 + 1;
                        this.f25172h = list.get(i10).b(this.f25173i, this.f25166b.t(), this.f25166b.f(), this.f25166b.k());
                        if (this.f25172h != null && this.f25166b.u(this.f25172h.f953c.a())) {
                            this.f25172h.f953c.e(this.f25166b.l(), this);
                            z10 = true;
                        }
                    }
                    R3.b.e();
                    return z10;
                }
                int i11 = this.f25168d + 1;
                this.f25168d = i11;
                if (i11 >= this.f25165a.size()) {
                    R3.b.e();
                    return false;
                }
                p291w3.e eVar = this.f25165a.get(this.f25168d);
                File fileB = this.f25166b.d().b(new d(eVar, this.f25166b.p()));
                this.f25173i = fileB;
                if (fileB != null) {
                    this.f25169e = eVar;
                    this.f25170f = this.f25166b.j(fileB);
                    this.f25171g = 0;
                }
            } catch (Throwable th) {
                R3.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Object obj) {
        this.f25167c.b(this.f25169e, obj, this.f25172h.f953c, p291w3.a.DATA_DISK_CACHE, this.f25169e);
    }

    c(List<p291w3.e> list, g<?> gVar, f.a aVar) {
        this.f25168d = -1;
        this.f25165a = list;
        this.f25166b = gVar;
        this.f25167c = aVar;
    }
}
