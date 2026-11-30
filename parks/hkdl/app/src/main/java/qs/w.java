package qs;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w implements dl0.e<v> {
    private final dl0.j<List<x>> strategiesProvider;

    private w(dl0.j<List<x>> jVar) {
        this.strategiesProvider = jVar;
    }

    public static w a(dl0.j<List<x>> jVar) {
        return new w(jVar);
    }

    public static v c(List<x> list) {
        return new v(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((List) this.strategiesProvider.get());
    }
}
