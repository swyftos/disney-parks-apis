package I5;

import java.io.File;

/* JADX INFO: renamed from: I5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0874b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K5.A f2819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f2821c;

    C0874b(K5.A a10, String str, File file) {
        if (a10 == null) {
            throw new NullPointerException("Null report");
        }
        this.f2819a = a10;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f2820b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f2821c = file;
    }

    @Override // I5.o
    public K5.A b() {
        return this.f2819a;
    }

    @Override // I5.o
    public File c() {
        return this.f2821c;
    }

    @Override // I5.o
    public String d() {
        return this.f2820b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f2819a.equals(oVar.b()) && this.f2820b.equals(oVar.d()) && this.f2821c.equals(oVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2821c.hashCode() ^ ((((this.f2819a.hashCode() ^ 1000003) * 1000003) ^ this.f2820b.hashCode()) * 1000003);
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f2819a + ", sessionId=" + this.f2820b + ", reportFile=" + this.f2821c + "}";
    }
}
