package dh;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public interface n<Model, Data> {

    public static class a<Data> {
        public final xg.f a;
        public final List<xg.f> b;
        public final com.bumptech.glide.load.data.d<Data> c;

        public a(xg.f fVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(xg.f fVar, List<xg.f> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.a = (xg.f) sh.k.d(fVar);
            this.b = (List) sh.k.d(list);
            this.c = (com.bumptech.glide.load.data.d) sh.k.d(dVar);
        }
    }

    a<Data> a(Model model, int i, int i2, xg.h hVar);

    boolean b(Model model);
}
