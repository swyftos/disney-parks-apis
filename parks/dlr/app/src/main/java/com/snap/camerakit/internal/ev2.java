package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ev2 extends ua2 {
    public static final ev2 d = new ev2(1, 0);

    public ev2(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // com.snap.camerakit.internal.ua2
    public final boolean equals(Object obj) {
        if (!(obj instanceof ev2)) {
            return false;
        }
        if (isEmpty() && ((ev2) obj).isEmpty()) {
            return true;
        }
        ev2 ev2Var = (ev2) obj;
        return this.a == ev2Var.a && this.b == ev2Var.b;
    }

    @Override // com.snap.camerakit.internal.ua2
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    @Override // com.snap.camerakit.internal.ua2
    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // com.snap.camerakit.internal.ua2
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
