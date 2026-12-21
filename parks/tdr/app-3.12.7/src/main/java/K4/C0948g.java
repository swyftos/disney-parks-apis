package K4;

/* JADX INFO: renamed from: K4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0948g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4538c;

    C0948g(Object obj, Object obj2, Object obj3) {
        this.f4536a = obj;
        this.f4537b = obj2;
        this.f4538c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f4538c;
        Object obj2 = this.f4537b;
        Object obj3 = this.f4536a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
