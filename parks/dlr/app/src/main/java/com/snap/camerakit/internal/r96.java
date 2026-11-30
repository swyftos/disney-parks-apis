package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum r96 implements yp3 {
    LOCATION_UNSET(0),
    QUERY(1),
    HEADER(2),
    PATH(3),
    UNRECOGNIZED(-1);

    public static final int HEADER_VALUE = 2;
    public static final int LOCATION_UNSET_VALUE = 0;
    public static final int PATH_VALUE = 3;
    public static final int QUERY_VALUE = 1;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.zz5
    };
    private final int value;

    r96(int i) {
        this.value = i;
    }

    @Override // com.snap.camerakit.internal.yp3
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
