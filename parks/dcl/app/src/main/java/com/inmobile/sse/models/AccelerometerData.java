package com.inmobile.sse.models;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006&"}, d2 = {"Lcom/inmobile/sse/models/AccelerometerData;", "", "accelerometerX", "", "accelerometerY", "accelerometerZ", "gyroscopeX", "gyroscopeY", "gyroscopeZ", "(DDDDDD)V", "getAccelerometerX", "()D", "setAccelerometerX", "(D)V", "getAccelerometerY", "setAccelerometerY", "getAccelerometerZ", "setAccelerometerZ", "getGyroscopeX", "setGyroscopeX", "getGyroscopeY", "setGyroscopeY", "getGyroscopeZ", "setGyroscopeZ", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AccelerometerData {

    /* JADX INFO: renamed from: я044F044Fяяяя, reason: contains not printable characters */
    public static int f712044F044F = 78;

    /* JADX INFO: renamed from: яя044Fяяяя, reason: contains not printable characters */
    public static int f713044F = 2;

    /* JADX INFO: renamed from: Ѭ046CѬ046C046C046C046C, reason: contains not printable characters */
    public static int f714046C046C046C046C046C = 0;

    /* JADX INFO: renamed from: ѬѬ046C046C046C046C046C, reason: contains not printable characters */
    public static int f715046C046C046C046C046C = 1;
    private double accelerometerX;
    private double accelerometerY;
    private double accelerometerZ;
    private double gyroscopeX;
    private double gyroscopeY;
    private double gyroscopeZ;

    public AccelerometerData() {
        this(FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, FolioConstants.AMOUNT_ZERO, 63, null);
    }

    public AccelerometerData(double d, double d2, double d3, double d4, double d5, double d6) {
        this.accelerometerX = d;
        this.accelerometerY = d2;
        this.accelerometerZ = d3;
        this.gyroscopeX = d4;
        this.gyroscopeY = d5;
        this.gyroscopeZ = d6;
    }

    public /* synthetic */ AccelerometerData(double d, double d2, double d3, double d4, double d5, double d6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? 0.0d : d3, (i & 8) != 0 ? 0.0d : d4, (i & 16) != 0 ? 0.0d : d5, (i & 32) != 0 ? 0.0d : d6);
    }

    public static /* synthetic */ AccelerometerData copy$default(AccelerometerData accelerometerData, double d, double d2, double d3, double d4, double d5, double d6, int i, Object obj) {
        double d7;
        double d8;
        if ((i & 1) != 0) {
            d = accelerometerData.accelerometerX;
        }
        double d9 = d;
        double d10 = (i & 2) != 0 ? accelerometerData.accelerometerY : d2;
        double d11 = (i & 4) != 0 ? accelerometerData.accelerometerZ : d3;
        if ((i & 8) != 0) {
            double d12 = accelerometerData.gyroscopeX;
            if (((m5574046C046C046C046C() + f715046C046C046C046C046C) * m5574046C046C046C046C()) % f713044F != f714046C046C046C046C046C) {
                f712044F044F = m5574046C046C046C046C();
                f714046C046C046C046C046C = 71;
            }
            d7 = d12;
        } else {
            d7 = d4;
        }
        if ((i & 16) != 0) {
            double d13 = accelerometerData.gyroscopeY;
            int i2 = f712044F044F;
            if ((i2 * (f715046C046C046C046C046C + i2)) % f713044F != 0) {
                f712044F044F = 92;
                f714046C046C046C046C046C = m5574046C046C046C046C();
            }
            d8 = d13;
        } else {
            d8 = d5;
        }
        return accelerometerData.copy(d9, d10, d11, d7, d8, (i & 32) != 0 ? accelerometerData.gyroscopeZ : d6);
    }

    /* JADX INFO: renamed from: я044Fя044Fяяя, reason: contains not printable characters */
    public static int m5571044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fяяяяя, reason: contains not printable characters */
    public static int m5572044F() {
        return 2;
    }

    /* JADX INFO: renamed from: яяя044Fяяя, reason: contains not printable characters */
    public static int m5573044F() {
        return 0;
    }

    /* JADX INFO: renamed from: ѬѬѬ046C046C046C046C, reason: contains not printable characters */
    public static int m5574046C046C046C046C() {
        return 47;
    }

    public final double component1() {
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = 85;
            if ((85 * (m5571044F044F() + 85)) % f713044F != 0) {
                f712044F044F = m5574046C046C046C046C();
                f714046C046C046C046C046C = 91;
            }
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        return this.accelerometerX;
    }

    public final double component2() {
        double d = this.accelerometerY;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        int i2 = f712044F044F;
        if (((f715046C046C046C046C046C + i2) * i2) % f713044F != m5573044F()) {
            f712044F044F = 99;
            f714046C046C046C046C046C = 60;
        }
        return d;
    }

    public final double component3() {
        double d = this.accelerometerZ;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        return d;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getGyroscopeX() {
        return this.gyroscopeX;
    }

    public final double component5() {
        double d = this.gyroscopeY;
        int i = f712044F044F;
        if (((f715046C046C046C046C046C + i) * i) % m5572044F() != f714046C046C046C046C046C) {
            int i2 = f712044F044F;
            if (((f715046C046C046C046C046C + i2) * i2) % m5572044F() != f714046C046C046C046C046C) {
                f712044F044F = 16;
                f714046C046C046C046C046C = m5574046C046C046C046C();
            }
            f712044F044F = 42;
            f714046C046C046C046C046C = 49;
        }
        return d;
    }

    public final double component6() {
        int i = f712044F044F;
        int i2 = f715046C046C046C046C046C;
        int i3 = f713044F;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f714046C046C046C046C046C;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f712044F044F = 96;
                f714046C046C046C046C046C = m5574046C046C046C046C();
            }
            f712044F044F = 58;
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        return this.gyroscopeZ;
    }

    public final AccelerometerData copy(double accelerometerX, double accelerometerY, double accelerometerZ, double gyroscopeX, double gyroscopeY, double gyroscopeZ) {
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        AccelerometerData accelerometerData = new AccelerometerData(accelerometerX, accelerometerY, accelerometerZ, gyroscopeX, gyroscopeY, gyroscopeZ);
        int iM5574046C046C046C046C = m5574046C046C046C046C();
        if ((iM5574046C046C046C046C * (m5571044F044F() + iM5574046C046C046C046C)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        return accelerometerData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccelerometerData)) {
            return false;
        }
        AccelerometerData accelerometerData = (AccelerometerData) other;
        if (Double.compare(this.accelerometerX, accelerometerData.accelerometerX) != 0 || Double.compare(this.accelerometerY, accelerometerData.accelerometerY) != 0 || Double.compare(this.accelerometerZ, accelerometerData.accelerometerZ) != 0) {
            return false;
        }
        double d = this.gyroscopeX;
        double d2 = accelerometerData.gyroscopeX;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 27;
        }
        if (Double.compare(d, d2) != 0) {
            return false;
        }
        double d3 = this.gyroscopeY;
        double d4 = accelerometerData.gyroscopeY;
        if (((m5574046C046C046C046C() + f715046C046C046C046C046C) * m5574046C046C046C046C()) % f713044F != f714046C046C046C046C046C) {
            f712044F044F = 15;
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        return Double.compare(d3, d4) == 0 && Double.compare(this.gyroscopeZ, accelerometerData.gyroscopeZ) == 0;
    }

    public final double getAccelerometerX() {
        double d = this.accelerometerX;
        if (((m5574046C046C046C046C() + f715046C046C046C046C046C) * m5574046C046C046C046C()) % m5572044F() != f714046C046C046C046C046C) {
            int iM5574046C046C046C046C = m5574046C046C046C046C();
            if ((iM5574046C046C046C046C * (f715046C046C046C046C046C + iM5574046C046C046C046C)) % f713044F != 0) {
                f714046C046C046C046C046C = 33;
            }
            f714046C046C046C046C046C = 38;
        }
        return d;
    }

    public final double getAccelerometerY() {
        int i = f712044F044F;
        if (((f715046C046C046C046C046C + i) * i) % f713044F != m5573044F()) {
            f712044F044F = 6;
            f714046C046C046C046C046C = 26;
        }
        double d = this.accelerometerY;
        int i2 = f712044F044F;
        if ((i2 * (f715046C046C046C046C046C + i2)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 73;
        }
        return d;
    }

    public final double getAccelerometerZ() {
        int i = f712044F044F;
        if ((i * (m5571044F044F() + i)) % f713044F != 0) {
            f712044F044F = 2;
            f714046C046C046C046C046C = 77;
        }
        if (((f712044F044F + m5571044F044F()) * f712044F044F) % f713044F != f714046C046C046C046C046C) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 61;
        }
        return this.accelerometerZ;
    }

    public final double getGyroscopeX() {
        if (((m5574046C046C046C046C() + f715046C046C046C046C046C) * m5574046C046C046C046C()) % m5572044F() != f714046C046C046C046C046C) {
            f712044F044F = 5;
            f714046C046C046C046C046C = 20;
        }
        double d = this.gyroscopeX;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = 78;
            f714046C046C046C046C046C = 19;
        }
        return d;
    }

    public final double getGyroscopeY() {
        int i = f712044F044F;
        if (((f715046C046C046C046C046C + i) * i) % f713044F != f714046C046C046C046C046C) {
            f712044F044F = 23;
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        double d = this.gyroscopeY;
        int i2 = f712044F044F;
        if ((i2 * (f715046C046C046C046C046C + i2)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 96;
        }
        return d;
    }

    public final double getGyroscopeZ() {
        double d = this.gyroscopeZ;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = m5574046C046C046C046C();
        }
        int i2 = f712044F044F;
        if (((f715046C046C046C046C046C + i2) * i2) % f713044F != m5573044F()) {
            f712044F044F = 69;
            f714046C046C046C046C046C = 37;
        }
        return d;
    }

    public int hashCode() {
        int i = f712044F044F;
        if (((f715046C046C046C046C046C + i) * i) % f713044F != f714046C046C046C046C046C) {
            f712044F044F = 20;
            f714046C046C046C046C046C = 45;
            int iM5574046C046C046C046C = m5574046C046C046C046C();
            if ((iM5574046C046C046C046C * (f715046C046C046C046C046C + iM5574046C046C046C046C)) % f713044F != 0) {
                f712044F044F = m5574046C046C046C046C();
                f714046C046C046C046C046C = 84;
            }
        }
        return (((((((((Double.hashCode(this.accelerometerX) * 31) + Double.hashCode(this.accelerometerY)) * 31) + Double.hashCode(this.accelerometerZ)) * 31) + Double.hashCode(this.gyroscopeX)) * 31) + Double.hashCode(this.gyroscopeY)) * 31) + Double.hashCode(this.gyroscopeZ);
    }

    public final void setAccelerometerX(double d) {
        int i = f712044F044F;
        if (((f715046C046C046C046C046C + i) * i) % f713044F != f714046C046C046C046C046C) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 78;
        }
        this.accelerometerX = d;
        int iM5574046C046C046C046C = m5574046C046C046C046C();
        if ((iM5574046C046C046C046C * (f715046C046C046C046C046C + iM5574046C046C046C046C)) % m5572044F() != 0) {
            f712044F044F = m5574046C046C046C046C();
            f714046C046C046C046C046C = 80;
        }
    }

    public final void setAccelerometerY(double d) {
        this.accelerometerY = d;
    }

    public final void setAccelerometerZ(double d) {
        this.accelerometerZ = d;
    }

    public final void setGyroscopeX(double d) {
        this.gyroscopeX = d;
    }

    public final void setGyroscopeY(double d) {
        this.gyroscopeY = d;
    }

    public final void setGyroscopeZ(double d) {
        int i = f712044F044F;
        int i2 = f715046C046C046C046C046C;
        int i3 = i * (i + i2);
        int i4 = f713044F;
        if (i3 % i4 != 0) {
            f712044F044F = 42;
            f714046C046C046C046C046C = 44;
            if (((i2 + 42) * 42) % i4 != m5573044F()) {
                f712044F044F = 41;
                f714046C046C046C046C046C = m5574046C046C046C046C();
            }
        }
        this.gyroscopeZ = d;
    }

    public String toString() {
        double d = this.accelerometerX;
        double d2 = this.accelerometerY;
        double d3 = this.accelerometerZ;
        double d4 = this.gyroscopeX;
        double d5 = this.gyroscopeY;
        double d6 = this.gyroscopeZ;
        int i = f712044F044F;
        if ((i * (f715046C046C046C046C046C + i)) % f713044F != 0) {
            if (((m5574046C046C046C046C() + f715046C046C046C046C046C) * m5574046C046C046C046C()) % f713044F != m5573044F()) {
                f712044F044F = m5574046C046C046C046C();
                f714046C046C046C046C046C = 25;
            }
            f712044F044F = 91;
            f714046C046C046C046C046C = 75;
        }
        return "AccelerometerData(accelerometerX=" + d + ", accelerometerY=" + d2 + ", accelerometerZ=" + d3 + ", gyroscopeX=" + d4 + ", gyroscopeY=" + d5 + ", gyroscopeZ=" + d6 + ")";
    }
}
