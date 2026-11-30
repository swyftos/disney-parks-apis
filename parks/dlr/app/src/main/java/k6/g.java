package k6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class g extends k6.a {
    public long b;
    public int c;
    public boolean d;

    public interface a<S extends g> {
        void a(S s);
    }

    @Override // k6.a
    public void c() {
        super.c();
        this.b = 0L;
        this.c = 0;
        this.d = false;
    }

    public abstract void l();
}
