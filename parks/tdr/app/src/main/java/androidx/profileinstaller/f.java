package androidx.profileinstaller;

/* JADX INFO: compiled from: FileSectionType.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
enum f {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11908a;

    f(long j5) {
        this.f11908a = j5;
    }

    public long b() {
        return this.f11908a;
    }
}
