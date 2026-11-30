package zu;

import com.google.gson.Gson;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class r implements tk0.e<Gson> {
    private final n module;

    private r(n nVar) {
        this.module = nVar;
    }

    public static r a(n nVar) {
        return new r(nVar);
    }

    public static Gson c(n nVar) {
        return (Gson) tk0.i.e(nVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Gson get() {
        return c(this.module);
    }
}
