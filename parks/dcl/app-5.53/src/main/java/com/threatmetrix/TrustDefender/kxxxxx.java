package com.threatmetrix.TrustDefender;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kxxxxx extends ddgggg {

    /* JADX INFO: renamed from: b041B041B041BЛ041B041B, reason: contains not printable characters */
    public static int f2047b041B041B041B041B041B = 0;

    /* JADX INFO: renamed from: b041BЛЛ041B041B041B, reason: contains not printable characters */
    public static int f2048b041B041B041B041B = 2;

    /* JADX INFO: renamed from: bЛ041B041BЛ041B041B, reason: contains not printable characters */
    public static int f2049b041B041B041B041B = 45;

    /* JADX INFO: renamed from: bЛЛЛ041B041B041B, reason: contains not printable characters */
    public static int f2050b041B041B041B = 1;

    /* JADX INFO: renamed from: b041B041BЛЛ041B041B, reason: contains not printable characters */
    public int f2051b041B041B041B041B;

    /* JADX INFO: renamed from: b041BЛ041BЛ041B041B, reason: contains not printable characters */
    public ggddgg f2052b041B041B041B041B;

    /* JADX INFO: renamed from: bЛЛ041BЛ041B041B, reason: contains not printable characters */
    public boolean f2053b041B041B041B;

    public kxxxxx(List<String> list, List<String> list2) {
        super(list, list2);
        this.f2052b041B041B041B041B = null;
    }

    /* JADX INFO: renamed from: b04130413ГГ04130413, reason: contains not printable characters */
    public static int m1827b0413041304130413() {
        return 28;
    }

    /* JADX INFO: renamed from: b0413ГГГ04130413, reason: contains not printable characters */
    public static int m1828b041304130413() {
        return 0;
    }

    /* JADX INFO: renamed from: bГ0413ГГ04130413, reason: contains not printable characters */
    public static int m1829b041304130413() {
        return 1;
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public void finit() {
        int i = f2049b041B041B041B041B;
        if ((i * (f2050b041B041B041B + i)) % f2048b041B041B041B041B != 0) {
            f2049b041B041B041B041B = 41;
            f2047b041B041B041B041B041B = m1827b0413041304130413();
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public ddgdgg getURLConnection(kkxxkk kkxxkkVar) {
        return new mkkkkk(this, kkxxkkVar, this.f1158b04120412, this.f1159b04120412, this.f2052b041B041B041B041B);
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public void init(int i, boolean z, boolean z2) {
        this.f2051b041B041B041B041B = i;
        this.f2053b041B041B041B = z;
        if (z2) {
            boolean z3 = xxxxkk.xkkkxk.f2516b04180418041804180418;
            int i2 = f2049b041B041B041B041B;
            int i3 = f2050b041B041B041B;
            int i4 = f2048b041B041B041B041B;
            if (((i2 + i3) * i2) % i4 != f2047b041B041B041B041B041B) {
                if (((i3 + i2) * i2) % i4 != m1828b041304130413()) {
                    f2049b041B041B041B041B = m1827b0413041304130413();
                    f2047b041B041B041B041B041B = 2;
                }
                f2049b041B041B041B041B = 11;
                f2047b041B041B041B041B041B = m1827b0413041304130413();
            }
            if (z3) {
                this.f2052b041B041B041B041B = new ggddgg();
            }
        }
    }
}
