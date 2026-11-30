package wg;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class c implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final List<ug.f> a;
    private final g<?> b;
    private final f.a c;
    private int d;
    private ug.f e;
    private List<ah.o<File, ?>> f;
    private int g;
    private volatile ah.o.a<?> h;
    private File i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean b() {
        return this.g < this.f.size();
    }

    @Override // wg.f
    public boolean a() {
        qh.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && b()) {
                    this.h = null;
                    while (!z && b()) {
                        List<ah.o<File, ?>> list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = list.get(i).a(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    qh.b.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= this.a.size()) {
                    qh.b.e();
                    return false;
                }
                ug.f fVar = this.a.get(this.d);
                File fileA = this.b.d().a(new d(fVar, this.b.p()));
                this.i = fileA;
                if (fileA != null) {
                    this.e = fVar;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            } catch (Throwable th2) {
                qh.b.e();
                throw th2;
            }
        }
    }

    @Override // wg.f
    public void cancel() {
        ah.o.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.c.b(this.e, obj, this.h.c, ug.a.DATA_DISK_CACHE, this.e);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Exception exc) {
        this.c.c(this.e, exc, this.h.c, ug.a.DATA_DISK_CACHE);
    }

    c(List<ug.f> list, g<?> gVar, f.a aVar) {
        this.d = -1;
        this.a = list;
        this.b = gVar;
        this.c = aVar;
    }
}
