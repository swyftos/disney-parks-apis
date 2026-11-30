package com.baidu.mapapi.map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public enum ThinAndSmoothAlgorithm {
    ALGORITHM_NONR(1),
    DOUGLAS_PEUCKER(2),
    BEZIER_SMOOTH(32);

    private final int b;

    ThinAndSmoothAlgorithm(int i) {
        this.b = i;
    }

    public int getValue() {
        return this.b;
    }
}
