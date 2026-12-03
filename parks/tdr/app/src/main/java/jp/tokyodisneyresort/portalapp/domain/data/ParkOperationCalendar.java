package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import io.realm.AbstractC1490c0;
import io.realm.Q2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ParkOperationCalendar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u001dR\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010\u001dR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010\u001dR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001a\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010\u001dR\"\u0010\r\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "Lio/realm/c0;", "", "parkTypeValue", "Ljava/util/Date;", "date", "openTime", "closeTime", "", "closedDay", "spOpenTime", "spCloseTime", "spWord", "undecided", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "dn", "setParkTypeValue", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "c", "cn", "setOpenTime", "d", "Zm", "setCloseTime", "e", "Z", "an", "()Z", "setClosedDay", "(Z)V", "f", "fn", "setSpOpenTime", "g", "en", "setSpCloseTime", "h", "gn", "setSpWord", "i", "hn", "setUndecided", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkOperationCalendar extends AbstractC1490c0 implements Q2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("openTime")
    private String openTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("closeTime")
    private String closeTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("closedDay")
    private boolean closedDay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("spOpenTime")
    private String spOpenTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("spCloseTime")
    private String spCloseTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("spWord")
    private String spWord;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("undecided")
    private boolean undecided;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkOperationCalendar() {
        this(null, null, null, null, false, null, null, null, false, 511, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ah(boolean z) {
        this.closedDay = z;
    }

    public void C8(String str) {
        this.spWord = str;
    }

    /* JADX INFO: renamed from: Gm, reason: from getter */
    public String getSpWord() {
        return this.spWord;
    }

    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), dn())) {
                return n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: Vj, reason: from getter */
    public String getCloseTime() {
        return this.closeTime;
    }

    public void Xg(boolean z) {
        this.undecided = z;
    }

    public String Zm() {
        return getCloseTime();
    }

    /* JADX INFO: renamed from: ai, reason: from getter */
    public boolean getUndecided() {
        return this.undecided;
    }

    public boolean an() {
        return getClosedDay();
    }

    public Date bn() {
        return getDate();
    }

    public String cn() {
        return getOpenTime();
    }

    public void d2(Date date) {
        this.date = date;
    }

    public String dn() {
        return getParkTypeValue();
    }

    public String en() {
        return getSpCloseTime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkOperationCalendar)) {
            return false;
        }
        ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) other;
        return t.a(dn(), parkOperationCalendar.dn()) && t.a(bn(), parkOperationCalendar.bn()) && t.a(cn(), parkOperationCalendar.cn()) && t.a(Zm(), parkOperationCalendar.Zm()) && an() == parkOperationCalendar.an() && t.a(fn(), parkOperationCalendar.fn()) && t.a(en(), parkOperationCalendar.en()) && t.a(gn(), parkOperationCalendar.gn()) && hn() == parkOperationCalendar.hn();
    }

    public String fn() {
        return getSpOpenTime();
    }

    /* JADX INFO: renamed from: gg, reason: from getter */
    public String getOpenTime() {
        return this.openTime;
    }

    public String gn() {
        return getSpWord();
    }

    public int hashCode() {
        return (((((((((((((((dn().hashCode() * 31) + bn().hashCode()) * 31) + cn().hashCode()) * 31) + Zm().hashCode()) * 31) + Boolean.hashCode(an())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (gn() != null ? gn().hashCode() : 0)) * 31) + Boolean.hashCode(hn());
    }

    public boolean hn() {
        return getUndecided();
    }

    public void ic(String str) {
        this.openTime = str;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: m8, reason: from getter */
    public String getSpCloseTime() {
        return this.spCloseTime;
    }

    public void qh(String str) {
        this.closeTime = str;
    }

    public String toString() {
        return "ParkOperationCalendar(parkTypeValue=" + dn() + ", date=" + bn() + ", openTime=" + cn() + ", closeTime=" + Zm() + ", closedDay=" + an() + ", spOpenTime=" + fn() + ", spCloseTime=" + en() + ", spWord=" + gn() + ", undecided=" + hn() + ")";
    }

    public void u7(String str) {
        this.spOpenTime = str;
    }

    /* JADX INFO: renamed from: uh, reason: from getter */
    public boolean getClosedDay() {
        return this.closedDay;
    }

    public void uj(String str) {
        this.spCloseTime = str;
    }

    /* JADX INFO: renamed from: x8, reason: from getter */
    public String getSpOpenTime() {
        return this.spOpenTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkOperationCalendar(String str, Date date, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, int i, k kVar) {
        this((i & 1) != 0 ? "TDL" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? false : z2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkOperationCalendar(String str, Date date, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2) {
        t.f(str, "parkTypeValue");
        t.f(date, "date");
        t.f(str2, "openTime");
        t.f(str3, "closeTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        l(str);
        d2(date);
        ic(str2);
        qh(str3);
        Ah(z);
        u7(str4);
        uj(str5);
        C8(str6);
        Xg(z2);
    }
}
