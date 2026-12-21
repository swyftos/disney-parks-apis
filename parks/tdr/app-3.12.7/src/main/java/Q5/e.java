package Q5;

/* JADX INFO: compiled from: TrimmedThrowableData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f10113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10114d;

    public e(Throwable th, d dVar) {
        this.f10111a = th.getLocalizedMessage();
        this.f10112b = th.getClass().getName();
        this.f10113c = dVar.a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f10114d = cause != null ? new e(cause, dVar) : null;
    }
}
