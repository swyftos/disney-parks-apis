package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3581s2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: GreetingOperatingHour.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingHour;", "Lio/realm/c0;", "", "", "from", "to", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setFrom", "(Ljava/lang/String;)V", "b", "In", "setTo", "c", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "d", "Fn", "setEndAt", "e", "Z", "Jn", "()Z", "setSunset", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GreetingOperatingHour extends AbstractC3465c0 implements InterfaceC3581s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("from")
    private String from;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("to")
    private String to;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingOperatingHour() {
        this(null, null, null, null, false, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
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

    public Date Fn() {
        return getEndAt();
    }

    public String Gn() {
        return getFrom();
    }

    public Date Hn() {
        return getStartAt();
    }

    public String In() {
        return getTo();
    }

    public boolean Jn() {
        return getIsSunset();
    }

    public void W0(boolean z10) {
        this.isSunset = z10;
    }

    public void Z5(String str) {
        this.from = str;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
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
        return C4448t.a(Gn(), greetingOperatingHour.Gn()) && C4448t.a(In(), greetingOperatingHour.In()) && C4448t.a(Hn(), greetingOperatingHour.Hn()) && C4448t.a(Fn(), greetingOperatingHour.Fn()) && Jn() == greetingOperatingHour.Jn();
    }

    public int hashCode() {
        return ((((((((Gn() == null ? 0 : Gn().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + Boolean.hashCode(Jn());
    }

    public String toString() {
        return "GreetingOperatingHour(from=" + Gn() + ", to=" + In() + ", startAt=" + Hn() + ", endAt=" + Fn() + ", isSunset=" + Jn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GreetingOperatingHour(String str, String str2, Date date, Date date2, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : date, (i10 & 8) != 0 ? null : date2, (i10 & 16) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingOperatingHour(String str, String str2, Date date, Date date2, boolean z10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        Z5(str);
        e5(str2);
        B(date);
        E(date2);
        W0(z10);
    }
}
