package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class m {
    public final int a;
    public final int b;
    public final int c;

    public m(String str) {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        if (str == null) {
            throw new NullPointerException("Cannot parse null version string!");
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("Invalid version string ".concat(str));
        }
        if (strArrSplit.length >= 1) {
            this.a = Integer.parseInt(strArrSplit[0]);
            if (strArrSplit.length >= 2) {
                this.b = Integer.parseInt(strArrSplit[1]);
                if (strArrSplit.length >= 3) {
                    this.c = Integer.parseInt(strArrSplit[2]);
                }
            }
        }
    }

    public final boolean a(m mVar) {
        if (mVar == null) {
            throw new NullPointerException("Cannot compare with null version!");
        }
        int i = this.a;
        int i2 = mVar.a;
        if (i < i2) {
            return false;
        }
        if (i > i2) {
            return true;
        }
        int i3 = this.b;
        if (i3 == -1) {
            return false;
        }
        int i4 = mVar.b;
        if (i4 == -1) {
            return i3 != 0;
        }
        if (i3 < i4) {
            return false;
        }
        if (i3 > i4) {
            return true;
        }
        int i5 = this.c;
        if (i5 == -1) {
            return false;
        }
        int i6 = mVar.c;
        if (i6 == -1) {
            return i5 != 0;
        }
        return i5 > i6;
    }

    public final boolean b(m mVar) {
        if (mVar == null) {
            throw new NullPointerException("Cannot compare with null version!");
        }
        int i = this.a;
        int i2 = mVar.a;
        if (i < i2) {
            return false;
        }
        if (i > i2) {
            return true;
        }
        int i3 = this.b;
        if (i3 == -1) {
            int i4 = mVar.b;
            return i4 == -1 || i4 == 0;
        }
        int i5 = mVar.b;
        if (i5 == -1) {
            return true;
        }
        if (i3 < i5) {
            return false;
        }
        if (i3 > i5) {
            return true;
        }
        int i6 = this.c;
        if (i6 == -1) {
            int i7 = mVar.c;
            return i7 == -1 || i7 == 0;
        }
        int i8 = mVar.c;
        return i8 == -1 || i6 >= i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        if (this.b != -1) {
            sb.append('.');
            sb.append(this.b);
            if (this.c != -1) {
                sb.append('.');
                sb.append(this.c);
            }
        }
        return sb.toString();
    }
}
