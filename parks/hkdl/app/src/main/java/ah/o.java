package ah;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface o<Model, Data> {

    public static class a<Data> {
        public final ug.f a;
        public final List<ug.f> b;
        public final com.bumptech.glide.load.data.d<Data> c;

        public a(ug.f fVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(ug.f fVar, List<ug.f> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.a = (ug.f) ph.k.e(fVar);
            this.b = (List) ph.k.e(list);
            this.c = (com.bumptech.glide.load.data.d) ph.k.e(dVar);
        }
    }

    a<Data> a(Model model, int i, int i2, ug.i iVar);

    boolean b(Model model);
}
