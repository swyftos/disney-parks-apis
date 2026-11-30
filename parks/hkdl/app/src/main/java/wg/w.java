package wg;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class w implements f, com.bumptech.glide.load.data.d.a<Object> {
    private final f.a a;
    private final g<?> b;
    private int c;
    private int d = -1;
    private ug.f e;
    private List<ah.o<File, ?>> f;
    private int g;
    private volatile ah.o.a<?> h;
    private File i;
    private x j;

    w(g<?> gVar, f.a aVar) {
        this.b = gVar;
        this.a = aVar;
    }

    private boolean b() {
        return this.g < this.f.size();
    }

    @Override // wg.f
    public boolean a() {
        qh.b.a("ResourceCacheGenerator.startNext");
        try {
            List<ug.f> listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                qh.b.e();
                return false;
            }
            List<Class<?>> listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    qh.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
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
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        qh.b.e();
                        return false;
                    }
                    this.d = 0;
                }
                ug.f fVar = listC.get(this.c);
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
            qh.b.e();
            throw th2;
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
        this.a.b(this.e, obj, this.h.c, ug.a.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void f(Exception exc) {
        this.a.c(this.j, exc, this.h.c, ug.a.RESOURCE_DISK_CACHE);
    }
}
