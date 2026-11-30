package hf0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class r implements jf0.d<jf0.e> {
    protected int a = 3600000;
    protected int b = 300000;
    protected boolean c = false;

    public r c(int i) {
        if (i < 900000) {
            i = 900000;
        }
        this.a = i;
        return this;
    }

    public r d(int i) {
        if (i <= 300000) {
            i = 300000;
        }
        this.b = i;
        return this;
    }
}
