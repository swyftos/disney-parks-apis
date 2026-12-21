package I4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class o extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CharSequence f2789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i f2790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f2791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2792f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2793g = Integer.MAX_VALUE;

    protected o(p pVar, CharSequence charSequence) {
        this.f2790d = pVar.f2794a;
        this.f2791e = pVar.f2795b;
        this.f2789c = charSequence;
    }

    @Override // I4.d
    protected final /* bridge */ /* synthetic */ Object a() {
        int iC;
        int i10 = this.f2792f;
        while (true) {
            int i11 = this.f2792f;
            if (i11 == -1) {
                b();
                return null;
            }
            int iD = d(i11);
            if (iD == -1) {
                iD = this.f2789c.length();
                this.f2792f = -1;
                iC = -1;
            } else {
                iC = c(iD);
                this.f2792f = iC;
            }
            if (iC == i10) {
                int i12 = iC + 1;
                this.f2792f = i12;
                if (i12 > this.f2789c.length()) {
                    this.f2792f = -1;
                }
            } else {
                if (i10 < iD) {
                    this.f2789c.charAt(i10);
                }
                if (i10 < iD) {
                    this.f2789c.charAt(iD - 1);
                }
                if (!this.f2791e || i10 != iD) {
                    int i13 = this.f2793g;
                    if (i13 == 1) {
                        iD = this.f2789c.length();
                        this.f2792f = -1;
                        if (iD > i10) {
                            this.f2789c.charAt(iD - 1);
                        }
                    } else {
                        this.f2793g = i13 - 1;
                    }
                    return this.f2789c.subSequence(i10, iD).toString();
                }
                i10 = this.f2792f;
            }
        }
    }

    abstract int c(int i10);

    abstract int d(int i10);
}
