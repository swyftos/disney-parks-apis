package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1451l;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3588t3;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "Lio/realm/c0;", "", "facilityCategoryValue", "", "purchasable", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "Hn", "(Ljava/lang/String;)V", "b", "Z", "Gn", "()Z", "Jn", "(Z)V", "c", "zh", "Kn", "d", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "In", "(Ljava/util/Date;)V", "LL7/l;", "value", "a6", "()LL7/l;", "setFacilityCategory", "(LL7/l;)V", "facilityCategory", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessSelectionTime extends AbstractC3465c0 implements InterfaceC3588t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("purchasable")
    private boolean purchasable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessSelectionTime() {
        this(null, false, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getFacilityCategoryValue();
    }

    public Date G9() {
        return getNextSelectionTime();
    }

    public boolean Gn() {
        return getPurchasable();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public void Hn(String str) {
        C4448t.f(str, "<set-?>");
        V0(str);
    }

    public void In(Date date) {
        C4448t.f(date, "<set-?>");
        P2(date);
    }

    public void Jn(boolean z10) {
        Wl(z10);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    /* JADX INFO: renamed from: Kl, reason: from getter */
    public boolean getPurchasable() {
        return this.purchasable;
    }

    public void Kn(String str) {
        C4448t.f(str, "<set-?>");
        H(str);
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

    public void Wl(boolean z10) {
        this.purchasable = z10;
    }

    public EnumC1451l a6() {
        for (EnumC1451l enumC1451l : EnumC1451l.values()) {
            if (C4448t.a(enumC1451l.getValue(), Fn())) {
                return enumC1451l;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessSelectionTime)) {
            return false;
        }
        PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) other;
        return C4448t.a(Fn(), premierAccessSelectionTime.Fn()) && Gn() == premierAccessSelectionTime.Gn() && C4448t.a(zh(), premierAccessSelectionTime.zh()) && C4448t.a(G9(), premierAccessSelectionTime.G9());
    }

    public int hashCode() {
        return (((((Fn().hashCode() * 31) + Boolean.hashCode(Gn())) * 31) + zh().hashCode()) * 31) + G9().hashCode();
    }

    public String toString() {
        return "PremierAccessSelectionTime(facilityCategoryValue=" + Fn() + ", purchasable=" + Gn() + ", ticketNo=" + zh() + ", nextSelectionTime=" + G9() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessSelectionTime(String str, boolean z10, String str2, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "ATTRACTION" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessSelectionTime(String facilityCategoryValue, boolean z10, String ticketNo, Date nextSelectionTime) {
        C4448t.f(facilityCategoryValue, "facilityCategoryValue");
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(nextSelectionTime, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        V0(facilityCategoryValue);
        Wl(z10);
        H(ticketNo);
        P2(nextSelectionTime);
    }
}
