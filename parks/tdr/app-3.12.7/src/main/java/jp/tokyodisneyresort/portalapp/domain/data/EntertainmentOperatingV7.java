package jp.tokyodisneyresort.portalapp.domain.data;

import L7.L;
import L7.w0;
import io.realm.AbstractC3465c0;
import io.realm.K1;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntertainmentOperatingV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010,R\"\u0010\n\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010)\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010,R$\u0010\f\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010)\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010,R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010)\u001a\u0004\b:\u0010\u0011\"\u0004\b;\u0010,R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010H\u001a\u0004\u0018\u00010C2\b\u0010=\u001a\u0004\u0018\u00010C8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "", "operatingStatusV2Value", "operatingStatusMessage", "entryRequest", "showLineCutStatusTypeValue", "showLineCutStatusMessage", "passAcceptanceTypeValue", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "On", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Fn", "setEndAt", "c", "Z", "Pn", "()Z", "setSunset", "(Z)V", "d", "Ljava/lang/String;", "Jn", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "e", "In", "setOperatingStatusMessage", "f", "Gn", "setEntryRequest", "g", "Nn", "setShowLineCutStatusTypeValue", "h", "Mn", "setShowLineCutStatusMessage", "i", "Kn", "setPassAcceptanceTypeValue", "LL7/L;", "value", "Hn", "()LL7/L;", "setOperatingStatus", "(LL7/L;)V", "operatingStatus", "LL7/w0;", "Ln", "()LL7/w0;", "setShowLineCutStatus", "(LL7/w0;)V", "showLineCutStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntertainmentOperatingV7 extends AbstractC3465c0 implements K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatus")
    private String operatingStatusV2Value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatusMessage")
    private String operatingStatusMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("entryRequest")
    private boolean entryRequest;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("showLineCutStatus")
    private String showLineCutStatusTypeValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("showLineCutStatusMessage")
    private String showLineCutStatusMessage;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("passAcceptanceType")
    private String passAcceptanceTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentOperatingV7() {
        this(null, null, false, null, null, false, null, null, null, 511, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    public Date Fn() {
        return getEndAt();
    }

    public boolean Gn() {
        return getEntryRequest();
    }

    public L Hn() {
        for (L l10 : L.values()) {
            if (C4448t.a(l10.getValue(), Jn())) {
                return l10;
            }
        }
        return null;
    }

    public String In() {
        return getOperatingStatusMessage();
    }

    public String Jn() {
        return getOperatingStatusV2Value();
    }

    public String Kn() {
        return getPassAcceptanceTypeValue();
    }

    public w0 Ln() {
        for (w0 w0Var : w0.values()) {
            if (C4448t.a(w0Var.getValue(), Nn())) {
                return w0Var;
            }
        }
        return null;
    }

    public String Mn() {
        return getShowLineCutStatusMessage();
    }

    public String Nn() {
        return getShowLineCutStatusTypeValue();
    }

    public Date On() {
        return getStartAt();
    }

    public boolean Pn() {
        return getIsSunset();
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getEntryRequest() {
        return this.entryRequest;
    }

    public void W0(boolean z10) {
        this.isSunset = z10;
    }

    public void Xc(String str) {
        this.showLineCutStatusTypeValue = str;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    public void Y1(String str) {
        this.passAcceptanceTypeValue = str;
    }

    public void b0(boolean z10) {
        this.entryRequest = z10;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public void e1(String str) {
        this.operatingStatusMessage = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentOperatingV7)) {
            return false;
        }
        EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) other;
        return C4448t.a(On(), entertainmentOperatingV7.On()) && C4448t.a(Fn(), entertainmentOperatingV7.Fn()) && Pn() == entertainmentOperatingV7.Pn() && C4448t.a(Jn(), entertainmentOperatingV7.Jn()) && C4448t.a(In(), entertainmentOperatingV7.In()) && Gn() == entertainmentOperatingV7.Gn() && C4448t.a(Nn(), entertainmentOperatingV7.Nn()) && C4448t.a(Mn(), entertainmentOperatingV7.Mn()) && C4448t.a(Kn(), entertainmentOperatingV7.Kn());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
    }

    public void fe(String str) {
        this.showLineCutStatusMessage = str;
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public String getPassAcceptanceTypeValue() {
        return this.passAcceptanceTypeValue;
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getOperatingStatusMessage() {
        return this.operatingStatusMessage;
    }

    public int hashCode() {
        return (((((((((((((((On().hashCode() * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + Boolean.hashCode(Pn())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + Boolean.hashCode(Gn())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Kn() != null ? Kn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: id, reason: from getter */
    public String getShowLineCutStatusMessage() {
        return this.showLineCutStatusMessage;
    }

    /* JADX INFO: renamed from: ti, reason: from getter */
    public String getShowLineCutStatusTypeValue() {
        return this.showLineCutStatusTypeValue;
    }

    public String toString() {
        return "EntertainmentOperatingV7(startAt=" + On() + ", endAt=" + Fn() + ", isSunset=" + Pn() + ", operatingStatusV2Value=" + Jn() + ", operatingStatusMessage=" + In() + ", entryRequest=" + Gn() + ", showLineCutStatusTypeValue=" + Nn() + ", showLineCutStatusMessage=" + Mn() + ", passAcceptanceTypeValue=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntertainmentOperatingV7(Date date, Date date2, boolean z10, String str, String str2, boolean z11, String str3, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? null : date2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentOperatingV7(Date startAt, Date date, boolean z10, String str, String str2, boolean z11, String str3, String str4, String str5) {
        C4448t.f(startAt, "startAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        B(startAt);
        E(date);
        W0(z10);
        Y0(str);
        e1(str2);
        b0(z11);
        Xc(str3);
        fe(str4);
        Y1(str5);
    }
}
