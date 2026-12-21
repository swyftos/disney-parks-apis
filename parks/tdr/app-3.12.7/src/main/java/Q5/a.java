package Q5;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f10107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10108c;

    public a(int i10, d... dVarArr) {
        this.f10106a = i10;
        this.f10107b = dVarArr;
        this.f10108c = new b(i10);
    }

    @Override // Q5.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f10106a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f10107b) {
            if (stackTraceElementArrA.length <= this.f10106a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f10106a ? this.f10108c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
