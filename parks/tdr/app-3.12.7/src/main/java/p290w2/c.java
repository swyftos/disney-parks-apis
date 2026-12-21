package p290w2;

/* JADX INFO: compiled from: FileExtension.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57943a;

    c(String str) {
        this.f57943a = str;
    }

    public String a() {
        return ".temp" + this.f57943a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f57943a;
    }
}
