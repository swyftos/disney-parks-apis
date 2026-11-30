package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class VelocityTrackerFallback {
    private static final long ASSUME_POINTER_STOPPED_MS = 40;
    private static final int HISTORY_SIZE = 20;
    private static final long RANGE_MS = 100;
    private int mDataPointsBufferLastUsedIndex;
    private int mDataPointsBufferSize;
    private final long[] mEventTimes;
    private float mLastComputedVelocity;
    private final float[] mMovements;

    VelocityTrackerFallback() {
        this.mMovements = new float[20];
        this.mEventTimes = new long[20];
        this.mLastComputedVelocity = 0.0f;
        this.mDataPointsBufferSize = 0;
        this.mDataPointsBufferLastUsedIndex = 0;
    }

    void addMovement(MotionEvent r7) {
        long r0 = r7.getEventTime();
        if (this.mDataPointsBufferSize != 0) goto L5;
    L7:
        int r2 = (this.mDataPointsBufferLastUsedIndex + 1) % 20;
        this.mDataPointsBufferLastUsedIndex = r2;
        int r4 = this.mDataPointsBufferSize;
        if (r4 == 20) goto L10;
        this.mDataPointsBufferSize = r4 + 1;
    L10:
        this.mMovements[r2] = r7.getAxisValue(26);
        this.mEventTimes[this.mDataPointsBufferLastUsedIndex] = r0;
        return;
    L5:
        if ((r0 - this.mEventTimes[this.mDataPointsBufferLastUsedIndex]) <= ASSUME_POINTER_STOPPED_MS) goto L7;
        clear();
        goto L7
    }

    void computeCurrentVelocity(int r2) {
        computeCurrentVelocity(r2, Float.MAX_VALUE);
    }

    void computeCurrentVelocity(int r2, float r3) {
        float r0 = getCurrentVelocity() * r2;
        this.mLastComputedVelocity = r0;
        if (r0 >= (-Math.abs(r3))) goto L7;
        this.mLastComputedVelocity = -Math.abs(r3);
        return;
    L7:
        if (this.mLastComputedVelocity <= Math.abs(r3)) goto L10;
        this.mLastComputedVelocity = Math.abs(r3);
        return;
    }

    float getAxisVelocity(int r2) {
        if (r2 == 26) goto L7;
        return 0.0f;
    L7:
        return this.mLastComputedVelocity;
    }

    private void clear() {
        this.mDataPointsBufferSize = 0;
        this.mLastComputedVelocity = 0.0f;
    }

    private float getCurrentVelocity() {
        int r0 = this.mDataPointsBufferSize;
        if (r0 >= 2) goto L5;
        return 0.0f;
    L5:
        int r3 = this.mDataPointsBufferLastUsedIndex;
        int r4 = ((r3 + 20) - (r0 - 1)) % 20;
        long r6 = this.mEventTimes[r3];
    L6:
        long[] r1 = this.mEventTimes;
        long r8 = r1[r4];
        if ((r6 - r8) <= RANGE_MS) goto L9;
        this.mDataPointsBufferSize--;
        r4 = (r4 + 1) % 20;
        goto L6
    L9:
        int r5 = this.mDataPointsBufferSize;
        if (r5 >= 2) goto L12;
        return 0.0f;
    L12:
        if (r5 != 2) goto L18;
        int r7 = (r4 + 1) % 20;
        long r2 = r1[r7];
        if (r8 != r2) goto L17;
        return 0.0f;
    L17:
        return this.mMovements[r7] / (r2 - r8);
    L18:
        int r9 = 0;
        float r10 = 0.0f;
        int r11 = 0;
    L20:
        if (r9 >= (this.mDataPointsBufferSize - 1)) goto L29;
        int r12 = r9 + r4;
        long[] r13 = this.mEventTimes;
        long r14 = r13[r12 % 20];
        int r15 = (r12 + 1) % 20;
        if (r13[r15] == r14) goto L27;
        r11 = r11 + 1;
        float r16 = kineticEnergyToVelocity(r10);
        float r17 = this.mMovements[r15] / (this.mEventTimes[r15] - r14);
        r10 = r10 + ((r17 - r16) * Math.abs(r17));
        if (r11 != 1) goto L27;
        r10 = r10 * 0.5f;
    L27:
        r9 = r9 + 1;
        goto L20
    L29:
        return kineticEnergyToVelocity(r10);
    }

    private static float kineticEnergyToVelocity(float r3) {
        if (r3 >= 0.0f) goto L5;
        float r0 = -1.0f;
    L7:
        return r0 * ((float) Math.sqrt(Math.abs(r3) * 2.0f));
    L5:
        r0 = 1.0f;
        goto L7
    }
}
