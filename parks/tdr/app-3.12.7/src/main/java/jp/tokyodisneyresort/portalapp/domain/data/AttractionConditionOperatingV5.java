package jp.tokyodisneyresort.portalapp.domain.data;

import L7.L;
import L7.O;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3598v1;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: AttractionConditionOperatingV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010#R(\u00106\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010<\u001a\u0004\u0018\u0001072\b\u00101\u001a\u0004\u0018\u0001078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "operatingStatusV2Value", "operatingStatusMessage", "", "isSunset", "passAcceptanceTypeValue", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Ln", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Fn", "setEndAt", "c", "Ljava/lang/String;", "In", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "d", "Hn", "setOperatingStatusMessage", "e", "Z", "Mn", "()Z", "setSunset", "(Z)V", "f", "Kn", "setPassAcceptanceTypeValue", "LL7/L;", "value", "Gn", "()LL7/L;", "setOperatingStatus", "(LL7/L;)V", "operatingStatus", "LL7/O;", "Jn", "()LL7/O;", "setPassAcceptanceType", "(LL7/O;)V", "passAcceptanceType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AttractionConditionOperatingV5 extends AbstractC3465c0 implements InterfaceC3598v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatus")
    private String operatingStatusV2Value;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatusMessage")
    private String operatingStatusMessage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("passAcceptanceType")
    private String passAcceptanceTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionOperatingV5() {
        this(null, null, null, null, false, null, 63, null);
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

    public L Gn() {
        for (L l10 : L.values()) {
            if (C4448t.a(l10.getValue(), In())) {
                return l10;
            }
        }
        return null;
    }

    public String Hn() {
        return getOperatingStatusMessage();
    }

    public String In() {
        return getOperatingStatusV2Value();
    }

    public O Jn() {
        for (O o10 : O.values()) {
            if (C4448t.a(o10.getValue(), Kn())) {
                return o10;
            }
        }
        return null;
    }

    public String Kn() {
        return getPassAcceptanceTypeValue();
    }

    public Date Ln() {
        return getStartAt();
    }

    public boolean Mn() {
        return getIsSunset();
    }

    public void W0(boolean z10) {
        this.isSunset = z10;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    public void Y1(String str) {
        this.passAcceptanceTypeValue = str;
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
        if (!(other instanceof AttractionConditionOperatingV5)) {
            return false;
        }
        AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) other;
        return C4448t.a(Ln(), attractionConditionOperatingV5.Ln()) && C4448t.a(Fn(), attractionConditionOperatingV5.Fn()) && C4448t.a(In(), attractionConditionOperatingV5.In()) && C4448t.a(Hn(), attractionConditionOperatingV5.Hn()) && Mn() == attractionConditionOperatingV5.Mn() && C4448t.a(Kn(), attractionConditionOperatingV5.Kn());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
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
        return (((((((((Ln().hashCode() * 31) + Fn().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Boolean.hashCode(Mn())) * 31) + (Kn() != null ? Kn().hashCode() : 0);
    }

    public String toString() {
        return "AttractionConditionOperatingV5(startAt=" + Ln() + ", endAt=" + Fn() + ", operatingStatusV2Value=" + In() + ", operatingStatusMessage=" + Hn() + ", isSunset=" + Mn() + ", passAcceptanceTypeValue=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AttractionConditionOperatingV5(Date date, Date date2, String str, String str2, boolean z10, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionOperatingV5(Date startAt, Date endAt, String str, String str2, boolean z10, String str3) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        B(startAt);
        E(endAt);
        Y0(str);
        e1(str2);
        W0(z10);
        Y1(str3);
    }
}
