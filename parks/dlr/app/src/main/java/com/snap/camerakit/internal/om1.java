package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum om1 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);

    private final int value;
    private final byte[] valueAscii;

    om1(int i) {
        this.value = i;
        this.valueAscii = Integer.toString(i).getBytes(ox0.a);
    }

    public final lg2 a() {
        return (lg2) lg2.d.get(this.value);
    }

    public final int b() {
        return this.value;
    }

    public static byte[] a(om1 om1Var) {
        return om1Var.valueAscii;
    }
}
