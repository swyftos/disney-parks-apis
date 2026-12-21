package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Av {
    private final long FeCpMV;
    private final int VVVarN;
    private final int fkDGV;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private final float nmLsdQ;
    private final int nznFpE;
    private final int vUcxKe;

    /* JADX INFO: Incorrect field signature: LGZD; */
    private final float wLvQrV;

    public Av(int i, long j, int i2, int i3, float f, float f2, int i4) {
        this.vUcxKe = i;
        this.nznFpE = i2;
        this.fkDGV = i3;
        this.nmLsdQ = f;
        this.wLvQrV = f2;
        this.VVVarN = i4;
        this.FeCpMV = j;
    }

    public long getDifferenceTime() {
        return this.FeCpMV;
    }

    public int getEventType() {
        return this.vUcxKe;
    }

    public float getEventX() {
        return this.wLvQrV;
    }

    public float getEventY() {
        return this.nmLsdQ;
    }

    public int getPointerCount() {
        return this.fkDGV;
    }

    public int getToolType() {
        return this.VVVarN;
    }
}
