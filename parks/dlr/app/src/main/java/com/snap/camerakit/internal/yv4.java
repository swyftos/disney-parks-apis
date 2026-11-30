package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum yv4 implements yp3 {
    METHOD_UNSET(0),
    GET(1),
    POST(2),
    PUT(3),
    DELETE(4),
    PATCH(5),
    UNRECOGNIZED(-1);

    public static final int DELETE_VALUE = 4;
    public static final int GET_VALUE = 1;
    public static final int METHOD_UNSET_VALUE = 0;
    public static final int PATCH_VALUE = 5;
    public static final int POST_VALUE = 2;
    public static final int PUT_VALUE = 3;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.dm4
    };
    private final int value;

    yv4(int i) {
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
