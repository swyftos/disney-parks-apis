package wm0;

import qm0.j;
import qm0.m;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public enum c implements tm0.b {
    INSTANCE,
    NEVER;

    public static void complete(j<?> jVar) {
        jVar.a(INSTANCE);
        jVar.onComplete();
    }

    public static void error(Throwable th, j<?> jVar) {
        jVar.a(INSTANCE);
        jVar.onError(th);
    }

    public void clear() {
    }

    @Override // tm0.b
    public void dispose() {
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() throws Exception {
        return null;
    }

    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(qm0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onComplete();
    }

    public static void error(Throwable th, qm0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onError(th);
    }

    public static void complete(qm0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onComplete();
    }

    public static void error(Throwable th, m<?> mVar) {
        mVar.a(INSTANCE);
        mVar.onError(th);
    }

    public static void error(Throwable th, qm0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onError(th);
    }
}
