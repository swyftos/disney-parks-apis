package zg;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class w implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final f.a a;
    private final g<?> b;
    private int c;
    private int d = -1;
    private xg.f e;
    private List<dh.n<File, ?>> f;
    private int g;
    private volatile dh.n.a<?> h;
    private File i;
    private x j;

    w(g<?> gVar, f.a aVar) {
        this.b = gVar;
        this.a = aVar;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // zg.f
    public boolean b() {
        th.b.a("ResourceCacheGenerator.startNext");
        try {
            List<xg.f> listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                th.b.e();
                return false;
            }
            List<Class<?>> listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    th.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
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
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        th.b.e();
                        return false;
                    }
                    this.d = 0;
                }
                xg.f fVar = listC.get(this.c);
                Class<?> cls = listM.get(this.d);
                this.j = new x(this.b.b(), fVar, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File fileA = this.b.d().a(this.j);
                this.i = fileA;
                if (fileA != null) {
                    this.e = fVar;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            }
        } catch (Throwable th2) {
            th.b.e();
            throw th2;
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
        this.a.a(this.e, obj, this.h.c, xg.a.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Exception exc) {
        this.a.c(this.j, exc, this.h.c, xg.a.RESOURCE_DISK_CACHE);
    }
}
