package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0719l;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1590p3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "Lio/realm/c0;", "", "facilityCategoryValue", "", "purchasable", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "bn", "(Ljava/lang/String;)V", "b", "Z", "an", "()Z", "dn", "(Z)V", "c", "eh", "en", "d", "Ljava/util/Date;", "z9", "()Ljava/util/Date;", "cn", "(Ljava/util/Date;)V", "LO7/l;", "value", "a6", "()LO7/l;", "setFacilityCategory", "(LO7/l;)V", "facilityCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessSelectionTime extends AbstractC1490c0 implements InterfaceC1590p3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("purchasable")
    private boolean purchasable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessSelectionTime() {
        this(null, false, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void P2(Date date) {
        this.nextSelectionTime = date;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    public String Zm() {
        return getFacilityCategoryValue();
    }

    public EnumC0719l a6() {
        for (EnumC0719l enumC0719l : EnumC0719l.values()) {
            if (t.a(enumC0719l.getValue(), Zm())) {
                return enumC0719l;
            }
        }
        return null;
    }

    public boolean an() {
        return getPurchasable();
    }

    public void bn(String str) {
        t.f(str, "<set-?>");
        V0(str);
    }

    public void cn(Date date) {
        t.f(date, "<set-?>");
        P2(date);
    }

    public void dn(boolean z) {
        tl(z);
    }

    public String eh() {
        return getTicketNo();
    }

    public void en(String str) {
        t.f(str, "<set-?>");
        H(str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessSelectionTime)) {
            return false;
        }
        PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) other;
        return t.a(Zm(), premierAccessSelectionTime.Zm()) && an() == premierAccessSelectionTime.an() && t.a(eh(), premierAccessSelectionTime.eh()) && t.a(z9(), premierAccessSelectionTime.z9());
    }

    public int hashCode() {
        return (((((Zm().hashCode() * 31) + Boolean.hashCode(an())) * 31) + eh().hashCode()) * 31) + z9().hashCode();
    }

    /* JADX INFO: renamed from: il, reason: from getter */
    public boolean getPurchasable() {
        return this.purchasable;
    }

    public void tl(boolean z) {
        this.purchasable = z;
    }

    public String toString() {
        return "PremierAccessSelectionTime(facilityCategoryValue=" + Zm() + ", purchasable=" + an() + ", ticketNo=" + eh() + ", nextSelectionTime=" + z9() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public Date z9() {
        return getNextSelectionTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessSelectionTime(String str, boolean z, String str2, Date date, int i, k kVar) {
        this((i & 1) != 0 ? "ATTRACTION" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessSelectionTime(String str, boolean z, String str2, Date date) {
        t.f(str, "facilityCategoryValue");
        t.f(str2, "ticketNo");
        t.f(date, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        V0(str);
        tl(z);
        H(str2);
        P2(date);
    }
}
