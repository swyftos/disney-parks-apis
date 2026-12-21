package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class FA {
    private final float ANnYLi;
    private final float FGLYYm;
    private final float Ffhgsn;
    private final float UvXxmA;
    private final float XGXfvs;
    private final boolean XLOxMG;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private final long eZjngf;
    private final float hDJBiu;
    private final long hdbVgS;
    private final float itseBs;
    private final float ngYKSI;

    /* JADX INFO: Incorrect field signature: LJYB/QYx/MNu/RAu; */
    private final int wtxvFd;

    /* JADX INFO: Incorrect field signature: Llong; */
    private final float xKRQwO;

    FA(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long j, int i, boolean z, long j2) {
        this.XGXfvs = f;
        this.UvXxmA = f2;
        this.ngYKSI = f3;
        this.xKRQwO = f4;
        this.itseBs = f5;
        this.FGLYYm = f6;
        this.Ffhgsn = f7 * 100.0f;
        this.ANnYLi = f8 * 100.0f;
        this.hDJBiu = f9 * 100.0f;
        this.hdbVgS = j;
        this.wtxvFd = i;
        this.XLOxMG = z;
        this.eZjngf = j2;
    }

    public float getAgx() {
        return this.xKRQwO;
    }

    public float getAgy() {
        return this.itseBs;
    }

    public float getAgz() {
        return this.FGLYYm;
    }

    public float getAx() {
        return this.XGXfvs;
    }

    public float getAy() {
        return this.UvXxmA;
    }

    public float getAz() {
        return this.ngYKSI;
    }

    public float getGx() {
        return this.Ffhgsn;
    }

    public float getGy() {
        return this.ANnYLi;
    }

    public float getGz() {
        return this.hDJBiu;
    }

    public long getTime() {
        return this.hdbVgS;
    }

    public long getTime_diff() {
        return this.eZjngf;
    }

    public boolean isBackground_event() {
        return this.XLOxMG;
    }
}
