package G;

/* JADX INFO: renamed from: G.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0363u<T> implements p062m0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p062m0.a<T> f1070a;

    public void a(p062m0.a<T> aVar) {
        this.f1070a = aVar;
    }

    @Override // p062m0.a
    public void accept(T t5) {
        kotlin.jvm.internal.t.d(this.f1070a, "Listener is not set.");
        this.f1070a.accept(t5);
    }
}
