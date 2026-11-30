package bo0;

import xn0.g;

/* JADX INFO: loaded from: classes31.dex */
public enum c implements yn0.b {
    INSTANCE,
    NEVER;

    public static void complete(xn0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onComplete();
    }

    public static void error(Throwable th, xn0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onError(th);
    }

    public void clear() {
    }

    @Override // yn0.b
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

    public static void complete(xn0.b<?> bVar) {
        bVar.a(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, xn0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onError(th);
    }

    public static void complete(xn0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onComplete();
    }

    public static void error(Throwable th, g<?> gVar) {
        gVar.a(INSTANCE);
        gVar.onError(th);
    }

    public static void error(Throwable th, xn0.b<?> bVar) {
        bVar.a(INSTANCE);
        bVar.onError(th);
    }
}
