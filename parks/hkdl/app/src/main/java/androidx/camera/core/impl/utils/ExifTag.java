package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class ExifTag {
    public final String name;
    public final int number;
    public final int primaryFormat;
    public final int secondaryFormat;

    ExifTag(String str, int i6, int i7) {
        this.name = str;
        this.number = i6;
        this.primaryFormat = i7;
        this.secondaryFormat = -1;
    }

    boolean isFormatCompatible(int i6) {
        int i7;
        int i8 = this.primaryFormat;
        if (i8 == 7 || i6 == 7 || i8 == i6 || (i7 = this.secondaryFormat) == i6) {
            return true;
        }
        if ((i8 == 4 || i7 == 4) && i6 == 3) {
            return true;
        }
        if ((i8 == 9 || i7 == 9) && i6 == 8) {
            return true;
        }
        return (i8 == 12 || i7 == 12) && i6 == 11;
    }

    ExifTag(String str, int i6, int i7, int i8) {
        this.name = str;
        this.number = i6;
        this.primaryFormat = i7;
        this.secondaryFormat = i8;
    }
}
