package p000;

import java.util.Date;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδαδδαδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0211 {

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶѶ, reason: contains not printable characters */
    private int f74604760476;

    /* JADX INFO: renamed from: ѶѶѶ0476ѶѶѶ, reason: contains not printable characters */
    private Date f7470476;

    public Date getLastServerSyncDate() {
        Date date = this.f7470476;
        if (date != null) {
            return new Date(date.getTime());
        }
        return null;
    }

    /* JADX INFO: renamed from: Й0419Й04190419Й0419, reason: contains not printable characters */
    public void m10320419041904190419(int i) {
        this.f74604760476 = i;
    }

    /* JADX INFO: renamed from: ЙЙ041904190419Й0419, reason: contains not printable characters */
    public void m10330419041904190419(long j) {
        if (j != -1) {
            this.f7470476 = new Date(j);
        }
    }

    /* JADX INFO: renamed from: ЙЙЙ04190419Й0419, reason: contains not printable characters */
    public int m1034041904190419() {
        return this.f74604760476;
    }
}
