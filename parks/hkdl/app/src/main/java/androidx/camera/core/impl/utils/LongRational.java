package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class LongRational {
    private final long mDenominator;
    private final long mNumerator;

    LongRational(long j6, long j7) {
        this.mNumerator = j6;
        this.mDenominator = j7;
    }

    long getDenominator() {
        return this.mDenominator;
    }

    long getNumerator() {
        return this.mNumerator;
    }

    double toDouble() {
        return this.mNumerator / this.mDenominator;
    }

    public String toString() {
        return this.mNumerator + "/" + this.mDenominator;
    }

    LongRational(double d7) {
        this((long) (d7 * 10000.0d), 10000L);
    }
}
