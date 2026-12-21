package Xb;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class g {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Functions.java */
    static class a<R> implements f<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f13455a;

        a(e eVar) {
            this.f13455a = eVar;
        }

        @Override // Xb.f
        public R call(Object... objArr) {
            if (objArr.length == 2) {
                return (R) this.f13455a.b(objArr[0], objArr[1]);
            }
            throw new RuntimeException("Func2 expecting 2 arguments.");
        }
    }

    public static <T0, T1, R> f<R> a(e<? super T0, ? super T1, ? extends R> eVar) {
        return new a(eVar);
    }
}
