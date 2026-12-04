package D3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface o<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p116x3.e f732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<p116x3.e> f733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f734c;

        public a(p116x3.e eVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(eVar, Collections.EMPTY_LIST, dVar);
        }

        public a(p116x3.e eVar, List<p116x3.e> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.f732a = (p116x3.e) R3.k.d(eVar);
            this.f733b = (List) R3.k.d(list);
            this.f734c = (com.bumptech.glide.load.data.d) R3.k.d(dVar);
        }
    }

    a<Data> a(Model model, int i5, int i6, p116x3.h hVar);

    boolean b(Model model);
}
