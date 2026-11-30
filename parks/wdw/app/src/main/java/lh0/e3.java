package lh0;

/* JADX INFO: loaded from: classes3.dex */
public class e3 {
    public final int a;
    public final e b;
    public final i6[] c;
    public int d = -1;

    public e3(e eVar, int i) {
        this.b = eVar;
        this.c = new i6[i];
        this.a = i - 1;
    }

    public synchronized i6 a() {
        i6 i6VarA;
        try {
            int i = this.d;
            if (i == -1) {
                i6VarA = this.b.a();
            } else {
                i6 i6Var = this.c[i];
                this.d = i - 1;
                i6VarA = i6Var;
            }
            i6VarA.c();
        } catch (Throwable th) {
            throw th;
        }
        return i6VarA;
    }
}
