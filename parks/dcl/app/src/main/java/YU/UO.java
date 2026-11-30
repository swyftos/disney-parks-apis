package YU;

/* JADX INFO: loaded from: classes.dex */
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
