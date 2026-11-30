package df0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class x extends w {
    private final int a;
    private final n b;

    public x(int i, n nVar) {
        super("Server returned HTTP error " + i);
        this.a = i;
        this.b = nVar;
    }

    public int a() {
        return this.a;
    }

    public n b() {
        return this.b;
    }
}
