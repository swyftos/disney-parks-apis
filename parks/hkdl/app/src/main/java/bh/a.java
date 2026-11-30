package bh;

import ah.h;
import ah.n;
import ah.o;
import ah.p;
import ah.s;
import com.bumptech.glide.load.data.j;
import java.io.InputStream;
import ug.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements o<h, InputStream> {
    public static final ug.h<Integer> b = ug.h.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    private final n<h, h> a;

    /* JADX INFO: renamed from: bh.a$a, reason: collision with other inner class name */
    public static class C0061a implements p<h, InputStream> {
        private final n<h, h> a = new n<>(500);

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<h, InputStream> e(s sVar) {
            return new a(this.a);
        }
    }

    public a(n<h, h> nVar) {
        this.a = nVar;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(h hVar, int i, int i2, i iVar) {
        n<h, h> nVar = this.a;
        if (nVar != null) {
            h hVarA = nVar.a(hVar, 0, 0);
            if (hVarA == null) {
                this.a.b(hVar, 0, 0, hVar);
            } else {
                hVar = hVarA;
            }
        }
        return new o.a<>(hVar, new j(hVar, ((Integer) iVar.c(b)).intValue()));
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(h hVar) {
        return true;
    }
}
