package eh;

import com.bumptech.glide.load.data.j;
import dh.g;
import dh.m;
import dh.n;
import dh.o;
import dh.r;
import java.io.InputStream;
import xg.h;

/* JADX INFO: loaded from: classes13.dex */
public class a implements n<g, InputStream> {
    public static final xg.g<Integer> b = xg.g.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    private final m<g, g> a;

    /* JADX INFO: renamed from: eh.a$a, reason: collision with other inner class name */
    public static class C0193a implements o<g, InputStream> {
        private final m<g, g> a = new m<>(500);

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<g, InputStream> c(r rVar) {
            return new a(this.a);
        }
    }

    public a(m<g, g> mVar) {
        this.a = mVar;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(g gVar, int i, int i2, h hVar) {
        m<g, g> mVar = this.a;
        if (mVar != null) {
            g gVarA = mVar.a(gVar, 0, 0);
            if (gVarA == null) {
                this.a.b(gVar, 0, 0, gVar);
            } else {
                gVar = gVarA;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) hVar.c(b)).intValue()));
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(g gVar) {
        return true;
    }
}
