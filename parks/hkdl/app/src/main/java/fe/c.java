package fe;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");

    public final String extension;

    c(String str) {
        this.extension = str;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}
