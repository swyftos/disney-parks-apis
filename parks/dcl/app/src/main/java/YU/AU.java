package YU;

/* JADX INFO: loaded from: classes.dex */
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
