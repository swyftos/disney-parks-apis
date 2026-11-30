package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum e6 implements yp3 {
    CAMERA_KIT_LEGAL_PROMPT_MISSING(0),
    CAMERA_KIT_LEGAL_PROMPT_ACCEPTED(1),
    CAMERA_KIT_LEGAL_PROMPT_DISMISSED(2),
    UNRECOGNIZED(-1);

    public static final int CAMERA_KIT_LEGAL_PROMPT_ACCEPTED_VALUE = 1;
    public static final int CAMERA_KIT_LEGAL_PROMPT_DISMISSED_VALUE = 2;
    public static final int CAMERA_KIT_LEGAL_PROMPT_MISSING_VALUE = 0;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.m96
    };
    private final int value;

    e6(int i) {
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
