package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum c05 {
    ZIP_DIRECTORY(false, false, false),
    ZIP_ARCHIVE(false, false, true),
    LNS_LZ4(true, true, false),
    LNS_ZSTD(true, false, false);

    private final boolean convertLnsToLz4;
    private final boolean preferLns;
    private final boolean useUncompressedZip;

    c05(boolean z, boolean z2, boolean z3) {
        this.preferLns = z;
        this.convertLnsToLz4 = z2;
        this.useUncompressedZip = z3;
    }

    public final boolean a() {
        return this.convertLnsToLz4;
    }

    public final boolean b() {
        return this.preferLns;
    }

    public final boolean c() {
        return this.useUncompressedZip;
    }
}
