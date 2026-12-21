package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17223c;

    public String a() {
        return this.f17221a + " (" + this.f17223c + " at line " + this.f17222b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
