package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIlIIIIII {
    public final int IlIllIlIIl;
    public final int IllIIIllII;
    public final int llIIlIlIIl;

    public IIIlIIIIII(String str) {
        this.llIIlIlIIl = -1;
        this.IlIllIlIIl = -1;
        this.IllIIIllII = -1;
        if (str == null) {
            throw new NullPointerException("Cannot parse null version string!");
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("Invalid version string ".concat(str));
        }
        if (strArrSplit.length >= 1) {
            this.llIIlIlIIl = Integer.parseInt(strArrSplit[0]);
            if (strArrSplit.length >= 2) {
                this.IlIllIlIIl = Integer.parseInt(strArrSplit[1]);
                if (strArrSplit.length >= 3) {
                    this.IllIIIllII = Integer.parseInt(strArrSplit[2]);
                }
            }
        }
    }

    public final boolean IlIllIlIIl(IIIlIIIIII iIIlIIIIII) {
        if (iIIlIIIIII == null) {
            throw new NullPointerException("Cannot compare with null version!");
        }
        int i = this.llIIlIlIIl;
        int i2 = iIIlIIIIII.llIIlIlIIl;
        if (i < i2) {
            return false;
        }
        if (i > i2) {
            return true;
        }
        int i3 = this.IlIllIlIIl;
        if (i3 == -1) {
            return false;
        }
        int i4 = iIIlIIIIII.IlIllIlIIl;
        if (i4 == -1) {
            return i3 != 0;
        }
        if (i3 < i4) {
            return false;
        }
        if (i3 > i4) {
            return true;
        }
        int i5 = this.IllIIIllII;
        if (i5 == -1) {
            return false;
        }
        int i6 = iIIlIIIIII.IllIIIllII;
        if (i6 == -1) {
            return i5 != 0;
        }
        return i5 > i6;
    }

    public final boolean llIIlIlIIl(IIIlIIIIII iIIlIIIIII) {
        if (iIIlIIIIII == null) {
            throw new NullPointerException("Cannot compare with null version!");
        }
        int i = this.llIIlIlIIl;
        int i2 = iIIlIIIIII.llIIlIlIIl;
        if (i < i2) {
            return false;
        }
        if (i > i2) {
            return true;
        }
        int i3 = this.IlIllIlIIl;
        if (i3 == -1) {
            int i4 = iIIlIIIIII.IlIllIlIIl;
            return i4 == -1 || i4 == 0;
        }
        int i5 = iIIlIIIIII.IlIllIlIIl;
        if (i5 == -1) {
            return true;
        }
        if (i3 < i5) {
            return false;
        }
        if (i3 > i5) {
            return true;
        }
        int i6 = this.IllIIIllII;
        if (i6 == -1) {
            int i7 = iIIlIIIIII.IllIIIllII;
            return i7 == -1 || i7 == 0;
        }
        int i8 = iIIlIIIIII.IllIIIllII;
        return i8 == -1 || i6 >= i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.llIIlIlIIl);
        if (this.IlIllIlIIl != -1) {
            sb.append('.');
            sb.append(this.IlIllIlIIl);
            if (this.IllIIIllII != -1) {
                sb.append('.');
                sb.append(this.IllIIIllII);
            }
        }
        return sb.toString();
    }
}
