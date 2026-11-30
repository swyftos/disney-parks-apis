package ey;

/* JADX INFO: loaded from: classes32.dex */
public final class i implements tk0.e<Integer> {
    private final e module;

    private i(e eVar) {
        this.module = eVar;
    }

    public static i a(e eVar) {
        return new i(eVar);
    }

    public static int c(e eVar) {
        return eVar.d();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c(this.module));
    }
}
