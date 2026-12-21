package G;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: G.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C0817u<T> implements p146l0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p146l0.a<T> f2211a;

    public void a(p146l0.a<T> aVar) {
        this.f2211a = aVar;
    }

    @Override // p146l0.a
    public void accept(T t10) {
        C4448t.d(this.f2211a, "Listener is not set.");
        this.f2211a.accept(t10);
    }
}
