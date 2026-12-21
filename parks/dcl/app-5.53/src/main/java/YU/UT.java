package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class UT {

    /* JADX INFO: Incorrect field signature: LImY/SCf/EpU; */
    private final boolean XLOxMG;
    private final long XOCALL;
    private final long eZjngf;
    private float[] nuiltV;
    private final int wtxvFd;

    /* JADX INFO: Incorrect field signature: LQwS/Psh/LxS/Phx; */
    private float[] xsOGLP;

    UT(float[] fArr, float[] fArr2, long j, int i, boolean z, long j2) {
        this.xsOGLP = fArr;
        this.nuiltV = fArr2;
        this.XOCALL = j;
        this.wtxvFd = i;
        this.XLOxMG = z;
        this.eZjngf = j2;
    }

    public long getTime() {
        return this.XOCALL;
    }

    public long getTime_diff() {
        return this.eZjngf;
    }

    public float[] getgData() {
        return this.xsOGLP;
    }

    public float[] getmData() {
        return this.nuiltV;
    }

    public boolean isBackground_event() {
        return this.XLOxMG;
    }
}
