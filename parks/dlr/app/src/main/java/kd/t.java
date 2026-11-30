package kd;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class t implements r {
    private final i a;

    public t(String str) {
        this.a = new i(str);
    }

    @Override // kd.r
    public String a(x xVar, a0 a0Var) {
        Object objA = this.a.a(xVar, a0Var);
        return objA != null ? objA.toString() : "";
    }

    public i b() {
        return this.a;
    }
}
