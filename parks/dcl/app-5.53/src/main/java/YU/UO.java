package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class UO {
    private int ADvLiM;
    private int qwajmt;
    private int vDWIuv;
    private int xBXmwW;
    private int xwmaXv;

    public UO(int i, int i2, int i3, int i4, int i5) {
        this.xwmaXv = i;
        this.ADvLiM = i5;
        this.xBXmwW = i4;
        this.vDWIuv = i3;
        this.qwajmt = i2;
    }

    public int getDigitsCount() {
        return this.ADvLiM;
    }

    public int getId() {
        return this.xwmaXv;
    }

    public int getLettersCount() {
        return this.xBXmwW;
    }

    public int getSpecialCharactersCount() {
        return this.vDWIuv;
    }

    public int getTotalLength() {
        return this.qwajmt;
    }
}
