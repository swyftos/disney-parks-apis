package C3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface o<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p291w3.e f951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<p291w3.e> f952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f953c;

        public a(p291w3.e eVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(eVar, Collections.EMPTY_LIST, dVar);
        }

        public a(p291w3.e eVar, List<p291w3.e> list, com.bumptech.glide.load.data.d<Data> dVar) {
            this.f951a = (p291w3.e) Q3.k.d(eVar);
            this.f952b = (List) Q3.k.d(list);
            this.f953c = (com.bumptech.glide.load.data.d) Q3.k.d(dVar);
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i10, int i11, p291w3.h hVar);
}
