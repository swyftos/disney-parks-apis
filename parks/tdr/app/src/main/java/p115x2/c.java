package p115x2;

/* JADX INFO: compiled from: FileExtension.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21367a;

    c(String str) {
        this.f21367a = str;
    }

    public String a() {
        return ".temp" + this.f21367a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f21367a;
    }
}
