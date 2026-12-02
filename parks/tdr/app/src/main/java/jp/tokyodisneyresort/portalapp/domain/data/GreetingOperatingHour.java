package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1589p2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: GreetingOperatingHour.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingHour;", "Lio/realm/c0;", "", "", "from", "to", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setFrom", "(Ljava/lang/String;)V", "b", "cn", "setTo", "c", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "d", "Zm", "setEndAt", "e", "Z", "dn", "()Z", "setSunset", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GreetingOperatingHour extends AbstractC1490c0 implements InterfaceC1589p2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("from")
    private String from;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("to")
    private String to;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingOperatingHour() {
        this(null, null, null, null, false, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    /* JADX INFO: renamed from: B5, reason: from getter */
    public String getTo() {
        return this.to;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: F6, reason: from getter */
    public String getFrom() {
        return this.from;
    }

    public void W0(boolean z) {
        this.isSunset = z;
    }

    public void Z5(String str) {
        this.from = str;
    }

    public Date Zm() {
        return getEndAt();
    }

    public String an() {
        return getFrom();
    }

    public Date bn() {
        return getStartAt();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getTo();
    }

    public boolean dn() {
        return getIsSunset();
    }

    public void e5(String str) {
        this.to = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GreetingOperatingHour)) {
            return false;
        }
        GreetingOperatingHour greetingOperatingHour = (GreetingOperatingHour) other;
        return t.a(an(), greetingOperatingHour.an()) && t.a(cn(), greetingOperatingHour.cn()) && t.a(bn(), greetingOperatingHour.bn()) && t.a(Zm(), greetingOperatingHour.Zm()) && dn() == greetingOperatingHour.dn();
    }

    public int hashCode() {
        return ((((((((an() == null ? 0 : an().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + Boolean.hashCode(dn());
    }

    public String toString() {
        return "GreetingOperatingHour(from=" + an() + ", to=" + cn() + ", startAt=" + bn() + ", endAt=" + Zm() + ", isSunset=" + dn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GreetingOperatingHour(String str, String str2, Date date, Date date2, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : date, (i & 8) != 0 ? null : date2, (i & 16) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingOperatingHour(String str, String str2, Date date, Date date2, boolean z) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Z5(str);
        e5(str2);
        B(date);
        E(date2);
        W0(z);
    }
}
