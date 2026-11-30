package com.google.zxing.qrcode.decoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class c {
    public static final c DATA_MASK_000 = new a("DATA_MASK_000", 0);
    public static final c DATA_MASK_001 = new c("DATA_MASK_001", 1) { // from class: com.google.zxing.qrcode.decoder.c.b
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (i & 1) == 0;
        }
    };
    public static final c DATA_MASK_010 = new c("DATA_MASK_010", 2) { // from class: com.google.zxing.qrcode.decoder.c.c
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return i2 % 3 == 0;
        }
    };
    public static final c DATA_MASK_011 = new c("DATA_MASK_011", 3) { // from class: com.google.zxing.qrcode.decoder.c.d
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (i + i2) % 3 == 0;
        }
    };
    public static final c DATA_MASK_100 = new c("DATA_MASK_100", 4) { // from class: com.google.zxing.qrcode.decoder.c.e
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (((i / 2) + (i2 / 3)) & 1) == 0;
        }
    };
    public static final c DATA_MASK_101 = new c("DATA_MASK_101", 5) { // from class: com.google.zxing.qrcode.decoder.c.f
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (i * i2) % 6 == 0;
        }
    };
    public static final c DATA_MASK_110 = new c("DATA_MASK_110", 6) { // from class: com.google.zxing.qrcode.decoder.c.g
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (i * i2) % 6 < 3;
        }
    };
    public static final c DATA_MASK_111 = new c("DATA_MASK_111", 7) { // from class: com.google.zxing.qrcode.decoder.c.h
        {
            a aVar = null;
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
        }
    };
    private static final /* synthetic */ c[] $VALUES = $values();

    final enum a extends c {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean isMasked(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    private static /* synthetic */ c[] $values() {
        return new c[]{DATA_MASK_000, DATA_MASK_001, DATA_MASK_010, DATA_MASK_011, DATA_MASK_100, DATA_MASK_101, DATA_MASK_110, DATA_MASK_111};
    }

    private c(String str, int i) {
        super(str, i);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    abstract boolean isMasked(int i, int i2);

    final void unmaskBitMatrix(ce0.b bVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    bVar.e(i3, i2);
                }
            }
        }
    }

    /* synthetic */ c(String str, int i, a aVar) {
        this(str, i);
    }
}
