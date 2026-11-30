package com.snap.camerakit.internal;

import java.util.EnumSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum zz4 {
    READ,
    WRITE;

    public static final zp4 Companion;
    public static final EnumSet<zz4> READ_ONLY;
    public static final EnumSet<zz4> READ_WRITE;
    public static final EnumSet<zz4> WRITE_ONLY;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.snap.camerakit.internal.zp4] */
    static {
        zz4 zz4Var = READ;
        zz4 zz4Var2 = WRITE;
        Companion = new Object() { // from class: com.snap.camerakit.internal.zp4
        };
        EnumSet<zz4> enumSetOf = EnumSet.of(zz4Var);
        vc0.i(enumSetOf, "of(READ)");
        READ_ONLY = enumSetOf;
        EnumSet<zz4> enumSetOf2 = EnumSet.of(zz4Var2);
        vc0.i(enumSetOf2, "of(WRITE)");
        WRITE_ONLY = enumSetOf2;
        EnumSet<zz4> enumSetOf3 = EnumSet.of(zz4Var, zz4Var2);
        vc0.i(enumSetOf3, "of(READ, WRITE)");
        READ_WRITE = enumSetOf3;
    }
}
