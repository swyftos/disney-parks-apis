package Xb;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Functions.java */
    static class a<R> implements f<R> {
        final /* synthetic */ e a;

        a(e eVar) {
            this.a = eVar;
        }

        @Override // Xb.f
        public R call(Object... objArr) {
            if (objArr.length == 2) {
                return (R) this.a.b(objArr[0], objArr[1]);
            }
            throw new RuntimeException("Func2 expecting 2 arguments.");
        }
    }

    public static <T0, T1, R> f<R> a(e<? super T0, ? super T1, ? extends R> eVar) {
        return new a(eVar);
    }
}
