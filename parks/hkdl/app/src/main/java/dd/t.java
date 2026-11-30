package dd;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class t implements r {
    private final i a;

    public t(String str) {
        this.a = new i(str);
    }

    @Override // dd.r
    public String a(x xVar, a0 a0Var) {
        Object objA = this.a.a(xVar, a0Var);
        return objA != null ? objA.toString() : "";
    }

    public i b() {
        return this.a;
    }
}
