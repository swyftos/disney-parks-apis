package zg;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final List<xg.f> a;
    private final g<?> b;
    private final f.a c;
    private int d;
    private xg.f e;
    private List<dh.n<File, ?>> f;
    private int g;
    private volatile dh.n.a<?> h;
    private File i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // zg.f
    public boolean b() {
        th.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && a()) {
                    this.h = null;
                    while (!z && a()) {
                        List<dh.n<File, ?>> list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = list.get(i).a(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    th.b.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= this.a.size()) {
                    th.b.e();
                    return false;
                }
                xg.f fVar = this.a.get(this.d);
                File fileA = this.b.d().a(new d(fVar, this.b.p()));
                this.i = fileA;
                if (fileA != null) {
                    this.e = fVar;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            } catch (Throwable th2) {
                th.b.e();
                throw th2;
            }
        }
    }

    @Override // zg.f
    public void cancel() {
        dh.n.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.c.a(this.e, obj, this.h.c, xg.a.DATA_DISK_CACHE, this.e);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Exception exc) {
        this.c.c(this.e, exc, this.h.c, xg.a.DATA_DISK_CACHE);
    }

    c(List<xg.f> list, g<?> gVar, f.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = gVar;
        this.c = aVar;
    }
}
