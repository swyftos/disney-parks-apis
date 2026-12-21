package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class AU {
    private final String AvQuWr;
    private final int iHGGLg;
    private final long xZPYVL;
    private final int xwmaXv;

    AU(long j, String str, int i, int i2) {
        this.xZPYVL = j;
        this.AvQuWr = str;
        this.xwmaXv = i;
        this.iHGGLg = i2;
    }

    public String getEventType() {
        return this.AvQuWr;
    }

    public int getId() {
        return this.xwmaXv;
    }

    public int getKeyType() {
        return this.iHGGLg;
    }

    public Long getTimestamp() {
        return Long.valueOf(this.xZPYVL);
    }
}
