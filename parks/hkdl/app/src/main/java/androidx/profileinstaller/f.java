package androidx.profileinstaller;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
enum f {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    f(long j) {
        this.mValue = j;
    }

    static f fromValue(long j) {
        f[] fVarArrValues = values();
        for (int i = 0; i < fVarArrValues.length; i++) {
            if (fVarArrValues[i].getValue() == j) {
                return fVarArrValues[i];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j);
    }

    public long getValue() {
        return this.mValue;
    }
}
