package lm0;

import hm0.g;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum c implements im0.b {
    INSTANCE,
    NEVER;

    public static void complete(hm0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onComplete();
    }

    public static void error(Throwable th, hm0.d<?> dVar) {
        dVar.a(INSTANCE);
        dVar.onError(th);
    }

    public void clear() {
    }

    @Override // im0.b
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

    public static void complete(hm0.b<?> bVar) {
        bVar.a(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, hm0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onError(th);
    }

    public static void complete(hm0.a aVar) {
        aVar.a(INSTANCE);
        aVar.onComplete();
    }

    public static void error(Throwable th, g<?> gVar) {
        gVar.a(INSTANCE);
        gVar.onError(th);
    }

    public static void error(Throwable th, hm0.b<?> bVar) {
        bVar.a(INSTANCE);
        bVar.onError(th);
    }
}
