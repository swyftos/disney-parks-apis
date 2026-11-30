package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j3 extends ThreadLocal {
    public final /* synthetic */ r4 a;

    public j3(r4 r4Var) {
        this.a = r4Var;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        fb fbVar = new fb(this.a.a.invoke());
        this.a.c.put(Long.valueOf(Thread.currentThread().getId()), fbVar);
        return fbVar;
    }
}
