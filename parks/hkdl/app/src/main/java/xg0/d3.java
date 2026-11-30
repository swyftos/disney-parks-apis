package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class d3 {
    public final int a;
    public final e b;
    public final h6[] c;
    public int d = -1;

    public d3(e eVar, int i) {
        this.b = eVar;
        this.c = new h6[i];
        this.a = i - 1;
    }

    public synchronized h6 a() {
        h6 h6VarA;
        try {
            int i = this.d;
            if (i == -1) {
                h6VarA = this.b.a();
            } else {
                h6 h6Var = this.c[i];
                this.d = i - 1;
                h6VarA = h6Var;
            }
            h6VarA.c();
        } catch (Throwable th) {
            throw th;
        }
        return h6VarA;
    }
}
