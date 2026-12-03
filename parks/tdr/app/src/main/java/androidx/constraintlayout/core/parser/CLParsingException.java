package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7871c;

    public String a() {
        return this.f7869a + " (" + this.f7871c + " at line " + this.f7870b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
