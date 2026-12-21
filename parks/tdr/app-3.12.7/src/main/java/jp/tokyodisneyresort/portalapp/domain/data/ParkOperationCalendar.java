package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import io.realm.AbstractC3465c0;
import io.realm.U2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ParkOperationCalendar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u001dR\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010\u001dR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010\u001dR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001a\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010\u001dR\"\u0010\r\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "Lio/realm/c0;", "", "parkTypeValue", "Ljava/util/Date;", "date", "openTime", "closeTime", "", "closedDay", "spOpenTime", "spCloseTime", "spWord", "undecided", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Jn", "setParkTypeValue", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "c", "In", "setOpenTime", "d", "Fn", "setCloseTime", "e", "Z", "Gn", "()Z", "setClosedDay", "(Z)V", "f", "Ln", "setSpOpenTime", "g", "Kn", "setSpCloseTime", "h", "Mn", "setSpWord", "i", "Nn", "setUndecided", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkOperationCalendar extends AbstractC3465c0 implements U2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("openTime")
    private String openTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("closeTime")
    private String closeTime;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("closedDay")
    private boolean closedDay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("spOpenTime")
    private String spOpenTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("spCloseTime")
    private String spCloseTime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("spWord")
    private String spWord;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("undecided")
    private boolean undecided;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkOperationCalendar() {
        this(null, null, null, null, false, null, null, null, false, 511, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: B8, reason: from getter */
    public String getSpOpenTime() {
        return this.spOpenTime;
    }

    public String Fn() {
        return getCloseTime();
    }

    public void G8(String str) {
        this.spWord = str;
    }

    public boolean Gn() {
        return getClosedDay();
    }

    public Date Hn() {
        return getDate();
    }

    public String In() {
        return getOpenTime();
    }

    public String Jn() {
        return getParkTypeValue();
    }

    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Jn())) {
                return n10;
            }
        }
        return null;
    }

    public String Kn() {
        return getSpCloseTime();
    }

    public void Lh(String str) {
        this.closeTime = str;
    }

    public String Ln() {
        return getSpOpenTime();
    }

    public String Mn() {
        return getSpWord();
    }

    public boolean Nn() {
        return getUndecided();
    }

    /* JADX INFO: renamed from: Ph, reason: from getter */
    public boolean getClosedDay() {
        return this.closedDay;
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    public void Uj(String str) {
        this.spCloseTime = str;
    }

    public void Wh(boolean z10) {
        this.closedDay = z10;
    }

    public void e2(Date date) {
        this.date = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkOperationCalendar)) {
            return false;
        }
        ParkOperationCalendar parkOperationCalendar = (ParkOperationCalendar) other;
        return C4448t.a(Jn(), parkOperationCalendar.Jn()) && C4448t.a(Hn(), parkOperationCalendar.Hn()) && C4448t.a(In(), parkOperationCalendar.In()) && C4448t.a(Fn(), parkOperationCalendar.Fn()) && Gn() == parkOperationCalendar.Gn() && C4448t.a(Ln(), parkOperationCalendar.Ln()) && C4448t.a(Kn(), parkOperationCalendar.Kn()) && C4448t.a(Mn(), parkOperationCalendar.Mn()) && Nn() == parkOperationCalendar.Nn();
    }

    public int hashCode() {
        return (((((((((((((((Jn().hashCode() * 31) + Hn().hashCode()) * 31) + In().hashCode()) * 31) + Fn().hashCode()) * 31) + Boolean.hashCode(Gn())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Mn() != null ? Mn().hashCode() : 0)) * 31) + Boolean.hashCode(Nn());
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: ln, reason: from getter */
    public String getSpWord() {
        return this.spWord;
    }

    /* JADX INFO: renamed from: q8, reason: from getter */
    public String getSpCloseTime() {
        return this.spCloseTime;
    }

    public void rh(boolean z10) {
        this.undecided = z10;
    }

    public String toString() {
        return "ParkOperationCalendar(parkTypeValue=" + Jn() + ", date=" + Hn() + ", openTime=" + In() + ", closeTime=" + Fn() + ", closedDay=" + Gn() + ", spOpenTime=" + Ln() + ", spCloseTime=" + Kn() + ", spWord=" + Mn() + ", undecided=" + Nn() + ")";
    }

    public void uc(String str) {
        this.openTime = str;
    }

    public void v7(String str) {
        this.spOpenTime = str;
    }

    /* JADX INFO: renamed from: vk, reason: from getter */
    public String getCloseTime() {
        return this.closeTime;
    }

    /* JADX INFO: renamed from: wi, reason: from getter */
    public boolean getUndecided() {
        return this.undecided;
    }

    /* JADX INFO: renamed from: yg, reason: from getter */
    public String getOpenTime() {
        return this.openTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkOperationCalendar(String str, Date date, String str2, String str3, boolean z10, String str4, String str5, String str6, boolean z11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "TDL" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? false : z11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkOperationCalendar(String parkTypeValue, Date date, String openTime, String closeTime, boolean z10, String str, String str2, String str3, boolean z11) {
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(date, "date");
        C4448t.f(openTime, "openTime");
        C4448t.f(closeTime, "closeTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        l(parkTypeValue);
        e2(date);
        uc(openTime);
        Lh(closeTime);
        Wh(z10);
        v7(str);
        Uj(str2);
        G8(str3);
        rh(z11);
    }
}
