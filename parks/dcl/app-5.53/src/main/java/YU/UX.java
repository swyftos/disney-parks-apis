package YU;

import android.view.MotionEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class UX {
    private final MotionEvent AxxqaL;

    /* JADX INFO: Incorrect field signature: LImv/SbB; */
    private final int nznFpE;

    /* JADX INFO: Incorrect field signature: Lint; */
    private final int vUcxKe;

    UX(MotionEvent motionEvent, int i, int i2) {
        this.AxxqaL = motionEvent;
        this.vUcxKe = i2;
        this.nznFpE = i;
    }

    public MotionEvent getEvent() {
        return this.AxxqaL;
    }

    public int getEventType() {
        return this.vUcxKe;
    }

    public int getType() {
        return this.nznFpE;
    }
}
