package J4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class o extends d {
    final CharSequence c;
    final i d;
    final boolean e;
    int f = 0;
    int g = Integer.MAX_VALUE;

    protected o(p pVar, CharSequence charSequence) {
        this.d = pVar.a;
        this.e = pVar.b;
        this.c = charSequence;
    }

    @Override // J4.d
    protected final /* bridge */ /* synthetic */ Object a() {
        int iC;
        int i = this.f;
        while (true) {
            int i2 = this.f;
            if (i2 == -1) {
                b();
                return null;
            }
            int iD = d(i2);
            if (iD == -1) {
                iD = this.c.length();
                this.f = -1;
                iC = -1;
            } else {
                iC = c(iD);
                this.f = iC;
            }
            if (iC == i) {
                int i3 = iC + 1;
                this.f = i3;
                if (i3 > this.c.length()) {
                    this.f = -1;
                }
            } else {
                if (i < iD) {
                    this.c.charAt(i);
                }
                if (i < iD) {
                    this.c.charAt(iD - 1);
                }
                if (!this.e || i != iD) {
                    int i4 = this.g;
                    if (i4 == 1) {
                        iD = this.c.length();
                        this.f = -1;
                        if (iD > i) {
                            this.c.charAt(iD - 1);
                        }
                    } else {
                        this.g = i4 - 1;
                    }
                    return this.c.subSequence(i, iD).toString();
                }
                i = this.f;
            }
        }
    }

    abstract int c(int i);

    abstract int d(int i);
}
