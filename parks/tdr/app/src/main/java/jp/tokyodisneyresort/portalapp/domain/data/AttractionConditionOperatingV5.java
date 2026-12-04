package jp.tokyodisneyresort.portalapp.domain.data;

import O7.L;
import O7.O;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1612u1;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: AttractionConditionOperatingV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010#R(\u00106\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010<\u001a\u0004\u0018\u0001072\b\u00101\u001a\u0004\u0018\u0001078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "operatingStatusV2Value", "operatingStatusMessage", "", "isSunset", "passAcceptanceTypeValue", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "fn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Zm", "setEndAt", "c", "Ljava/lang/String;", "cn", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "d", "bn", "setOperatingStatusMessage", "e", "Z", "gn", "()Z", "setSunset", "(Z)V", "f", "en", "setPassAcceptanceTypeValue", "LO7/L;", "value", "an", "()LO7/L;", "setOperatingStatus", "(LO7/L;)V", "operatingStatus", "LO7/O;", "dn", "()LO7/O;", "setPassAcceptanceType", "(LO7/O;)V", "passAcceptanceType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AttractionConditionOperatingV5 extends AbstractC1490c0 implements InterfaceC1612u1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("operatingStatus")
    private String operatingStatusV2Value;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("operatingStatusMessage")
    private String operatingStatusMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("passAcceptanceType")
    private String passAcceptanceTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionOperatingV5() {
        this(null, null, null, null, false, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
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

    public void W0(boolean z) {
        this.isSunset = z;
    }

    public void W1(String str) {
        this.passAcceptanceTypeValue = str;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    public Date Zm() {
        return getEndAt();
    }

    public L an() {
        for (L l : L.values()) {
            if (t.a(l.getValue(), cn())) {
                return l;
            }
        }
        return null;
    }

    public String bn() {
        return getOperatingStatusMessage();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getOperatingStatusV2Value();
    }

    public O dn() {
        for (O o : O.values()) {
            if (t.a(o.getValue(), en())) {
                return o;
            }
        }
        return null;
    }

    public void e1(String str) {
        this.operatingStatusMessage = str;
    }

    public String en() {
        return getPassAcceptanceTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttractionConditionOperatingV5)) {
            return false;
        }
        AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) other;
        return t.a(fn(), attractionConditionOperatingV5.fn()) && t.a(Zm(), attractionConditionOperatingV5.Zm()) && t.a(cn(), attractionConditionOperatingV5.cn()) && t.a(bn(), attractionConditionOperatingV5.bn()) && gn() == attractionConditionOperatingV5.gn() && t.a(en(), attractionConditionOperatingV5.en());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
    }

    /* JADX INFO: renamed from: f2, reason: from getter */
    public String getPassAcceptanceTypeValue() {
        return this.passAcceptanceTypeValue;
    }

    public Date fn() {
        return getStartAt();
    }

    public boolean gn() {
        return getIsSunset();
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getOperatingStatusMessage() {
        return this.operatingStatusMessage;
    }

    public int hashCode() {
        return (((((((((fn().hashCode() * 31) + Zm().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + Boolean.hashCode(gn())) * 31) + (en() != null ? en().hashCode() : 0);
    }

    public String toString() {
        return "AttractionConditionOperatingV5(startAt=" + fn() + ", endAt=" + Zm() + ", operatingStatusV2Value=" + cn() + ", operatingStatusMessage=" + bn() + ", isSunset=" + gn() + ", passAcceptanceTypeValue=" + en() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AttractionConditionOperatingV5(Date date, Date date2, String str, String str2, boolean z, String str3, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionOperatingV5(Date date, Date date2, String str, String str2, boolean z, String str3) {
        t.f(date, "startAt");
        t.f(date2, "endAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        B(date);
        E(date2);
        Y0(str);
        e1(str2);
        W0(z);
        W1(str3);
    }
}
