package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum r implements yp3 {
    UNSET(0),
    TERMS_OF_SERVICE(1),
    PRIVACY_POLICY(2),
    LEARN_MORE(3),
    UNRECOGNIZED(-1);

    public static final int LEARN_MORE_VALUE = 3;
    public static final int PRIVACY_POLICY_VALUE = 2;
    public static final int TERMS_OF_SERVICE_VALUE = 1;
    public static final int UNSET_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.w26
    };
    private final int value;

    r(int i) {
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
